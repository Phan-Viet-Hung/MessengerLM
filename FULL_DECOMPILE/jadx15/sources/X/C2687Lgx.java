package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.text.FDSText;

/* JADX INFO: renamed from: X.Lgx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2687Lgx extends 1NX {
    public FbUserSession A00;
    public String A01;

    public 1Jx render(2Gk r24) {
        2Ib r3 = 2IW.A00(Fv3.A0N(r24));
        String strA0I = this.A01;
        if (strA0I == null) {
            strA0I = 2ZT.A0I(r24, 2132038990);
        }
        5Hc r19 = 5Hc.A06;
        r3.A24(new FDSText(1js.A1M, L78.A00(L78.A00, Fv5.A0t()), r19, null, new C2496Ld7(null, null, null, 2QN.A03, null, null, 0, 524283, 0L, false, false), strA0I));
        return r3.A23();
    }
}
