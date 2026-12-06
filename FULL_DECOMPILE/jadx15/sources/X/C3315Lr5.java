package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lr5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3315Lr5 extends 1NX {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;

    public static final boolean A03(FbUserSession fbUserSession, int i) {
        csz.A0q(fbUserSession, 0);
        190.A03(98853);
        return !18k.A1Y(1B2.A06(), 72339876476948916L) || i >= 18k.A09(1B2.A06(), 72621351454114467L);
    }

    public 1Jx render(2Gk r9) {
        20X r4 = Fv3.A0S(r9, 0);
        ArrayList arrayListA0z = 001.A0z();
        2Qm r2 = 2Qk.A04(r9.A0D, 0);
        r2.A0E();
        r2.A2S(this.A03);
        int i = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(this.A00);
        r2.A2T(StringFormatUtil.formatStrLocaleSafe("%s/%s", numValueOf, numValueOf2));
        r2.A1m(Fv5.A0y(r9, numValueOf, numValueOf2, 2132033180));
        r2.A2B();
        r2.A2Q(i < 55 ? 2QF.A0D : 2QF.A08);
        r2.A1e(2J8.A09, 2132410373);
        7Bt.A1M(r2, arrayListA0z);
        return Fv5.A0d(r4, arrayListA0z, false);
    }
}
