package X;

import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.ui.creation.NotesCreationFragment;

/* JADX INFO: renamed from: X.MaM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4710MaM {
    public final /* synthetic */ C2524Lds A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public C4710MaM(C2524Lds c2524Lds, NotesCreationFragment notesCreationFragment) {
        this.A01 = notesCreationFragment;
        this.A00 = c2524Lds;
    }

    public void A00() {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0C;
        if (notesMentionsController == null) {
            csz.A0x("mentionsController");
            throw 0S4.createAndThrow();
        }
        notesMentionsController.A02();
        NotesCreationFragment.A0K(C2524Lds.A03(this.A00, null, null, null, null, null, 65023, false, false, false, false), notesCreationFragment);
    }

    public void A01(int i, String str) {
        csz.A0o(str);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0C;
        if (notesMentionsController == null) {
            csz.A0x("mentionsController");
            throw 0S4.createAndThrow();
        }
        notesMentionsController.A03(notesCreationFragment.requireContext(), LifecycleOwnerKt.getLifecycleScope(notesCreationFragment), str, C6616NOn.A02(this.A00, notesCreationFragment, 137), i);
    }
}
