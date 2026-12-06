package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWU implements 1L3 {
    public final FbUserSession A00;
    public final 5Os A01;
    public final Context A02;

    public KWU(Context context, FbUserSession fbUserSession, 5Os r3) {
        this.A02 = context;
        this.A01 = r3;
        this.A00 = fbUserSession;
    }

    public String DKz() {
        return "DMAMessageRequestNuxHandler";
    }

    public void DtC(5JK r8, String str) {
        boolean zA1S = 18m.A1S(r8, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            throw 18n.A0M(str);
        }
        0YG r5 = this.A01.EHM();
        19I r4 = 18l.A0H();
        633 r2 = 7Bs.A0M(this.A00, HqD.A0S(), ((OnThreadOpened) r8).A01, "DMAMessageRequestNuxHandler");
        r2.A02 = zA1S;
        r2.A03(new KKK(0, r4, this, r5));
    }
}
