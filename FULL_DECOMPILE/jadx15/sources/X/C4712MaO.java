package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.note.mentions.NotesMentionsController;

/* JADX INFO: renamed from: X.MaO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4712MaO {
    public final /* synthetic */ NotesMentionsController A00;
    public final /* synthetic */ C1791LFi A01;
    public final /* synthetic */ String A02;

    public C4712MaO(NotesMentionsController notesMentionsController, C1791LFi c1791LFi, String str) {
        this.A00 = notesMentionsController;
        this.A01 = c1791LFi;
        this.A02 = str;
    }

    public void A00() {
        this.A00.A02();
        C1791LFi.A06(this.A01).A0s.Fpa(QJa.A00);
    }

    public void A01(int i, String str) {
        csz.A0o(str);
        NotesMentionsController notesMentionsController = this.A00;
        C1791LFi c1791LFi = this.A01;
        CallerContext callerContext = C1791LFi.A0x;
        Context context = c1791LFi.A00;
        if (context == null) {
            AbstractC1600L6t.A1A();
            throw 0S4.createAndThrow();
        }
        notesMentionsController.A03(context, LifecycleOwnerKt.getLifecycleScope(c1791LFi), str, C6611NOi.A03(c1791LFi, 48), i);
    }
}
