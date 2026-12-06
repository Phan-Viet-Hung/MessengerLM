package X;

import app.hushmessenger.extension.MaterialYouTheme;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3224Lpc extends 1NX {
    public LDN A00;
    public static final 7HS A02 = 7HS.A0A;
    public static final 7HS A01 = 7HS.A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r71) throws 0S4 {
        7HS r33;
        int i;
        csz.A0q(r71, 0);
        LDN ldn = this.A00;
        N50 n50A00 = AbstractC4531MTi.A00(ldn.A03, null);
        r71.A09(-157366894, 0);
        try {
            1PX r11 = (1PX) 2Gp.A00(r71, C1655L8w.A01(90), new Object[0]);
            r71.A07();
            r71.A09(-157366893, 0);
            C4766MbJ c4766MbJ = (C4766MbJ) 4a9.A01(r71, ldn.A0C);
            r71.A07();
            r71.A09(-157366892, 0);
            boolean zA1b = AbstractC1603L6w.A1b(r71, ldn.A0A);
            r71.A09(-157366891, 0);
            int iA03 = Fv8.A03(r71, NMD.A00(r71, 36), new Object[0]);
            r71.A09(-157366890, 0);
            2Vw.A00(r71, new NMJ(15, c4766MbJ, this, r11), new Object[]{ldn});
            r71.A07();
            List list = c4766MbJ.A01;
            if (list == null || list.isEmpty()) {
                return new 2IP(Fv5.A0R(1Rt.A02, 560.0f), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            }
            20X r21 = 1Rt.A02;
            1Rt r60 = Fv6.A0P(r21, 2J6.A0V());
            ArrayList arrayListA0z = 001.A0z();
            2JS r54 = 2JS.A04;
            2JR r55 = 2JR.A03;
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r71, 2132029952);
            MGV mgv = MGV.A0b;
            MGY mgy = MGY.A2d;
            long jA0O = 2J6.A0O();
            C4035M9g c4035M9gA00 = C4035M9g.A00(jA0O);
            1QN r28 = 1QN.A01;
            1RT r30 = 1RT.A03;
            arrayListA0z2.add(new C3489Ltt(null, null, null, r28, null, r30, mgy, mgv, c4035M9gA00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            if (zA1b) {
                r33 = A02;
                i = 2132040400;
            } else {
                r33 = A01;
                i = 2132040401;
            }
            arrayListA0z2.add(new Gad(2H1.A0H(Fv7.A0V(2QL.A0B(2QL.A06(r21), Fv8.A0o())), Fv5.A0t()), r33, (Integer) null, Integer.valueOf(iA03), 2ZT.A0I(r71, i), C6609NOg.A01(this, 66), 12, 1, true));
            arrayListA0z.add(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z2, false));
            long jA0c = 2J6.A0c(72.0f);
            1Rt r32 = 2QR.A04(ANS.A0P(r21, jA0c), C6609NOg.A01(n50A00, 67));
            ArrayList arrayListA0z3 = 001.A0z();
            ArrayList arrayListA02 = 39B.A02(list);
            int iA0B = 0;
            for (Object obj : list) {
                int i2 = iA0B + 1;
                if (iA0B < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C4449MPz c4449MPz = (C4449MPz) obj;
                String str = c4449MPz.A02;
                if (str == null) {
                    throw 001.A0Q("Required value was null.");
                }
                String str2 = c4449MPz.A03;
                if (str2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                String str3 = c4449MPz.A06;
                String str4 = c4449MPz.A07;
                String str5 = c4449MPz.A04;
                Integer numValueOf = str5 != null ? Integer.valueOf(MaterialYouTheme.parseColor(str5)) : null;
                C4436MPl c4436MPl = new C4436MPl();
                c4436MPl.A00 = iA0B;
                c4436MPl.A03 = str;
                c4436MPl.A05 = str2;
                c4436MPl.A04 = str4;
                c4436MPl.A02 = str3;
                c4436MPl.A01 = numValueOf;
                iA0B = AbstractC1600L6t.A0B(c4436MPl, arrayListA02, i2);
            }
            C6609NOg c6609NOgA01 = C6609NOg.A01(this, 68);
            C6605NOc c6605NOc = new C6605NOc(35, r11, this, c4766MbJ);
            C2833LjJ c2833LjJ = new C2833LjJ();
            c2833LjJ.A00 = arrayListA02;
            c2833LjJ.A02 = c6609NOgA01;
            c2833LjJ.A01 = c6605NOc;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c2833LjJ);
            arrayListA0z.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            1Rt r49 = ANS.A0P(r21, jA0c);
            ArrayList arrayListA0z4 = 001.A0z();
            arrayListA0z4.add(new C3489Ltt(null, null, null, r28, null, r30, MGY.A2p, MGV.A0w, C4035M9g.A00(jA0O), 2ZT.A0I(r71, 2132029951), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            1Rt r8 = Fv6.A0P(r21, 2J6.A0U());
            ArrayList arrayListA0z5 = 001.A0z();
            String strA0I2 = 2ZT.A0I(r71, 2132029950);
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A0Y;
            L7M l7mA00 = L7M.A00(n50A00, this, c4766MbJ, r11, 61);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z5.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I2, num, num2, num, numA0w, numA0w, l7mA00, true, false));
            arrayListA0z5.add(new C3485Ltp(AbstractC5321MmQ.A02(Fv6.A0t()), null, null, null, null, null, null, null, 2ZT.A0I(r71, 2132029953), num, 0Rv.A0N, num, numA0w, numA0w, C6568NMq.A01(n50A00, this, 93), true, false));
            arrayListA0z4.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            return new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r71.A07();
            throw th;
        }
    }
}
