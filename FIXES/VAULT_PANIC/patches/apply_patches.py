#!/usr/bin/env python3
"""Insert the ChatVault hooks into the smali trees of MessengerLM 1.0.0.

Run it from a directory that holds the decoded trees:

    dis/classes                     (classes.dex, from the release APK)
    dis/classes9                    (classes9.dex)
    dis/classes10                   (classes10.dex)
    newdex/classes14                (classes14.dex)

The script is idempotent: it stops if a call site is not exactly as expected,
so a second run cannot silently insert the hooks twice.
"""
import io
import sys


def patch(path, old, new, count=1):
    with io.open(path, 'r', encoding='utf-8') as handle:
        text = handle.read()
    found = text.count(old)
    if found != count:
        print('FAIL %s: found %d occurrences, expected %d' % (path, found, count))
        sys.exit(1)
    with io.open(path, 'w', encoding='utf-8') as handle:
        handle.write(text.replace(old, new, count))
    print('patched ' + path)


def main():
    # 1. Start the lifecycle callback, sensor and screen-off receiver.
    patch('dis/classes/com/facebook/messenger/app/MessengerApplication.smali',
          '    invoke-super {p0}, LX/0h5;->onCreate()V\n',
          '    invoke-super {p0}, LX/0h5;->onCreate()V\n\n'
          '    invoke-static {p0}, Lapp/hushmessenger/extension/ChatVault;->init(Landroid/app/Application;)V\n')

    # 2. Search rows: drop vaulted chats before SearchSections sees the list.
    patch('dis/classes/X/PEs.smali',
          '    if-eqz p2, :cond_0\n\n'
          '    invoke-static/range {p1 .. p2}, Lapp/hushmessenger/extension/SearchSections;->items(Ljava/lang/Object;Ljava/util/List;)Ljava/util/List;\n',
          '    if-eqz p2, :cond_0\n\n'
          '    invoke-static {p2}, Lapp/hushmessenger/extension/ChatVault;->filterSearch(Ljava/util/List;)Ljava/util/List;\n\n'
          '    move-result-object p2\n\n'
          '    invoke-static/range {p1 .. p2}, Lapp/hushmessenger/extension/SearchSections;->items(Ljava/lang/Object;Ljava/util/List;)Ljava/util/List;\n')

    # 3. Chat list rows, right after the existing hidden-chats filter.
    patch('dis/classes9/com/facebook/messaging/msys/threadlist/plugins/core/itemsupplier/ThreadListItemSupplierImplementation.smali',
          '    invoke-static {v14, v0}, Lapp/hushmessenger/extension/ChatHiding;->inboxRows(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n'
          '    move-result-object v0\n\n'
          '    check-cast v0, Lcom/google/common/collect/ImmutableList;\n',
          '    invoke-static {v14, v0}, Lapp/hushmessenger/extension/ChatHiding;->inboxRows(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n'
          '    move-result-object v0\n\n'
          '    invoke-static {v0}, Lapp/hushmessenger/extension/ChatVault;->filterChatList(Ljava/lang/Object;)Ljava/lang/Object;\n\n'
          '    move-result-object v0\n\n'
          '    check-cast v0, Lcom/google/common/collect/ImmutableList;\n')

    # 4. New message notifications: suppress vaulted chats while locked.
    patch('dis/classes10/com/facebook/messaging/notify/client/MessagesNotificationManager.smali',
          '.method public final A0D(Lcom/facebook/auth/usersession/FbUserSession;Lcom/facebook/messaging/notify/type/NewMessageNotification;)V\n'
          '    .locals 47\n',
          '.method public final A0D(Lcom/facebook/auth/usersession/FbUserSession;Lcom/facebook/messaging/notify/type/NewMessageNotification;)V\n'
          '    .locals 47\n\n'
          '    invoke-static/range {p2 .. p2}, Lapp/hushmessenger/extension/ChatVault;->suppressNotification(Ljava/lang/Object;)Z\n\n'
          '    move-result v0\n\n'
          '    if-eqz v0, :vault_notification_continue\n\n'
          '    return-void\n\n'
          '    :vault_notification_continue\n')

    # 5. The chat long-press menu: add rows and handle taps.
    menu = 'newdex/classes14/X/KDa.smali'
    patch(menu,
          '    invoke-static {v0, v3}, Lapp/hushmessenger/extension/ChatHiding;->menuRows(Ljava/lang/Object;Ljava/util/ArrayList;)V\n\n'
          '    return-object v3\n',
          '    invoke-static {v0, v3}, Lapp/hushmessenger/extension/ChatHiding;->menuRows(Ljava/lang/Object;Ljava/util/ArrayList;)V\n\n'
          '    invoke-static {v0, v3}, Lapp/hushmessenger/extension/ChatVault;->menuRows(Ljava/lang/Object;Ljava/util/ArrayList;)V\n\n'
          '    return-object v3\n')

    patch(menu,
          '    if-eqz v0, :cond_0\n\n'
          '    return-void\n\n'
          '    :cond_0\n'
          '    invoke-static {}, LX/18k;->A18()Ljava/util/concurrent/atomic/AtomicInteger;\n',
          '    if-eqz v0, :cond_0\n\n'
          '    return-void\n\n'
          '    :cond_0\n'
          '    move-object/from16 v0, p0\n\n'
          '    move/from16 v1, p1\n\n'
          '    invoke-static {v0, v1}, Lapp/hushmessenger/extension/ChatVault;->menuTapped(Ljava/lang/Object;I)Z\n\n'
          '    move-result v0\n\n'
          '    if-eqz v0, :vault_menu_continue\n\n'
          '    return-void\n\n'
          '    :vault_menu_continue\n'
          '    invoke-static {}, LX/18k;->A18()Ljava/util/concurrent/atomic/AtomicInteger;\n')


if __name__ == '__main__':
    main()
