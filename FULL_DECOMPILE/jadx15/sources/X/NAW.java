package X;

import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAW implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$openMusicEditor$1";
    public final /* synthetic */ MusicNotesSnippetEditorFragment A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public NAW(MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment, NotesCreationFragment notesCreationFragment) {
        this.A00 = musicNotesSnippetEditorFragment;
        this.A01 = notesCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment = this.A00;
        0YG childFragmentManager = this.A01.getChildFragmentManager();
        if (childFragmentManager != null) {
            String strA00 = 4HV.A00(213);
            if (childFragmentManager.A0a(strA00) == null) {
                musicNotesSnippetEditorFragment.A1L(childFragmentManager, strA00);
            }
        }
    }
}
