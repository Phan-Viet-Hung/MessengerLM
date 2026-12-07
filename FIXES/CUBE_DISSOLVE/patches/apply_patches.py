#!/usr/bin/env python3
"""Insert the Cube dissolve hooks into MessengerLM 1.0.0 (v1.0.0-vault base).

Run from a directory that holds the decoded tree:

    dis/classes17/app/hushmessenger/extension/SettingsActivity.smali

The script is idempotent: it fails loudly if a call site is not exactly as
expected, so a second run cannot silently insert the hooks twice.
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
    studio = 'dis/classes17/app/hushmessenger/extension/SettingsActivity.smali'

    # 1. Feature grid: add the "Cube dissolve" tile once the category grid is built.
    #    The label is reached from both the odd-tile filler branch and the skip branch,
    #    so the call must sit right after the label.
    patch(studio,
          '    :cond_2\n'
          '    iget-object v2, v0, Lapp/hushmessenger/extension/SettingsActivity;->installedControls:Ljava/util/List;\n',
          '    :cond_2\n'
          '    invoke-static {v0}, Lapp/hushmessenger/extension/CubeDissolveStudio;->addTile(Lapp/hushmessenger/extension/SettingsActivity;)V\n'
          '\n'
          '    iget-object v2, v0, Lapp/hushmessenger/extension/SettingsActivity;->installedControls:Ljava/util/List;\n')

    # 2. "Restart needed" bar: toggles are read once at startup, so count a pending
    #    Cube dissolve change like the built-in features do.
    patch(studio,
          '    invoke-static {v1, v0, v2}, Lapp/hushmessenger/extension/RestartWaiting;->count(Landroid/content/SharedPreferences;Ljava/util/Collection;Ljava/util/Map;)I\n'
          '\n'
          '    move-result v0\n'
          '\n'
          '    iget-object v1, p0, Lapp/hushmessenger/extension/SettingsActivity;->restartRow:Landroid/widget/LinearLayout;\n',
          '    invoke-static {v1, v0, v2}, Lapp/hushmessenger/extension/RestartWaiting;->count(Landroid/content/SharedPreferences;Ljava/util/Collection;Ljava/util/Map;)I\n'
          '\n'
          '    move-result v0\n'
          '\n'
          '    invoke-static {p0}, Lapp/hushmessenger/extension/CubeDissolve;->restartPending(Landroid/content/Context;)Z\n'
          '\n'
          '    move-result v1\n'
          '\n'
          '    if-eqz v1, :cube_dissolve_restart\n'
          '\n'
          '    add-int/lit8 v0, v0, 0x1\n'
          '\n'
          '    :cube_dissolve_restart\n'
          '    iget-object v1, p0, Lapp/hushmessenger/extension/SettingsActivity;->restartRow:Landroid/widget/LinearLayout;\n')

    # 3. Back: close the Cube dissolve page before the normal Studio history.
    patch(studio,
          '.method public onBackPressed()V\n'
          '    .locals 2\n'
          '\n'
          '    const-string v0, "controls"\n',
          '.method public onBackPressed()V\n'
          '    .locals 2\n'
          '\n'
          '    invoke-static {p0}, Lapp/hushmessenger/extension/CubeDissolveStudio;->closeIfOpen(Lapp/hushmessenger/extension/SettingsActivity;)Z\n'
          '\n'
          '    move-result v0\n'
          '\n'
          '    if-eqz v0, :cube_dissolve_back\n'
          '\n'
          '    return-void\n'
          '\n'
          '    :cube_dissolve_back\n'
          '    const-string v0, "controls"\n')


    # 4. Chat fragment lifecycle: a chat is a fragment over MainActivity, so the
    #    activity never pauses when it opens or closes. The msys and legacy thread
    #    fragments are hooked directly instead (classes9).
    chat_fragment('dis/classes9/X/1oH.smali', 'onResume', 2, 3, 'v2')
    chat_fragment('dis/classes9/X/1oH.smali', 'onPause', 2, 3, 'v2')
    chat_fragment('dis/classes9/X/1o7.smali', 'onResume', 13, 14, 'v13')
    chat_fragment('dis/classes9/X/1o7.smali', 'onPause', 5, 6, 'v5')


def chat_fragment(path, method, old_locals, new_locals, register):
    """Add an onChatResumed / onChatPaused call to a thread fragment's lifecycle."""
    callback = 'onChatResumed' if method == 'onResume' else 'onChatPaused'
    header = ('.method public %s()V\n'
              '    .locals %d\n' % (method, old_locals))
    new_header = ('.method public %s()V\n'
                  '    .locals %d\n' % (method, new_locals))
    anchor = ('    invoke-super {p0}, Landroidx/fragment/app/Fragment;->%s()V\n'
              '\n' % method)
    hook = (anchor +
            '    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()'
            'Landroidx/fragment/app/FragmentActivity;\n'
            '    move-result-object %s\n'
            '    invoke-static {%s}, Lapp/hushmessenger/extension/CubeDissolve;->%s'
            '(Landroid/app/Activity;)V\n'
            '\n' % (register, register, callback))

    patch(path, header, new_header)
    patch(path, anchor, hook)


if __name__ == '__main__':
    main()
