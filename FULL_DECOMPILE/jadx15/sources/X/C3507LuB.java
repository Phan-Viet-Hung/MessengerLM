package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LuB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3507LuB extends 1NX {
    public static final 1Rt A03 = 2H1.A0U(2H1.A0a(1Rt.A02, Fv5.A0t(), Fv5.A0l()), Fv5.A0m());
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public InspirationViewModel A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WYh A03(Drawable drawable, 65P r70, 1Rt r71, 1Rt r72, C3507LuB c3507LuB, C5160Mhz c5160Mhz, MBZ mbz, String str, int i, long j, boolean z) throws 0Up {
        int i2;
        Y8I y8i;
        2QA c3579LvM;
        1Rt r12 = 2QR.A04(r71, new NNR(c5160Mhz, c3507LuB, mbz, str, i, 3));
        if (z) {
            i2 = 0;
            y8i = new Y8I(0Rv.A00, 1.0f, 1.0f);
        } else {
            i2 = 0;
            y8i = new Y8I(0Rv.A0N, 0.8f, 0.97f);
        }
        2JS r57 = 2JS.A04;
        2JR r58 = 2JR.A06;
        20X r8 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        int iOrdinal = mbz.ordinal();
        if (iOrdinal == 4 || iOrdinal == 3 || iOrdinal == 1) {
            String str2 = c5160Mhz.A03;
            Fqo fqoA04 = str2 != null ? 8f3.A04(str2, (java.util.Map) null) : null;
            1Rt r41 = 20Y.A02(drawable, 2QL.A06(Fv7.A0W(r8)));
            2JR r46 = 2JR.A05;
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3489Ltt(null, null, r8.A01(new 38n(2IF.A03, 12.0f)).A01(new 38n(2IF.A05, 12.0f)).A01(new 38n(2IF.A06, 32.0f)), 1QN.A07, null, 1RT.A03, MGY.A2X, MGV.A1k, GqK.A00, c5160Mhz.A02, null, null, null, null, null, 2, i2, i2, i2, i2, i2, i2));
            c3579LvM = new C3579LvM(ImageView.ScaleType.CENTER_CROP, fqoA04, new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r46, (5tT) null, (String) null, arrayListA0z2, i2), r72, fqoA04 != null ? C6206N6k.A00 : C6205N6j.A00, null, null, null, null, null, null, null, null, 150, j, true, i2, i2);
        } else {
            if (iOrdinal == i2) {
                C6615NOm c6615NOmA04 = C6615NOm.A04(c5160Mhz, c3507LuB, 69);
                csz.A0q(c5160Mhz, i2);
                c3579LvM = new C2710LhK();
                c3579LvM.A00 = c5160Mhz;
                c3579LvM.A01 = c6615NOmA04;
            } else {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                Uri uri = c5160Mhz.A00;
                Bitmap bitmapA01 = (uri == null || c5160Mhz.A01 != 0Rv.A01) ? null : AbstractC5322MmR.A01(Fv3.A05(r70), uri);
                1Rt r6 = Fv8.A0S(r8, 75);
                Integer num = c5160Mhz.A01;
                if (num == 0Rv.A01 && bitmapA01 != null) {
                    Bitmap bitmapA02 = AbstractC5322MmR.A02(bitmapA01, 720);
                    8f4 r4 = 8f3.A04;
                    csz.A0q(bitmapA02, i2);
                    c3579LvM = new C3579LvM(ImageView.ScaleType.CENTER_CROP, new 8vy(bitmapA02), null, r6, C6206N6k.A00, null, null, null, null, null, null, null, null, 150, j, true, i2, i2);
                } else if (num == 0Rv.A0C) {
                    c3579LvM = new C2704LhE();
                    c3579LvM.A00 = j;
                    c3579LvM.A01 = r6;
                } else {
                    c3579LvM = AbstractC1600L6t.A0P();
                }
            }
            $StoreFenceHelper.DUMMY_VOLATILE = i2;
        }
        arrayListA0z.add(c3579LvM);
        return AbstractC1600L6t.A0c(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r57, r58, (5tT) null, (String) null, arrayListA0z, i2), r12, y8i, new NNY(c3507LuB, mbz, c5160Mhz, str, i, 1, z), null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r115) throws 0Up {
        2IP r1;
        1PW r2;
        csz.A0q(r115, 0);
        r115.A09(-1922774852, 0);
        try {
            InspirationViewModel inspirationViewModel = this.A02;
            C5134MhY c5134MhY = (C5134MhY) 4a9.A01(r115, inspirationViewModel.A0H);
            r115.A07();
            r115.A09(-1922774851, 0);
            2Vu r11 = AbstractC1602L6v.A0X(r115, C6564NMm.A05(16));
            r115.A09(-1922774850, 0);
            62i r18 = (62i) C6564NMm.A04(r115, new Object[0], 17);
            r115.A07();
            long jA0d = 2J6.A0d(34);
            long jA0d2 = 2J6.A0d(75);
            r115.A09(-1922774849, 0);
            float fA01 = Fv8.A01(r115, C6556NMe.A02(r115, 129), new Object[0]);
            20X r29 = 1Rt.A02;
            long j = ((long) ((int) fA01)) | 9221401712017801216L;
            1Rt r71 = 2H1.A0H(2H1.A0B(r29, j), Fv5.A0r());
            r115.A09(-1922774848, 0);
            float fA02 = Fv8.A01(r115, new C6552NMa(r115, fA01, 14), new Object[0]);
            r115.A09(-1922774847, 0);
            long jA07 = AbstractC1604L6x.A07(r115, C6556NMe.A02(r115, 127), new Object[0]);
            r115.A09(-1922774846, 0);
            float fA03 = Fv8.A01(r115, C6556NMe.A02(r115, 134), new Object[0]);
            r115.A09(-1922774845, 0);
            long jA08 = AbstractC1604L6x.A07(r115, C6556NMe.A02(r115, 132), new Object[0]);
            r115.A09(-1922774844, 0);
            long jA09 = AbstractC1604L6x.A07(r115, C6556NMe.A02(r115, 131), new Object[0]);
            r115.A09(-1922774843, 0);
            Drawable drawableA06 = Fv6.A06(r115, new NMH(7, jA07, r115, this), new Object[0]);
            r115.A09(523521811, 0);
            Drawable drawableA07 = Fv6.A06(r115, new NMH(8, jA07, r115, this), new Object[0]);
            r115.A09(523521812, 0);
            Unit unit = Unit.INSTANCE;
            InterfaceC6739NTh interfaceC6739NTh = (InterfaceC6739NTh) C6564NMm.A04(r115, new Object[]{unit}, 15);
            r115.A07();
            csz.A0p(interfaceC6739NTh);
            r115.A09(523521813, 0);
            C6570NMs.A01(r115, r11, r18, new Object[]{r11.getValue()}, 62);
            r115.A07();
            r115.A09(523521814, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r115);
            LEK lek = new LEK(this, 5);
            boolean z = c5134MhY.A04;
            r115.A09(523521815, 0);
            2Vw.A00(r115, new C6565NMn(r115, 37, z), new Object[]{Boolean.valueOf(z)});
            r115.A07();
            r115.A09(523521816, 0);
            6CF r36 = (6CF) 2Gp.A00(r115, C6556NMe.A02(r115, 128), new Object[]{unit});
            r115.A07();
            r115.A09(523521817, 0);
            6CF r70 = (6CF) 2Gp.A00(r115, C6556NMe.A02(r115, 133), new Object[]{unit});
            r115.A07();
            AbstractC4269MIs abstractC4269MIs = c5134MhY.A00;
            r115.A09(523521818, 0);
            Function0 function0A11 = Fv3.A11(r115, C6556NMe.A02(this, 130));
            r115.A09(523521819, 0);
            Function1 function1A03 = C6613NOk.A03(r115, this, 48);
            r115.A09(523521820, 0);
            Function1 function1A04 = C6613NOk.A03(r115, this, 50);
            r115.A09(523521842, 0);
            Function1 function1A05 = C6613NOk.A03(r115, this, 49);
            r115.A09(523521843, 0);
            Function1 function1A06 = C6613NOk.A03(r115, this, 51);
            boolean z2 = inspirationViewModel.A0O;
            C5738Muk c5738Muk = z2 ? new C5738Muk(r115, l9pA00) : null;
            2JS r108 = 2JS.A04;
            2JR r109 = 2JR.A03;
            1Rt r104 = C6613NOk.A00(this.A00, this, 46);
            ArrayList arrayListA0z = 001.A0z();
            if (abstractC4269MIs instanceof M5C) {
                1Rt r74 = 2QL.A0Q(2H1.A08(r29, 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                long jA010 = ANS.A07();
                6C6 r35 = 8et.A0U;
                1PS r5 = r115.A0D;
                04s r0 = r5.A03.A01;
                boolean z3 = r0.A0O;
                XTE xte = r0.A06;
                boolean z4 = r0.A0g;
                Integer num = 0Rv.A00;
                8el r78 = new 8el();
                int i = 0;
                do {
                    1Rt r86 = Fv5.A0Q(r29, 100.0f);
                    ArrayList arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(new C3432Lsy(AbstractC5321MmQ.A05(Fv5.A0m(), 1S9.A06(jA08), 1S9.A06(jA09)), 1S9.A06(jA07), Fv4.A0d((int) fA02), Fv5.A0n(), null, null, null, num, i));
                    1Rt r40 = 2H1.A09(2H1.A08(r29, 100.0f), j);
                    8ek r7 = Fv3.A0b(r5);
                    int i2 = i + 5;
                    for (int i3 = i; i3 < i2; i3++) {
                        String strA0A = 0SF.A0A(i, i3, "glimmer_", "_");
                        ArrayList arrayListA0z3 = 001.A0z();
                        1S9 r43 = 1S9.A06(jA07);
                        Float fValueOf = Float.valueOf(100.0f);
                        arrayListA0z3.add(new C3432Lsy(null, r43, null, null, null, fValueOf, fValueOf, num, i3));
                        8ek.A02(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), r7, strA0A);
                    }
                    r2 = r5.A0E;
                    arrayListA0z2.add(new 8er(r35, r36, (5yA) null, (9S6) null, (2Cj) null, r40, (2rI) null, (5pK) null, 9Pv.A07(r5, xte, AbstractC1600L6t.A08(r2, 1, jA010), z3, z4), r7.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                    8el.A01(new 2IP(r86, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), r78, (9Ua) null, (Integer) null, Integer.valueOf(i), -1.0f, -1.0f, false, true);
                    i++;
                } while (i < 4);
                arrayListA0z.add(new 8er(r35, r70, (5yA) null, (9S6) null, (2Cj) null, r74, (2rI) null, (5pK) null, 9Pv.A01(r5, xte, AbstractC1600L6t.A08(r2, 1, jA010), z3, z4), r78, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            } else if (abstractC4269MIs instanceof M59) {
                1Rt r38 = AbstractC1603L6w.A0G(2QL.A0Q(2H1.A08(r29, 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null));
                C6556NMe c6556NMeA02 = C6556NMe.A02(r11, 121);
                long jA011 = ANS.A07();
                6C6 r33 = 8et.A0U;
                1PS r13 = r115.A0D;
                04s r3 = r13.A03.A01;
                boolean z5 = r3.A0O;
                XTE xte2 = r3.A06;
                boolean z6 = r3.A0g;
                Integer num2 = 0Rv.A00;
                C5727MuZ c5727MuZ = new C5727MuZ(r13);
                if (c5134MhY.A03) {
                    int iOrdinal = inspirationViewModel.A07.ordinal();
                    if (iOrdinal == 1) {
                        1Rt r41 = A03;
                        ArrayList arrayListA0z4 = 001.A0z();
                        arrayListA0z4.add(new C3284Lqa(C6556NMe.A02(this, 122), C6556NMe.A02(this, 123), C6556NMe.A02(this, 124)));
                        r1 = new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                    } else {
                        if (iOrdinal != 0) {
                            throw 18k.A1A();
                        }
                        InterfaceC6707NSb interfaceC6707NSb = this.A01;
                        csz.A0n(interfaceC6707NSb);
                        C3916M4g c3916M4g = C3916M4g.A00;
                        1Rt r90 = A03;
                        ArrayList arrayListA0z5 = 001.A0z();
                        C6556NMe c6556NMeA03 = C6556NMe.A02(this, 120);
                        boolean zE1N = interfaceC6739NTh.E1N(c5727MuZ.A00.A0B, interfaceC6707NSb, "meta-ai://chat");
                        C6561NMj c6561NMj = new C6561NMj(c5727MuZ, this, interfaceC6739NTh, 10);
                        C6561NMj c6561NMj2 = new C6561NMj(c5727MuZ, this, interfaceC6739NTh, 11);
                        String strA0I = 2ZT.A0I(c5727MuZ, 2132029170);
                        String strA0k = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb), 1225827401930572337L);
                        if (strA0k.length() != 0) {
                            strA0I = strA0k;
                        }
                        String strA0I2 = 2ZT.A0I(c5727MuZ, 2132029169);
                        String strA0k2 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb), 1225827401930637874L);
                        if (strA0k2.length() != 0) {
                            strA0I2 = strA0k2;
                        }
                        String strA0I3 = 2ZT.A0I(c5727MuZ, 2132029168);
                        String strA0k3 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb), 1225827401930768947L);
                        if (strA0k3.length() != 0) {
                            strA0I3 = strA0k3;
                        }
                        String strA0I4 = 2ZT.A0I(c5727MuZ, 2132029167);
                        String strA0k4 = 18m.A0k(AbstractC1600L6t.A0V(interfaceC6707NSb), 1225827401930834484L);
                        if (strA0k4.length() != 0) {
                            strA0I4 = strA0k4;
                        }
                        arrayListA0z5.add(new C3444LtA(C5340Mmk.A02(interfaceC6707NSb), strA0I, strA0I2, strA0I3, strA0I4, c6556NMeA03, c6561NMj, c6561NMj2, 1, zE1N));
                        r1 = new 2IP(r90, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
                    }
                    C5727MuZ.A00(r1, c5727MuZ, "upsell_component", false, true);
                }
                if (inspirationViewModel.A0J) {
                    MGY mgy = MGY.A2d;
                    MGV mgv = MGV.A1k;
                    MGY mgy2 = MGY.A0M;
                    csz.A0q(function1A03, 0);
                    C3137LoD c3137LoD = new C3137LoD();
                    c3137LoD.A06 = function1A03;
                    c3137LoD.A08 = function1A04;
                    c3137LoD.A07 = function1A05;
                    c3137LoD.A09 = function1A06;
                    c3137LoD.A0A = true;
                    c3137LoD.A04 = mgy;
                    c3137LoD.A05 = mgv;
                    c3137LoD.A03 = mgy2;
                    c3137LoD.A00 = 2132029210;
                    c3137LoD.A01 = 2132029735;
                    c3137LoD.A02 = 2132029886;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C5727MuZ.A00(c3137LoD, c5727MuZ, "flow_header", false, true);
                }
                1G5 r4 = 7Br.A1D();
                r4.element = new String();
                M59 m59 = (M59) abstractC4269MIs;
                C5727MuZ.A01(c5727MuZ, C5746Mus.A00, null, QJb.A1a(m59.A01), L82.A01(157), new NPR(drawableA07, drawableA06, r36, r71, this, function0A11, r4, fA03, fA01, m59.A00, 0, jA07, jA08, jA09, jA0d, jA0d2));
                arrayListA0z.add(new 8er(r33, (6CF) null, (5yA) null, lek, (2Cj) null, r38, (2rI) null, c5738Muk, 9Pv.A01(r13, xte2, AbstractC1601L6u.A03(r13, 1, jA011), z5, z6), c5727MuZ.A01, r18, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, c6556NMeA02, (1X4) null, (1X4) null, true, true, true, true, false));
            } else if (abstractC4269MIs instanceof M5B) {
                arrayListA0z.add(new C3243Lpv(r29, C6556NMe.A02(this, 125)));
            } else {
                if (!(abstractC4269MIs instanceof M5A)) {
                    throw 18k.A1A();
                }
                1Rt r6 = 2QL.A0Q(2H1.A08(r29, 100.0f), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
                long jA012 = 2J6.A09();
                1Rt r39 = ANS.A0P(r6, jA012);
                C6556NMe c6556NMeA04 = C6556NMe.A02(r11, 126);
                long jA013 = ANS.A07();
                6C6 r34 = 8et.A0U;
                1PS r8 = r115.A0D;
                04s r9 = r8.A03.A01;
                boolean z7 = r9.A0O;
                XTE xte3 = r9.A06;
                boolean z8 = r9.A0g;
                Integer num3 = 0Rv.A00;
                C5727MuZ c5727MuZ2 = new C5727MuZ(r8);
                M5A m5a = (M5A) abstractC4269MIs;
                int i4 = m5a.A01;
                1Rt r42 = 2H1.A0U(2H1.A0a(r29, 1S9.A06(jA012), Fv5.A0l()), Fv5.A0m());
                ArrayList arrayListA0z6 = 001.A0z();
                boolean zE1M = interfaceC6739NTh.E1M(c5727MuZ2.A00.A0B, this.A01);
                C6571NMt c6571NMtA02 = C6571NMt.A02(c5727MuZ2, interfaceC6739NTh, this, 109);
                C6571NMt c6571NMtA03 = C6571NMt.A02(c5727MuZ2, interfaceC6739NTh, this, 110);
                C2883Lk7 c2883Lk7 = new C2883Lk7();
                c2883Lk7.A01 = c6571NMtA02;
                c2883Lk7.A02 = c6571NMtA03;
                c2883Lk7.A03 = zE1M;
                c2883Lk7.A00 = i4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z6.add(c2883Lk7);
                C5727MuZ.A00(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false), c5727MuZ2, "upsell_component", false, true);
                if (inspirationViewModel.A0J) {
                    MGY mgy3 = MGY.A2d;
                    MGV mgv2 = MGV.A1k;
                    MGY mgy4 = MGY.A0M;
                    csz.A0q(function1A03, 0);
                    C3137LoD c3137LoD2 = new C3137LoD();
                    c3137LoD2.A06 = function1A03;
                    c3137LoD2.A08 = function1A04;
                    c3137LoD2.A07 = function1A05;
                    c3137LoD2.A09 = function1A06;
                    c3137LoD2.A0A = false;
                    c3137LoD2.A04 = mgy3;
                    c3137LoD2.A05 = mgv2;
                    c3137LoD2.A03 = mgy4;
                    c3137LoD2.A00 = 2132029210;
                    c3137LoD2.A01 = 2132029735;
                    c3137LoD2.A02 = 2132029886;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C5727MuZ.A00(c3137LoD2, c5727MuZ2, "flow_header", false, true);
                }
                1G5 r10 = 7Br.A1D();
                r10.element = new String();
                C5727MuZ.A01(c5727MuZ2, C5747Mut.A00, null, QJb.A1a(m5a.A02), L82.A01(159), new NPR(drawableA06, drawableA07, r36, r71, this, function0A11, r10, fA01, fA03, m5a.A00, 1, jA07, jA08, jA09, jA0d, jA0d2));
                arrayListA0z.add(new 8er(r34, (6CF) null, (5yA) null, lek, (2Cj) null, r39, (2rI) null, c5738Muk, 9Pv.A01(r8, xte3, AbstractC1601L6u.A03(r8, 1, jA013), z7, z8), c5727MuZ2.A01, r18, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, c6556NMeA04, (1X4) null, (1X4) null, true, true, true, true, false));
            }
            if (z2) {
                arrayListA0z.add(new C3484Lto(AbstractC5346Mmq.A0H(r115, 2H1.A08(r29, 100.0f), MGY.A1t, null), l9pA00, MGT.A08, "", c5134MhY.A01, null, null, null, null, null, null, C6613NOk.A04(this, 47), 0, ANS.A07(), true, false, true));
            }
            return new 2IP(r104, (1S9) null, (1S9) null, (2JS) null, r108, r109, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r115.A07();
            throw th;
        }
    }
}
