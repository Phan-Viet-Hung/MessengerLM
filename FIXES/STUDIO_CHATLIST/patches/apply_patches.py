#!/usr/bin/env python3
"""Apply MessengerLM Studio Chat Vault + chat-list Liquid Glass hooks to smali trees."""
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
    # Studio "Style" page: append native Chat Vault + chat-list glass/background sections.
    patch('dis/classes17/app/hushmessenger/extension/SettingsActivity.smali',
          '    invoke-static {p0, p1}, Lapp/hushmessenger/extension/StudioAppearance;->build(Lapp/hushmessenger/extension/SettingsActivity;Landroid/widget/LinearLayout;)V\n',
          '    invoke-static {p0, p1}, Lapp/hushmessenger/extension/StudioAppearance;->build(Lapp/hushmessenger/extension/SettingsActivity;Landroid/widget/LinearLayout;)V\n\n'
          '    invoke-static {p0, p1}, Lapp/hushmessenger/extension/ChatVaultStudio;->addSection(Lapp/hushmessenger/extension/SettingsActivity;Landroid/widget/LinearLayout;)V\n\n'
          '    invoke-static {p0, p1}, Lapp/hushmessenger/extension/InboxLook;->addStudioSection(Lapp/hushmessenger/extension/SettingsActivity;Landroid/widget/LinearLayout;)V\n')

    # Info page: native error log + share/copy/clear.
    patch('dis/classes17/app/hushmessenger/extension/SettingsActivity.smali',
          '    invoke-virtual {v1, v6, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V\n\n'
          '    invoke-direct {p0, v2}, Lapp/hushmessenger/extension/SettingsActivity;->placeRestartBar(Landroid/widget/LinearLayout;)V\n',
          '    invoke-virtual {v1, v6, v5, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V\n\n'
          '    iget-object v1, p0, Lapp/hushmessenger/extension/SettingsActivity;->appContent:Landroid/widget/LinearLayout;\n\n'
          '    invoke-static {p0, v1}, Lapp/hushmessenger/extension/ErrorLog;->addSection(Lapp/hushmessenger/extension/SettingsActivity;Landroid/widget/LinearLayout;)V\n\n'
          '    invoke-direct {p0, v2}, Lapp/hushmessenger/extension/SettingsActivity;->placeRestartBar(Landroid/widget/LinearLayout;)V\n')

    # Litho/X.4w3 SwipeRefreshLayout can have no X.1j6 background in X.4w3.A0A.
    # A07 calls A0A.getBackground().setAlpha(255); null-check instead of NPE.
    patch('dis/classes10/X/4w3.smali',
          '    invoke-virtual {v3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;\n\n'
          '    move-result-object v0\n\n'
          '    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V\n',
          '    invoke-virtual {v3}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;\n\n'
          '    move-result-object v0\n\n'
          '    if-eqz v0, :cond_x4w3_no_background\n\n'
          '    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V\n\n'
          '    :cond_x4w3_no_background\n')

    # Chat-list home root: after TabSwipe wraps, apply chat-list background/glass.
    patch('dis/classes17/app/hushmessenger/extension/TabSwipe.smali',
          '    invoke-static {p0, p1, v0}, Lapp/hushmessenger/extension/TabSwipe;->wrap(Landroid/view/View;Ljava/lang/Object;Ljava/lang/String;)Landroid/view/View;\n\n'
          '    move-result-object p0\n\n'
          '    return-object p0\n',
          '    invoke-static {p0, p1, v0}, Lapp/hushmessenger/extension/TabSwipe;->wrap(Landroid/view/View;Ljava/lang/Object;Ljava/lang/String;)Landroid/view/View;\n\n'
          '    move-result-object p0\n\n'
          '    invoke-static {p0}, Lapp/hushmessenger/extension/InboxLook;->attach(Landroid/view/View;)Landroid/view/View;\n\n'
          '    move-result-object p0\n\n'
          '    return-object p0\n')

    # Studio image/video picker results for chat-list background.
    patch('dis/classes17/app/hushmessenger/extension/SettingsActivity.smali',
          '    :cond_3\n    const/16 v0, 0x1bbf\n',
          '    :cond_3\n'
          '    invoke-static {p0, p1, p2, p3}, Lapp/hushmessenger/extension/InboxLook;->pictureResult(Landroid/content/Context;IILandroid/content/Intent;)Z\n\n'
          '    move-result v0\n\n'
          '    if-eqz v0, :inbox_look_continue\n\n'
          '    return-void\n\n'
          '    :inbox_look_continue\n'
          '    const/16 v0, 0x1bbf\n')

    # Facebook appswitch: prefer native com.facebook.katana over Messenger IAB.
    patch('dis/classes6/com/facebook/messaging/appswitch/msgrtofb/platform/strategy/iab/IabStrategy.smali',
          '    :cond_a\n    :goto_2\n    iget-object v11, v10, Lcom/facebook/messaging/appswitch/msgrtofb/platform/strategy/iab/IabStrategy;->A01:Lcom/facebook/messaging/browser/util/MessengerBrowserLauncher;\n',
          '    :cond_a\n    :goto_2\n'
          '    move-object/from16 v1, p1\n\n    invoke-static {v1, v9}, Lapp/hushmessenger/extension/FacebookAppSwitch;->open(Landroid/content/Context;Landroid/net/Uri;)Z\n\n'
          '    move-result v0\n\n'
          '    if-eqz v0, :messenger_iab_fallback\n\n'
          '    sget-object v0, LX/bod;->A00:LX/bod;\n\n'
          '    return-object v0\n\n'
          '    :messenger_iab_fallback\n'
          '    iget-object v11, v10, Lcom/facebook/messaging/appswitch/msgrtofb/platform/strategy/iab/IabStrategy;->A01:Lcom/facebook/messaging/browser/util/MessengerBrowserLauncher;\n')


if __name__ == '__main__':
    main()
