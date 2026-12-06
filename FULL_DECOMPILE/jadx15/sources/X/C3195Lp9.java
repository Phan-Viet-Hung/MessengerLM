package X;

import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lp9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3195Lp9 extends 1NX {
    public 1Jx render(2Gk r44) {
        1PS r7 = Fv3.A0N(r44);
        r44.A09(-1665126924, 0);
        try {
            long jA0B = AbstractC5343Mmn.A0B(69D.A0Z, r7, r44);
            r44.A09(-1665126923, 0);
            int iA04 = AbstractC5343Mmn.A04(1js.A1h, r7, r44);
            1Rt r33 = Fv6.A0X(1Rt.A02, jA0B);
            ArrayList arrayListA0z = 001.A0z();
            Integer num = 0Rv.A01;
            String strA0M = r7.A0M(2132024349);
            U2x u2x = new U2x(strA0M, iA04);
            0BZ r4 = Fv7.A0J(r7.A0B);
            r4.A02(r7.A0M(2132024348));
            C5072MgU c5072MgU = new C5072MgU(Fv7.A0D(r4, u2x, "[[learn more]]", strA0M, 18), null);
            arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_CENTER, null, 1js.A2C, null, null, c5072MgU, null, null, MBF.ON_SURFACE, null, new C2496Ld7(null, null, null, null, null, null, 0, 524159, 9221401712017801226L, false, false), null, num, 0Rv.A00, false, true));
            return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r44.A07();
            throw th;
        }
    }
}
