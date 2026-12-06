package X;

import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Llb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2975Llb extends 1NX {
    public 1Rt A00;
    public Hq8 A01;
    public N5H A02;
    public Function0 A03;
    public Function0 A04;

    public 1Jx render(2Gk r44) {
        csz.A0q(r44, 0);
        r44.A09(236000705, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(141);
            Object[] objArr = 1OA.A00;
            2Vu r37 = Fv5.A0I(r44, c6564NMmA05, objArr);
            r44.A09(236000706, 0);
            2Vu r11 = C6564NMm.A03(r44, objArr, 140);
            r44.A09(236000707, 0);
            62i r7 = AbstractC1601L6u.A0b(r44);
            if (!AbstractC5346Mmq.A0P(r44, MGU.A0f)) {
                1Rt r2 = this.A00;
                ArrayList arrayListA0z = 001.A0z();
                boolean zA03 = AbstractC5253Mkf.A03(r44);
                int iA06 = AbstractC5346Mmq.A06(r44, MGY.A24, null);
                int iA07 = AbstractC5346Mmq.A06(r44, MGY.A2f, null);
                arrayListA0z.add(new C3691LxB(null, this.A01, new iOU(), null, null, null, null, null, null, C5337Mmh.A07(this.A02.A03, this.A03), null, C6564NMm.A05(137), C6564NMm.A05(138), this.A04, null, NPT.A01(36), iA06, iA07, 8388659, 8, 8, 0, zA03, true, false, false, false, false, true, true));
                return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            boolean zA04 = AbstractC5253Mkf.A03(r44);
            int iA08 = AbstractC5346Mmq.A06(r44, MGY.A24, null);
            int iA09 = AbstractC5346Mmq.A06(r44, MGY.A2f, null);
            DisplayMetrics displayMetricsA0A = Fv5.A0A(r44.A0D);
            int i = displayMetricsA0A.widthPixels;
            double d = (int) (i / displayMetricsA0A.density);
            float f = (float) (0.8d * d);
            float f2 = (float) (d * 0.1d);
            double d2 = ((double) i) * 0.1d;
            20X r8 = 1Rt.A02;
            ArrayList arrayListA0z2 = 001.A0z();
            List list = this.A02.A03;
            1Rt r12 = 2H1.A02(Fv6.A0W(2QL.A08(AbstractC1601L6u.A0X(r8, new C3691LxB(null, null, null, null, (Integer) r11.getValue(), null, null, null, null, C5337Mmh.A07(list, this.A03), null, C6564NMm.A05(139), null, this.A04, null, new C6624NOv(r37, r7, this, d2), iA08, iA09, 8388659, 8, 8, 0, zA04, true, false, false, false, false, true, true), arrayListA0z2), Fv8.A0o()), 2J6.A0W()));
            ArrayList arrayListA0z3 = 001.A0z();
            C6612NOj c6612NOjA03 = C6612NOj.A03(r11, 130);
            csz.A0q(r7, 1);
            C3062Ln0 c3062Ln0 = new C3062Ln0();
            c3062Ln0.A05 = list;
            c3062Ln0.A04 = r7;
            c3062Ln0.A03 = f;
            c3062Ln0.A00 = f2;
            c3062Ln0.A01 = f2;
            c3062Ln0.A02 = 8.0f;
            c3062Ln0.A06 = c6612NOjA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c3062Ln0);
            arrayListA0z2.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r44.A07();
            throw th;
        }
    }
}
