package X;

import com.facebook.litho.LithoView;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;

/* JADX INFO: renamed from: X.N8t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6266N8t implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$setInitialNoteText$1";
    public final /* synthetic */ NotesCreationFragment A00;

    public RunnableC6266N8t(NotesCreationFragment notesCreationFragment) {
        this.A00 = notesCreationFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        NotesCreationFragment notesCreationFragment = this.A00;
        notesCreationFragment.A0j = true;
        LithoView lithoView = notesCreationFragment.A07;
        if (lithoView == null) {
            Fv3.A18();
            throw 0S4.createAndThrow();
        }
        APp.A0B(lithoView.A0B, notesCreationFragment.A14, notesCreationFragment.A0T);
    }
}
