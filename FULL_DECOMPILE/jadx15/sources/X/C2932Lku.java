package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2932Lku extends 1NX {
    public int A00;
    public long A01;
    public MigColorScheme A02;
    public boolean A03;
    public boolean A04;

    public 1Jx render(2Gk r55) {
        1Rt r44;
        ArrayList arrayListA0z;
        int i;
        csz.A0q(r55, 0);
        r55.A09(692736452, 0);
        try {
            2mH r13 = 1QY.A04;
            2mN r14 = 1QY.A05(r13, "nux_tap_through_transition");
            61W r2 = 2ae.A0A;
            r14.A04(r2);
            Integer num = 0Rv.A0N;
            Fv5.A1V(r14, num, 100.0f);
            AbstractC1601L6u.A1S(r14, 300);
            2mN r1 = 1QY.A05(r13, "nux_tap_through_transition");
            61W r3 = 2ae.A00;
            float fA01 = Fv6.A01(r1, r3);
            AbstractC1601L6u.A1S(r1, 300);
            Fv3.A1Q(r55, new 2mN[]{r14, r1});
            r55.A07();
            r55.A09(692736453, 0);
            2mN r4 = AbstractC1603L6w.A0P(r13, r2, "nux_reactions_transition");
            Fv5.A1V(r4, num, -50.0f);
            AbstractC1601L6u.A1S(r4, 300);
            2mN r5 = AbstractC1603L6w.A0P(r13, r3, "nux_reactions_transition");
            r5.A01(fA01);
            AbstractC1601L6u.A1S(r5, 300);
            Fv3.A1Q(r55, new 2mN[]{r4, r5});
            20X r6 = Fv3.A0R(r55);
            1Rt r7 = Fv6.A0Z(2H1.A08(r6, 100.0f), Fv5.A0p(), this.A01);
            if (this.A03) {
                r7 = 2H1.A03(r7, 100.0f);
            }
            2JS r41 = 2JS.A04;
            2JR r42 = 2JR.A06;
            ArrayList arrayListA0z2 = 001.A0z();
            int i2 = this.A00;
            if (i2 == 0) {
                String strA0I = 2ZT.A0I(r55, 2132036007);
                20V r21 = 20V.A07;
                MigColorScheme migColorScheme = this.A02;
                2QF r19 = 2QF.A0B;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                1Rt r16 = 2H1.A0L(r6, Fv5.A0m());
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                5dD r15 = 1VA.A03;
                2QN r18 = 2QN.A04;
                arrayListA0z2.add(new 2QO(alignment, truncateAt, r15, (5nA) null, r16, (2Qs) null, r18, r19, (5Dq) null, r21, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, fA01, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                String strA0I2 = 2ZT.A0I(r55, 2132036006);
                arrayListA0z2.add(new 2QO(alignment, truncateAt, r15, (5nA) null, (1Rt) null, (2Qs) null, r18, 2QF.A0D, (5Dq) null, 20V.A02, migColorScheme, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, fA01, Float.MAX_VALUE, Integer.MAX_VALUE, 0, 18, true, false, true, false, false, false, false));
            } else {
                1PS r12 = r55.A0D;
                if (i2 == 1) {
                    1Rt r10 = 4bK.A01(r12, r6, "nux_tap_through_transition");
                    ArrayList arrayListA0z3 = 001.A0z();
                    20V r22 = 20V.A07;
                    MigColorScheme migColorScheme2 = this.A02;
                    2QF r110 = 2QF.A0B;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
                    1Rt r17 = 2H1.A0L(r6, Fv5.A0m());
                    TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                    5dD r111 = 1VA.A03;
                    2QN r112 = 2QN.A04;
                    arrayListA0z3.add(new 2QO(alignment2, truncateAt2, r111, (5nA) null, r17, (2Qs) null, r112, r110, (5Dq) null, r22, migColorScheme2, (4Yd) null, (4Yc) null, "☝️", (CharSequence) null, (CharSequence) null, 1.0f, fA01, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                    String strA0I3 = 2ZT.A0I(r55, 2132036011);
                    arrayListA0z3.add(new 2QO(alignment2, truncateAt2, r111, (5nA) null, (1Rt) null, (2Qs) null, r112, 2QF.A0D, (5Dq) null, 20V.A02, migColorScheme2, (4Yd) null, (4Yc) null, strA0I3, (CharSequence) null, (CharSequence) null, 1.0f, fA01, Float.MAX_VALUE, Integer.MAX_VALUE, 0, 18, true, false, true, false, false, false, false));
                    arrayListA0z2.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                } else {
                    if (i2 == 2) {
                        r44 = 4bK.A01(r12, r6, "nux_reactions_transition");
                        arrayListA0z = 001.A0z();
                        i = 2132036008;
                    } else {
                        r44 = 4bK.A01(r12, r6, "nux_swipe_transition");
                        arrayListA0z = 001.A0z();
                        i = 2132036009;
                        if (this.A04) {
                            i = 2132036011;
                        }
                    }
                    String strA0I4 = 2ZT.A0I(r55, i);
                    20V r20 = 20V.A02;
                    MigColorScheme migColorScheme3 = this.A02;
                    arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, r20, migColorScheme3, (4Yd) null, (4Yc) null, strA0I4, (CharSequence) null, (CharSequence) null, 1.0f, fA01, Float.MAX_VALUE, Integer.MAX_VALUE, 0, 18, true, false, true, false, false, false, false));
                    arrayListA0z2.add(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r41, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                }
            }
            return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r55.A07();
            throw th;
        }
    }
}
