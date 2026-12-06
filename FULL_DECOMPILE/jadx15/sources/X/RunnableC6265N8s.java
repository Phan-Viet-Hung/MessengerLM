package X;

import com.facebook.presence.note.gif.drawer.NotesGIFSearchFragment;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;

/* JADX INFO: renamed from: X.N8s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6265N8s implements Runnable {
    public static final String __redex_internal_original_name = "NotesCreationFragment$openGIFSheet$1";
    public final /* synthetic */ NotesCreationFragment A00;

    public RunnableC6265N8s(NotesCreationFragment notesCreationFragment) {
        this.A00 = notesCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotesCreationFragment notesCreationFragment = this.A00;
        if (notesCreationFragment.isAdded()) {
            NotesGIFSearchFragment notesGIFSearchFragment = new NotesGIFSearchFragment();
            0YG r2 = 18l.A0E(notesCreationFragment);
            if (r2.A0a("NotesGIFSearchFragment") == null && 08o.A01(r2)) {
                notesGIFSearchFragment.A1L(r2, "NotesGIFSearchFragment");
            }
        }
    }
}
