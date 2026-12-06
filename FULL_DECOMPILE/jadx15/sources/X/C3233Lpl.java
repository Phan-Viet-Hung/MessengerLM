package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3233Lpl extends 1NX {
    public final C4408MOj A00;
    public final /* synthetic */ C6002MzC A01;

    public C3233Lpl(C6002MzC c6002MzC, C4408MOj c4408MOj) {
        this.A01 = c6002MzC;
        this.A00 = c4408MOj;
    }

    public 1Jx render(2Gk r11) {
        csz.A0n(r11);
        C4408MOj c4408MOj = this.A00;
        String str = c4408MOj.A03;
        if (str == null || QJX.A19(str)) {
            return AbstractC4509MSk.A00(r11, 2QF.A0I, this.A01.A01, null, c4408MOj.A02, c4408MOj.A00, c4408MOj.A01, 16);
        }
        C6002MzC c6002MzC = this.A01;
        FbUserSession fbUserSession = c6002MzC.A00;
        MigColorScheme migColorScheme = c6002MzC.A01;
        20X r2 = 1Rt.A02;
        int i = c4408MOj.A01;
        1Rt r3 = Fv7.A0X(r2, i);
        AU4 au4 = AU3.A00;
        1Rt r1 = Fv6.A0U(r3, Fv3.A04(i / 2));
        csz.A0n(fbUserSession);
        csz.A0o(migColorScheme);
        CRS crs = new CRS();
        crs.A01 = fbUserSession;
        crs.A03 = migColorScheme;
        crs.A00 = 1.0f;
        crs.A04 = str;
        crs.A02 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return crs;
    }
}
