package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWY implements 1L3 {
    public final Context A00;
    public final FbUserSession A01;
    public final 19I A02 = 19h.A00(163958);
    public final 19I A03 = 19H.A00(163954);

    @NeverInline
    public KWY(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    public String DKz() {
        return "RtcBusinessCallingNuxEventHandler";
    }

    public void DtC(5JK r4, String str) {
        csz.A0o(str);
        if (!str.equals(18j.A00(53))) {
            throw 18n.A0M(str);
        }
        FbUserSession fbUserSession = this.A01;
        if (7Fr.A01(fbUserSession)) {
            JTh jTh = (JTh) 1DJ.A06(fbUserSession, 115728);
            1Tc r1 = (1Tc) 19I.A0F(this.A02);
            r1.A02 = new Ka6(this, jTh);
            r1.A04 = "GraphQL";
            r1.A03 = "BusinessCallingNUXImpressionQuery";
            ((1Lu) 19I.A0F(this.A03)).A03(r1.A01(), "ReplaceExisting");
        }
    }
}
