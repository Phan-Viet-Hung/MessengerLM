package X;

import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAV implements Runnable {
    public static final String __redex_internal_original_name = "NoteViewerConsumptionFragment$updateNote$1";
    public final /* synthetic */ Note A00;
    public final /* synthetic */ L9j A01;

    public NAV(Note note, L9j l9j) {
        this.A01 = l9j;
        this.A00 = note;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        boolean z;
        L9j l9j = this.A01;
        H8a h8a = l9j.A0H;
        if (h8a == null) {
            csz.A0x("replyComposerController");
            throw 0S4.createAndThrow();
        }
        C2486Lcu c2486LcuA02 = L9j.A02(l9j);
        C4643MXr c4643MXr = (C4643MXr) l9j.A0f.getValue();
        Note note = this.A00;
        if (!l9j.A0O) {
            z = L9j.A0A(l9j);
        }
        H8a.A00(l9j, note, (NotePromptResponse) null, c2486LcuA02, c4643MXr, h8a, z);
    }
}
