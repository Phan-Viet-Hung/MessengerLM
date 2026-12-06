package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LtK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3454LtK extends 1NX {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;

    public static final C3288Lqe A03(65P r2, 7HS r3, String str) {
        return new C3288Lqe(2Jv.A07(1Rt.A02, str), r3, AbstractC5346Mmq.A0N(r2, MGY.A2b, null));
    }

    public 1Jx render(2Gk r44) {
        csz.A0q(r44, 0);
        int iA06 = AbstractC5346Mmq.A06(r44, AbstractC5015MfO.A0C, null);
        r44.A09(773869712, 0);
        try {
            C1715LBh c1715LBh = (C1715LBh) 2Gp.A00(r44, C6562NMk.A04(r44, 59), new Object[0]);
            20X r4 = Fv3.A0R(r44);
            MGW mgw = MGW.A0n;
            1Jx r13 = null;
            1Rt r15 = 2QL.A0Q(2H1.A0m(AbstractC5346Mmq.A0I(r44, r4, mgw), 1S9.A06(AbstractC5015MfO.A06), 1S9.A06(AbstractC5015MfO.A01)), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
            1Jx r14 = null;
            1Rt r33 = 2QL.A03(2H1.A0G(20Y.A02(AbstractC5015MfO.A00(r44, null, 12.0f, iA06, 1), 20Y.A0d(20Y.A05(c1715LBh, r4), true)), 1S9.A06(AbstractC5015MfO.A02)));
            ArrayList arrayListA0z = 001.A0z();
            Function0 function0 = this.A04;
            if (function0 != null) {
                1Jx r8 = A03(r44, 7HS.A18, 2ZT.A0I(r44, 2132029330));
                String strA0I = 2ZT.A0I(r44, 2132029266);
                if (this.A0A) {
                    r13 = r8;
                } else {
                    r14 = r8;
                }
                arrayListA0z.add(new C3355Lrj(r13, r14, r15, strA0I, function0));
            }
            Function0 function1 = this.A09;
            if (function1 != null) {
                1Jx r16 = A03(r44, 7HS.A17, 2ZT.A0I(r44, 2132029338));
                String strA0I2 = this.A02;
                if (strA0I2 == null) {
                    strA0I2 = 2ZT.A0I(r44, 2132029737);
                }
                1Jx r17 = null;
                if (this.A0A) {
                    r17 = r16;
                    r16 = null;
                }
                arrayListA0z.add(new C3355Lrj(r17, r16, r15, strA0I2, function1));
            }
            Function0 function2 = this.A08;
            if (function2 != null) {
                String strA0I3 = this.A01;
                if (strA0I3 == null) {
                    strA0I3 = 2ZT.A0I(r44, 2132029355);
                }
                1Jx r18 = A03(r44, 7HS.A1Q, strA0I3);
                1Jx r19 = null;
                if (this.A0A) {
                    r19 = r18;
                    r18 = null;
                }
                arrayListA0z.add(new C3355Lrj(r19, r18, r15, strA0I3, function2));
            }
            String strA0I4 = this.A00;
            if (strA0I4 == null) {
                strA0I4 = 2ZT.A0I(r44, 2132029182);
            }
            1Jx r110 = A03(r44, 7HS.A1P, strA0I4);
            boolean z = this.A0A;
            1Jx r111 = null;
            if (z) {
                r111 = r110;
                r110 = null;
            }
            arrayListA0z.add(new C3355Lrj(r111, r110, r15, strA0I4, this.A07));
            Function0 function3 = this.A05;
            if (function3 != null) {
                1Jx r112 = A03(r44, 7HS.A0Q, 2ZT.A0I(r44, 2132029267));
                String strA0I5 = 2ZT.A0I(r44, 2132029268);
                1Jx r113 = null;
                if (z) {
                    r113 = r112;
                    r112 = null;
                }
                arrayListA0z.add(new C3355Lrj(r113, r112, r15, strA0I5, function3));
            }
            Function0 function4 = this.A06;
            if (function4 != null) {
                1Jx r114 = A03(r44, 7HS.A2J, 2ZT.A0I(r44, 2132029334));
                String strA0I6 = 2ZT.A0I(r44, 2132029613);
                1Jx r115 = null;
                if (z) {
                    r115 = r114;
                    r114 = null;
                }
                arrayListA0z.add(new C3355Lrj(r115, r114, r15, strA0I6, function4));
            }
            String str = this.A03;
            if (str != null) {
                arrayListA0z.add(new C3489Ltt(null, null, AbstractC5346Mmq.A0I(r44, Fv6.A0e(r4, 1S9.A06(AbstractC5015MfO.A04), AbstractC5015MfO.A05), mgw), 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A0v, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r44.A07();
            throw th;
        }
    }
}
