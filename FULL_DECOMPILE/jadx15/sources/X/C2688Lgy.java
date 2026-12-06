package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lgy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2688Lgy extends 1NX {
    public MigColorScheme A00;
    public C2389LbC A01;

    public 1Jx render(2Gk r20) {
        1S9 r10;
        1Rt r4;
        csz.A0q(r20, 0);
        C2389LbC c2389LbC = this.A01;
        String str = c2389LbC.A01;
        int length = str.length();
        20X r3 = 1Rt.A02;
        if (length == 0) {
            r10 = null;
            r4 = 2H1.A0m(r3, 4HX.A0R(16.0d), 4HX.A0R(4.0d));
        } else {
            r10 = null;
            r4 = 2H1.A0W(r3, 4HX.A0S(r20, 2132410381));
        }
        1Rt r9 = Fv5.A0b(r4, r20, 2132410412);
        ArrayList arrayListA0z = 001.A0z();
        MigColorScheme migColorScheme = this.A00;
        int iChL = migColorScheme.ChL();
        Float fA0d = 7Bs.A0d();
        arrayListA0z.add(8hY.A0S(r20, 2QL.A0Q(r3, r10, fA0d, r10, r10), str, iChL, 2, Fv6.A03()));
        arrayListA0z.add(8hY.A0S(r20, 2QL.A0Q(r3, r10, fA0d, r10, r10), c2389LbC.A00, migColorScheme.BXA(), 1, Fv3.A04(str.length() > 0 ? 10 : 12)));
        return new 2IP(r9, r10, r10, r10, r10, r10, r10, r10, arrayListA0z, false);
    }
}
