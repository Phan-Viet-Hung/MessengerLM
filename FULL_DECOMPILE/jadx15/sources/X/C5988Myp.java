package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Myp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5988Myp implements 1L3 {
    public FbUserSession A00;
    public ThreadKey A01;

    public String DKz() {
        return "ThreadViewQuizStateEventHandler";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void DtC(5JK r4, String str) throws 0S4 {
        csz.A0n(r4);
        csz.A0o(str);
        if (!str.equals(4HV.A00(573))) {
            throw 0SF.A06(18j.A00(85), str);
        }
        FbUserSession fbUserSession = this.A00;
        if (C5267Mkt.A01(fbUserSession)) {
            5rq r0 = (5rq) 1DJ.A04(fbUserSession, 98618);
            ThreadKey threadKey = this.A01;
            C5280Ml7.A00(NPT.A00(fbUserSession, threadKey, r0.A00(threadKey)));
        }
    }
}
