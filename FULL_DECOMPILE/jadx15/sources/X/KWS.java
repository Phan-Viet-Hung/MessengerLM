package X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KWS implements 1L3 {
    public final FbUserSession A00;
    public final 19I A01 = 19h.A00(100316);

    @NeverInline
    public KWS(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    public String DKz() {
        return "ReloadSessionCookiesHandler";
    }

    public void DtC(5JK r4, String str) {
        csz.A0o(str);
        if (!str.equals(18j.A00(53))) {
            throw 18n.A0M(str);
        }
        0MK r1 = this.A01.A00;
        if (((4oh) r1.get()).A01()) {
            return;
        }
        ((4oh) r1.get()).A00(this.A00, new KIU());
    }
}
