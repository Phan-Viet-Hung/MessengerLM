package X;

import android.content.Context;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3025LmP extends 1NX {
    public C5305Mm2 A00;
    public ScheduleMessageViewModel A01;
    public C4431MPg A02;
    public C3246Lpy A03;
    public C3246Lpy A04;
    public boolean A05;

    /* JADX WARN: Code duplicated, block: B:22:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00df  */
    /* JADX WARN: Code duplicated, block: B:36:0x011f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0137  */
    /* JADX WARN: Code duplicated, block: B:41:0x0176  */
    public 1Jx render(2Gk r56) {
        boolean z;
        int i;
        String strA0J;
        boolean z2;
        20X r5;
        Float fValueOf;
        ArrayList arrayListA0z;
        C3246Lpy c3246Lpy;
        ArrayList arrayListA0z2;
        int i2;
        Context context = Fv3.A0N(r56).A0B;
        csz.A0n(context);
        6wt r9 = AbstractC1600L6t.A0r();
        r56.A09(-1856256436, 0);
        try {
            C5331Mmb c5331Mmb = (C5331Mmb) 4a9.A01(r56, this.A01.A0A);
            r56.A07();
            r56.A09(-1856256435, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r56);
            r56.A09(-1856256434, 0);
            C4431MPg c4431MPg = this.A02;
            2Vw.A00(r56, C6563NMl.A03(this, 91), new Object[]{c4431MPg != null ? c4431MPg.A03 : null});
            r56.A07();
            r56.A09(-1856256433, 0);
            Date date = c5331Mmb.A08;
            String strA15 = AbstractC1602L6v.A15(r56, C6571NMt.A02(c5331Mmb, context, this, 132), new Object[]{date});
            r56.A09(-1856256432, 0);
            String strA16 = AbstractC1602L6v.A15(r56, C6570NMs.A00(c5331Mmb, this, 148), new Object[]{Integer.valueOf(c5331Mmb.A01), Integer.valueOf(c5331Mmb.A02)});
            r56.A09(-1856256431, 0);
            Calendar calendar = (Calendar) C6563NMl.A00(r56, c5331Mmb, new Object[]{date}, 92);
            r56.A07();
            TimeZone timeZone = c5331Mmb.A09;
            String strA04 = AbstractC1605L6y.A04(date, timeZone, c5331Mmb.A0C ? 1 : 0);
            String strA0y = Fv5.A0y(r56, strA15, 0SF.A0b(strA16, strA04), 2132029745);
            boolean zA1U = 001.A1U(c4431MPg);
            if (!QJX.A19(c5331Mmb.A06)) {
                z = c5331Mmb.A0D ? false : true;
            }
            if (!c5331Mmb.A0D) {
                if (zA1U) {
                    strA0J = 2ZT.A0J(r56, strA0y, 2132024067);
                } else {
                    i = 2132029756;
                }
                z2 = c5331Mmb.A0F;
                r5 = 1Rt.A02;
                fValueOf = Float.valueOf(1.0f);
                if (z2) {
                    1Rt r8 = 2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null);
                    ArrayList arrayListA0z3 = 001.A0z();
                    NPS nps = new NPS(this, 0);
                    C3246Lpy c3246Lpy2 = this.A04;
                    csz.A0q(timeZone, 0);
                    C2810Liw c2810Liw = new C2810Liw();
                    c2810Liw.A01 = timeZone;
                    c2810Liw.A02 = nps;
                    c2810Liw.A00 = c3246Lpy2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z3.add(c2810Liw);
                    return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                }
                1Rt r45 = AbstractC1604L6x.A0L(2H1.A0R(2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null), Fv5.A0o()), r9);
                arrayListA0z = 001.A0z();
                c3246Lpy = this.A03;
                if (c3246Lpy != null) {
                    arrayListA0z.add(c3246Lpy);
                }
                1Rt r47 = 2QL.A0Q(r5, (1S9) null, fValueOf, fValueOf, (Float) null);
                C6589NNm c6589NNm = new C6589NNm(context, this, c5331Mmb, calendar, l9pA00, strA16, strA04, strA15, 2);
                long jA07 = ANS.A07();
                arrayListA0z.add(AbstractC5327MmX.A04(r56, r47, c6589NNm, jA07, jA07));
                long jA0G = 2J6.A0G();
                1Rt r10 = ANS.A0P(Fv6.A0O(r5, jA0G), jA0G);
                arrayListA0z2 = 001.A0z();
                i2 = c5331Mmb.A00;
                if (i2 != 0) {
                    String strA0I = 2ZT.A0I(r56, i2);
                    arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0L(r5, Fv5.A0t()), 1QN.A07, null, 1RT.A03, MGY.A1O, MGV.A0A, GqK.A00, strA0I, null, null, null, null, null, 2, 0, 0, false, false, false, false));
                }
                Integer num = 0Rv.A01;
                Integer num2 = 0Rv.A00;
                C6565NMn c6565NMnA00 = C6565NMn.A00(this, 44, zA1U);
                Integer numA0w = AbstractC1600L6t.A0w();
                arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0J, num, num2, num2, numA0w, numA0w, c6565NMnA00, z, false));
                arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                return new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            i = 2132029757;
            if (zA1U) {
                i = 2132029753;
            }
            strA0J = 2ZT.A0I(r56, i);
            z2 = c5331Mmb.A0F;
            r5 = 1Rt.A02;
            fValueOf = Float.valueOf(1.0f);
            if (z2) {
                1Rt r11 = 2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z4 = 001.A0z();
                NPS nps2 = new NPS(this, 0);
                C3246Lpy c3246Lpy3 = this.A04;
                csz.A0q(timeZone, 0);
                C2810Liw c2810Liw2 = new C2810Liw();
                c2810Liw2.A01 = timeZone;
                c2810Liw2.A02 = nps2;
                c2810Liw2.A00 = c3246Lpy3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(c2810Liw2);
                return new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
            }
            1Rt r46 = AbstractC1604L6x.A0L(2H1.A0R(2QL.A0Q(r5, (1S9) null, fValueOf, (Float) null, (Float) null), Fv5.A0o()), r9);
            arrayListA0z = 001.A0z();
            c3246Lpy = this.A03;
            if (c3246Lpy != null) {
                arrayListA0z.add(c3246Lpy);
            }
            1Rt r48 = 2QL.A0Q(r5, (1S9) null, fValueOf, fValueOf, (Float) null);
            C6589NNm c6589NNm2 = new C6589NNm(context, this, c5331Mmb, calendar, l9pA00, strA16, strA04, strA15, 2);
            long jA08 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A04(r56, r48, c6589NNm2, jA08, jA08));
            long jA0G2 = 2J6.A0G();
            1Rt r12 = ANS.A0P(Fv6.A0O(r5, jA0G2), jA0G2);
            arrayListA0z2 = 001.A0z();
            i2 = c5331Mmb.A00;
            if (i2 != 0) {
                String strA0I2 = 2ZT.A0I(r56, i2);
                arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0L(r5, Fv5.A0t()), 1QN.A07, null, 1RT.A03, MGY.A1O, MGV.A0A, GqK.A00, strA0I2, null, null, null, null, null, 2, 0, 0, false, false, false, false));
            }
            Integer num3 = 0Rv.A01;
            Integer num4 = 0Rv.A00;
            C6565NMn c6565NMnA01 = C6565NMn.A00(this, 44, zA1U);
            Integer numA0w2 = AbstractC1600L6t.A0w();
            arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0J, num3, num4, num4, numA0w2, numA0w2, c6565NMnA01, z, false));
            arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r46, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
