package X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lv5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3562Lv5 extends 1NX {
    public static final List A0A = Arrays.asList(Float.valueOf(62.0f), Float.valueOf(78.0f), Float.valueOf(50.0f), Float.valueOf(70.0f), Float.valueOf(56.0f), Float.valueOf(74.0f));
    public long A00;
    public ThreadKey A01;
    public MigColorScheme A02;
    public List A03;
    public Set A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function1 A08;
    public boolean A09;

    public static final 2IP A03(float f, float f2, int i, int i2, int i3) {
        2JR r11 = 2JR.A03;
        1Rt r6 = 2H1.A0N(Fv6.A0K(1Rt.A02, i2), Fv7.A0w(f2));
        ArrayList arrayListA0z = 001.A0z();
        Fv9.A18(L78.A00.A0O(f).A0P(Fv3.A04(i2 - 4)), ANb.A00(i), ANe.A04, arrayListA0z, i3);
        return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r11, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r121) {
        2IP r1;
        2IP r0;
        csz.A0q(r121, 0);
        r121.A09(-1777425725, 0);
        try {
            L75 l75A04 = L75.A04(60);
            Object[] objArr = 1OA.A00;
            2Vu r30 = ANR.A0U(r121, l75A04, objArr);
            r121.A09(-1777425724, 0);
            2Vu r6 = ANR.A0U(r121, L75.A04(59), objArr);
            r121.A09(-1777425723, 0);
            List list = this.A03;
            List listA15 = Fv6.A15(r121, C6569NMr.A03(r30, this, 126), new Object[]{list, r30.getValue()});
            r121.A09(-1777425722, 0);
            List listA16 = Fv6.A15(r121, new SXn(listA15, this, 27), new Object[]{listA15, Long.valueOf(this.A00)});
            r121.A09(-1777425721, 0);
            4MH r2 = 4MH.A0E;
            1PS r15 = r121.A0D;
            int iA06 = AbstractC5343Mmn.A06(r2, r15, r121);
            r121.A07();
            r121.A09(-1777425720, 0);
            int iA07 = AbstractC5343Mmn.A06(4MH.A0F, r15, r121);
            r121.A07();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            20X r4 = 1Rt.A02;
            1Rt r110 = Fv5.A0X(r4, this.A02);
            ArrayList arrayListA0z = 001.A0z();
            String strA0x = Fv3.A0x(r30);
            1Pz r5 = (1Pz) r6.getValue();
            faY fay = new faY(r30, 21);
            2JS r96 = 2JS.A04;
            long jA0E = 2J6.A0E();
            1Rt r55 = 2H1.A0m(r4, 1S9.A06(jA0E), Fv5.A0u());
            ArrayList arrayListA0z2 = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r3 = 2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null);
            long jA0B = 2J6.A0B();
            1Rt r32 = Fv6.A0O(20Y.A0G(2H1.A09(r3, jA0B), this.A02.CzP()), jA0E);
            ArrayList arrayListA0z3 = 001.A0z();
            ady adyVar = ady.ADL;
            EnumC4250MHz enumC4250MHz = EnumC4250MHz.OUTLINE;
            1js r44 = 1js.A29;
            EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_16;
            arrayListA0z3.add(new C1834LHb(adyVar, enumC4248MHx, enumC4250MHz, r44, null, false));
            APr aPrA04 = APp.A04(r15, 0);
            aPrA04.A2A(2ZT.A0I(r121, 2132027691));
            aPrA04.A24(14.0f);
            aPrA04.A0v(0);
            aPrA04.A0Q(1.0f);
            aPrA04.A1Z(2J8.A08, 8.0f);
            aPrA04.A1V(r5);
            aPrA04.A29(new 2LP((1PS) null, (Function0) null, L8W.A03(fay, 6)));
            APp aPpA23 = aPrA04.A23();
            if (aPpA23 != null) {
                arrayListA0z3.add(aPpA23);
            }
            if (strA0x.length() > 0) {
                2JR r97 = 2JR.A03;
                1Rt r91 = 20Y.A0T(Fv6.A0V(Fv7.A0V(r4), 2J6.A07()), L89.A00(fay, r121, r5, 40));
                ArrayList arrayListA0z4 = 001.A0z();
                arrayListA0z4.add(new C1834LHb(ady.A76, enumC4248MHx, EnumC4250MHz.FILLED, r44, null, false));
                arrayListA0z3.add(new 2JV(r91, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r96, r97, (5tT) null, (String) null, arrayListA0z4, false));
            }
            arrayListA0z2.add(new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r96, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            2JR r38 = 2JR.A03;
            1Rt r7 = Fv4.A0S(r4, jA0B);
            long jA09 = 2J6.A09();
            1Rt r33 = L8W.A00(Fv6.A0V(r7, jA09), this, 7);
            ArrayList arrayListA0z5 = 001.A0z();
            ady adyVar2 = ady.A8I;
            1js r48 = 1js.A1e;
            EnumC4248MHx enumC4248MHx2 = EnumC4248MHx.SIZE_24;
            arrayListA0z5.add(new C1834LHb(adyVar2, enumC4248MHx2, enumC4250MHz, r48, null, false));
            arrayListA0z2.add(new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r96, r38, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z.add(new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r96, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            long jA0d = 2J6.A0d(16);
            1Rt r61 = L8W.A00(Fv8.A0W(r4, jA0d, jA0E), this, 5);
            ArrayList arrayListA0z6 = 001.A0z();
            1Rt r34 = Fv6.A0Q(r4, jA0E);
            ArrayList arrayListA0z7 = 001.A0z();
            arrayListA0z7.add(new C1834LHb(ady.A6r, enumC4248MHx2, enumC4250MHz, r48, null, false));
            arrayListA0z6.add(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
            String strA0I = 2ZT.A0I(r121, 2132027690);
            20V r41 = 20V.A0C;
            2QF r39 = 2QF.A0B;
            MigColorScheme migColorScheme = this.A02;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r35 = 1VA.A03;
            2QN r310 = 2QN.A04;
            arrayListA0z6.add(new 2QO(alignment, truncateAt, r35, (5nA) null, (1Rt) null, (2Qs) null, r310, r39, (5Dq) null, r41, migColorScheme, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            arrayListA0z.add(new 2JV(r61, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r96, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            if (this.A09 && list.isEmpty()) {
                1Rt r16 = Fv6.A0R(r4, jA0d);
                ArrayList arrayListA0z8 = 001.A0z();
                int i = 0;
                do {
                    1Rt r29 = Fv8.A0W(r4, jA0d, jA0E);
                    ArrayList arrayListA0z9 = 001.A0z();
                    arrayListA0z9.add(A03(18k.A02(AbstractC1602L6v.A14(A0A, i)), 0.0f, i, 20, iA06));
                    arrayListA0z9.add(A03(22.0f, 2.0f, i, 16, iA07));
                    arrayListA0z8.add(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
                    i++;
                } while (i < 6);
                r1 = new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
            } else if (listA15.isEmpty()) {
                String strA0I2 = 2ZT.A0I(r121, Fv7.A1b(r30) ^ true ? 2132027688 : 2132027687);
                1Rt r14 = 2QL.A0Q(Fv6.A0X(r4, 2J6.A0J()), (1S9) null, fValueOf, (Float) null, (Float) null);
                ArrayList arrayListA0z10 = 001.A0z();
                arrayListA0z10.add(new 2QO(alignment, truncateAt, r35, (5nA) null, (1Rt) null, 2Qs.A02, r310, 2QF.A0D, (5Dq) null, 20V.A02, this.A02, (4Yd) null, (4Yc) null, strA0I2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                r1 = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false);
            } else {
                1Rt r36 = 2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null);
                long jA07 = ANS.A07();
                6C6 r31 = 8et.A0U;
                04s r8 = r15.A03.A01;
                XTE xte = r8.A06;
                boolean z = r8.A0O;
                boolean z2 = r8.A0g;
                Integer num = 0Rv.A00;
                8ek r9 = Fv3.A0b(r15);
                Iterator it = listA16.iterator();
                while (it.hasNext()) {
                    02y r10 = 18k.A1B(it);
                    int iA0E = AbstractC1602L6v.A0E(r10);
                    List<Qku> list2 = (List) r10.second;
                    if (!list2.isEmpty()) {
                        String strA0V = 0SF.A0V("header:", iA0E);
                        long jA0G = 2J6.A0G();
                        1Rt r85 = 2H1.A0j(Fv6.A0O(r4, jA0G), 1S9.A06(jA0G), Fv5.A0r());
                        ArrayList arrayListA0z11 = 001.A0z();
                        String strA0I3 = 2ZT.A0I(r9, iA0E);
                        20V r65 = 20V.A04;
                        2QF r63 = 2QF.A0D;
                        MigColorScheme migColorScheme2 = this.A02;
                        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                        arrayListA0z11.add(new 2QO(alignment2, truncateAt2, r35, (5nA) null, (1Rt) null, (2Qs) null, r310, r63, (5Dq) null, r65, migColorScheme2, (4Yd) null, (4Yc) null, strA0I3, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                        8ek.A02(new 2JV(r85, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false), r9, strA0V);
                        for (Qku qku : list2) {
                            String str = qku.A03;
                            1Rt r98 = C6616NOn.A00(20Y.A0G(Fv8.A0W(r4, jA0G, jA0E), csz.areEqual(qku.A01, this.A01) ? this.A02.CzP() : 0), qku, this, 85);
                            ArrayList arrayListA0z12 = 001.A0z();
                            1Rt r100 = 2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null);
                            ArrayList arrayListA0z13 = 001.A0z();
                            if (this.A04.contains(qku.A03)) {
                                r0 = A03(70.0f, 0.0f, 0, 20, iA06);
                            } else {
                                String strA0I4 = qku.A05;
                                if (QJX.A19(strA0I4)) {
                                    strA0I4 = 2ZT.A0I(r9, 2132027696);
                                }
                                r0 = new 2QO(alignment2, truncateAt2, r35, (5nA) null, (1Rt) null, (2Qs) null, r310, r39, (5Dq) null, 20V.A0D, this.A02, (4Yd) null, (4Yc) null, strA0I4, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
                            }
                            arrayListA0z13.add(r0);
                            String str2 = qku.A04;
                            if (!QJX.A19(str2)) {
                                arrayListA0z13.add(new 2QO(alignment2, truncateAt2, r35, (5nA) null, ANS.A0P(r4, 2J6.A0d(2)), (2Qs) null, r310, r63, (5Dq) null, r65, this.A02, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
                            }
                            arrayListA0z12.add(new 2IP(r100, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false));
                            if (qku.A07) {
                                arrayListA0z12.add(new 2JV(20Y.A0G(Fv6.A0V(Fv4.A0S(r4, jA09), jA0E), this.A02.C4J()), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                            }
                            8ek.A02(new 2JV(r98, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r96, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false), r9, str);
                        }
                    }
                }
                r1 = new 8er(r31, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r36, (2rI) null, (5pK) null, 9Pv.A0A(r15, xte, AbstractC1601L6u.A03(r15, 1, jA07), z, z2), r9.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
            }
            arrayListA0z.add(r1);
            return new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r121.A07();
            throw th;
        }
    }
}
