package X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3589LvW extends 1NX {
    public static final List A05 = Arrays.asList(10, 50, 100);
    public 1Rt A00;
    public C6002MzC A01;
    public MQF A02;
    public C4847Mce A03;
    public MQJ A04;

    public static MPZ A03(Integer num, String str, Function1 function1, boolean z, boolean z2) {
        csz.A0o(str);
        csz.A0f(function1);
        MPZ mpz = new MPZ();
        mpz.A01 = num;
        mpz.A02 = str;
        mpz.A03 = function1;
        mpz.A04 = z;
        mpz.A05 = z2;
        return mpz;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final C3010LmA A04(MCS mcs, String str, String str2, boolean z) throws 0Up {
        C2786LiY c2786LiY;
        C6002MzC c6002MzC = this.A01;
        Integer num = 0Rv.A1P;
        MCS mcs2 = MCS.TEXT_SECONDARY;
        20X r11 = 1Rt.A02;
        1Jx r2 = c6002MzC.E8D(new C5147Mhm(null, r11, null, mcs2, str, num, 1, true));
        if (z) {
            1Rt r4 = Fv4.A0S(r11, 2J6.A0G());
            c2786LiY = new C2786LiY();
            c2786LiY.A00 = 2132542445;
            c2786LiY.A02 = mcs;
            c2786LiY.A01 = r4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c2786LiY = null;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        20V r16 = 20V.A0C;
        5Dq r14 = AbstractC4925Mdv.A00(mcs);
        MigColorScheme migColorScheme = c6002MzC.A01;
        2QO r6 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r11, (2Qs) null, 2QN.A04, r14, (5Dq) null, r16, migColorScheme, (4Yd) null, (4Yc) null, str2, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, true, false, false, false, false);
        2JS r5 = 2JS.A07;
        long jA06 = 2J6.A06();
        C3010LmA c3010LmA = new C3010LmA();
        c3010LmA.A02 = r2;
        c3010LmA.A03 = r6;
        c3010LmA.A01 = c2786LiY;
        c3010LmA.A05 = r5;
        c3010LmA.A00 = jA06;
        c3010LmA.A04 = r11;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3010LmA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:101:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:102:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:124:0x044f  */
    /* JADX WARN: Code duplicated, block: B:126:0x050b  */
    /* JADX WARN: Code duplicated, block: B:129:0x056e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0573  */
    /* JADX WARN: Code duplicated, block: B:134:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:143:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:146:0x0604  */
    /* JADX WARN: Code duplicated, block: B:148:0x0663  */
    /* JADX WARN: Code duplicated, block: B:149:0x0668  */
    /* JADX WARN: Code duplicated, block: B:153:0x068c  */
    /* JADX WARN: Code duplicated, block: B:155:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:157:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:160:0x071d  */
    /* JADX WARN: Code duplicated, block: B:168:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:170:0x080c  */
    /* JADX WARN: Code duplicated, block: B:172:0x080f A[DONT_INVERT, PHI: r5
      0x080f: PHI (r5v23 X.2JV) = (r5v19 X.2JV), (r5v28 X.2JV) binds: [B:171:0x080d, B:169:0x07bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:173:0x0811  */
    /* JADX WARN: Code duplicated, block: B:176:0x0863 A[PHI: r5 r12
      0x0863: PHI (r5v22 X.2JV) = (r5v20 X.2JV), (r5v23 X.2JV) binds: [B:181:0x08b5, B:175:0x0815] A[DONT_GENERATE, DONT_INLINE]
      0x0863: PHI (r12v11 X.Lh0) = (r12v9 X.Lh0), (r12v12 X.Lh0) binds: [B:181:0x08b5, B:175:0x0815] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x0867  */
    /* JADX WARN: Code duplicated, block: B:180:0x08b4 A[PHI: r5
      0x08b4: PHI (r5v20 X.2JV) = (r5v19 X.2JV), (r5v23 X.2JV), (r5v23 X.2JV) binds: [B:171:0x080d, B:172:0x080f, B:174:0x0813] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:63:0x0312 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0316 A[DONT_INVERT, PHI: r2
      0x0316: PHI (r2v10 java.lang.String) = (r2v7 java.lang.String), (r2v11 java.lang.String) binds: [B:75:0x0362, B:64:0x0314] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0318  */
    /* JADX WARN: Code duplicated, block: B:74:0x0360  */
    /* JADX WARN: Code duplicated, block: B:77:0x0365 A[PHI: r2
      0x0365: PHI (r2v8 java.lang.String) = 
      (r2v7 java.lang.String)
      (r2v10 java.lang.String)
      (r2v10 java.lang.String)
      (r2v10 java.lang.String)
      (r2v10 java.lang.String)
     binds: [B:75:0x0362, B:65:0x0316, B:67:0x031a, B:68:0x031c, B:70:0x0322] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x0369  */
    /* JADX WARN: Code duplicated, block: B:81:0x036e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0372  */
    /* JADX WARN: Code duplicated, block: B:99:0x0397  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x056e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:155:0x06ad, please report this as an issue */
    public 1Jx render(2Gk r83) throws 0Up {
        int iIntValue;
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        2IP gVc;
        2IP c3274LqQ;
        String str2;
        boolean z;
        MQF mqf;
        Function0 function0;
        MBP mbp;
        Integer num;
        String str3;
        C2787LiZ c2787LiZ;
        String str4;
        String str5;
        C3233Lpl c3233Lpl;
        1Jx c3232Lpk;
        C3009Lm9 c3009Lm9;
        20X r7;
        C3664Lwk c3664Lwk;
        boolean z2;
        Function1 function1;
        String str6;
        2JV r5;
        C2690Lh0 c2690Lh0;
        String str7;
        MCS mcs;
        boolean z3;
        int iIntValue2;
        MQJ mqj;
        C5221Mk0 c5221Mk0;
        String strA01;
        String strA00;
        int iIntValue3;
        String str8;
        csz.A0q(r83, 0);
        Object objA0y = AbstractC1601L6u.A0y(r83, AbstractC4595MVu.A01);
        if (objA0y == null) {
            throw 001.A0P();
        }
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) objA0y;
        r83.A08(14479262);
        try {
            MCS mcs2 = MCS.TEXT_SUCCESS;
            int iA00 = InterfaceC6749NTt.A00(r83, mcs2, interfaceC6749NTt);
            C4847Mce c4847Mce = this.A03;
            Integer num2 = c4847Mce.A08;
            Integer num3 = 0Rv.A0C;
            boolean zA1W = 001.A1W(num2, num3);
            Integer num4 = 0Rv.A0N;
            boolean zA1W2 = 001.A1W(num2, num4);
            Integer num5 = 0Rv.A01;
            boolean zA1W3 = 001.A1W(num2, num5);
            String str9 = c4847Mce.A0D;
            if (str9 != null) {
                Integer numA1Q = Skh.A1Q(str9);
                iIntValue = numA1Q != null ? numA1Q.intValue() : 0;
            } else {
                iIntValue = c4847Mce.A04;
            }
            C4409MOk c4409MOk = c4847Mce.A06;
            String str10 = null;
            if (c4409MOk != null) {
                int i = c4409MOk.A01;
                numValueOf = Integer.valueOf(i);
                if (1 > i || i >= 10000) {
                    numValueOf = null;
                    numValueOf2 = null;
                    str = null;
                } else {
                    int iA01 = 20T.A00((((double) iIntValue) * ((double) (10000 - i))) / ((double) i));
                    if (iA01 < 0) {
                        iA01 = 0;
                    }
                    numValueOf2 = Integer.valueOf(iA01);
                    str = (String) this.A04.A0S.invoke(numValueOf2);
                }
            } else {
                numValueOf = null;
                numValueOf2 = null;
                str = null;
            }
            r83.A09(14479263, 0);
            MQJ mqj2 = this.A04;
            Locale locale = mqj2.A0P;
            SpannableString spannableString = (SpannableString) 2Gp.A00(r83, new fbe(numValueOf2, this, str, iA00, 2), new Object[]{str, numValueOf2, locale, Integer.valueOf(iA00)});
            r83.A07();
            Context context = r83.A0D.A0B;
            DisplayMetrics displayMetricsA0D = 7Bs.A0D(context);
            float f = 18l.A09(context).fontScale;
            r83.A09(14479264, 0);
            NumberFormat numberFormat = (NumberFormat) L7G.A01(r83, this, new Object[]{locale}, 89);
            r83.A07();
            r83.A09(14479265, 0);
            Integer numValueOf3 = Integer.valueOf(iIntValue);
            SpannableString spannableString2 = (SpannableString) 2Gp.A00(r83, new NLH(displayMetricsA0D, this, numberFormat, f, iIntValue, 1), new Object[]{str9, numValueOf3, locale, Float.valueOf(f), Float.valueOf(displayMetricsA0D.density)});
            r83.A07();
            Integer num6 = c4847Mce.A07;
            int iIntValue4 = num6.intValue();
            if (iIntValue4 == 0) {
                gVc = new GVc((1Rt) null, 2HT.A02, this.A01.A01, (Float) null);
            } else if (iIntValue4 == 1) {
                C6002MzC c6002MzC = this.A01;
                String str11 = mqj2.A0B;
                String str12 = mqj2.A0I;
                Function0 function2 = this.A02.A07;
                csz.A0q(str11, 1);
                csz.A0q(str12, 2);
                csz.A0q(function2, 3);
                gVc = new C2868Ljs();
                gVc.A01 = str11;
                gVc.A02 = str12;
                gVc.A03 = function2;
                gVc.A00 = c6002MzC;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (iIntValue4 != 2) {
                    throw 18k.A1A();
                }
                if (zA1W2) {
                    20X r27 = 1Rt.A02;
                    ArrayList arrayListA0z = 001.A0z();
                    String str13 = this.A04.A05;
                    Integer num7 = 0Rv.A1G;
                    MCS mcs3 = MCS.TEXT_SECONDARY;
                    C6002MzC c6002MzC2 = this.A01;
                    arrayListA0z.add(this.A01.E8D(new C5147Mhm(null, 2H1.A0N(r27, 1S9.A07(2QH.A04)), null, mcs3, str13, num7, Integer.MAX_VALUE, true)));
                    C4847Mce c4847Mce2 = this.A03;
                    List<MO6> list = c4847Mce2.A0H;
                    int iA0B = 0;
                    for (MO6 mo6 : list) {
                        String str14 = mo6.A02;
                        String str15 = mo6.A00;
                        boolean zAreEqual = csz.areEqual(mo6.A01, c4847Mce2.A0F);
                        int size = list.size();
                        C1664L9f c1664L9fA03 = C1664L9f.A03(mo6, this, 104);
                        csz.A0q(str14, 0);
                        csz.A0q(str15, 1);
                        C4425MPa c4425MPa = new C4425MPa();
                        c4425MPa.A03 = str14;
                        c4425MPa.A02 = str15;
                        c4425MPa.A05 = zAreEqual;
                        c4425MPa.A01 = iA0B;
                        c4425MPa.A00 = size;
                        c4425MPa.A04 = c1664L9fA03;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C2691Lh1 c2691Lh1 = new C2691Lh1();
                        c2691Lh1.A01 = c4425MPa;
                        c2691Lh1.A00 = c6002MzC2;
                        iA0B = AbstractC1600L6t.A0B(c2691Lh1, arrayListA0z, iA0B + 1);
                    }
                    gVc = new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                } else if (c4409MOk == null) {
                    gVc = new 2IP(1Rt.A02, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                } else {
                    String str16 = c4847Mce.A0E;
                    String str17 = c4409MOk.A03;
                    C6002MzC c6002MzC3 = this.A01;
                    String str18 = c4409MOk.A02;
                    int i2 = c4409MOk.A00;
                    int i3 = zA1W ? 36 : 48;
                    csz.A0q(str17, 1);
                    C4408MOj c4408MOj = new C4408MOj();
                    c4408MOj.A03 = str18;
                    c4408MOj.A02 = str17;
                    c4408MOj.A00 = i2;
                    c4408MOj.A01 = i3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C3233Lpl c3233Lpl2 = new C3233Lpl(c6002MzC3, c4408MOj);
                    if (zA1W || (str8 = c4847Mce.A0C) == null || str8.equals(str18)) {
                        c3233Lpl = null;
                        if (zA1W) {
                            String str19 = mqj2.A0H;
                            boolean z4 = !c4847Mce.A0L;
                            Function1 function3 = this.A02.A0D;
                            20X r4 = 1Rt.A02;
                            MPZ mpzA03 = A03(num5, str19, function3, z4, false);
                            mpzA03.A00 = r4;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c3232Lpk = new C3232Lpk(c6002MzC3, mpzA03);
                        }
                        csz.A0q(str16, 0);
                        c3009Lm9 = new C3009Lm9();
                        c3009Lm9.A03 = str16;
                        c3009Lm9.A04 = str17;
                        c3009Lm9.A01 = c3233Lpl2;
                        c3009Lm9.A00 = c3232Lpk;
                        c3009Lm9.A05 = zA1W;
                        c3009Lm9.A02 = c3233Lpl;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (zA1W) {
                            String str20 = mqj2.A0D;
                            csz.A0q(str20, 0);
                            2QO r12 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0E, c6002MzC3.A01, (4Yd) null, (4Yc) null, str20, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, false, false, false, false, false);
                            20X r32 = 1Rt.A02;
                            8zP r30 = new 8zP(ImageView.ScaleType.CENTER_INSIDE, 1i4.A1o, 1zw.A05, Fv4.A0S(r32, 2J6.A0G()), AbstractC4925Mdv.A00(MCS.ICON_PRIMARY), c6002MzC3.A01, num5);
                            2JS r29 = 2JS.A04;
                            1S9 r40 = Fv5.A0t();
                            ArrayList arrayListA0z2 = 001.A0z();
                            String str21 = c4847Mce.A0A;
                            csz.A0q(str21, 0);
                            UserKey userKeyA01 = UserKey.A01(str21);
                            MigColorScheme migColorScheme = c6002MzC3.A01;
                            FbUserSession fbUserSession = c6002MzC3.A00;
                            2sW r64 = 2sV.A08;
                            2qm r66 = 2qm.A09;
                            arrayListA0z2.add(new 3HB(fbUserSession, (5nA) null, (1Rt) null, (5bq) null, r64, (2sZ) null, r66, r66, 2sY.A05, migColorScheme, userKeyA01, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, 0, false, false, false));
                            str7 = c4847Mce.A0B;
                            if (str7 == null) {
                                str7 = mqj2.A0O;
                            }
                            Integer num8 = 0Rv.A1G;
                            zA1W2 = false;
                            mcs = MCS.TEXT_PRIMARY;
                            arrayListA0z2.add(this.A01.E8D(new C5147Mhm(null, r32, null, mcs, str7, num8, Integer.MAX_VALUE, true)));
                            C4744Maw c4744Maw = MWB.A05;
                            long jA0E = 2J6.A0E();
                            arrayListA0z2.add(c6002MzC3.Dr8(new C5136Mhb(c4744Maw, null, null, 122, jA0E)));
                            2JV r28 = new 2JV(r32, r40, (1S9) null, (1S9) null, (2JS) null, r29, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                            String str22 = c4847Mce.A0G;
                            String str23 = mqj2.A0M;
                            String str24 = mqj2.A0O;
                            if (!c4847Mce.A0L) {
                                z3 = c4847Mce.A0M ? false : true;
                            }
                            MQF mqf2 = this.A02;
                            Function1 function4 = mqf2.A0G;
                            Function0 function5 = mqf2.A00;
                            csz.A0q(str22, 0);
                            csz.A0q(str23, 1);
                            csz.A0q(function4, 4);
                            csz.A0q(function5, 5);
                            csz.A0j(str24);
                            C4440MPp c4440MPp = new C4440MPp();
                            c4440MPp.A03 = str22;
                            c4440MPp.A02 = str23;
                            c4440MPp.A06 = z3;
                            c4440MPp.A00 = 280;
                            c4440MPp.A05 = function4;
                            c4440MPp.A04 = function5;
                            c4440MPp.A01 = str24;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C3234Lpm c3234Lpm = new C3234Lpm(c6002MzC3, c4440MPp);
                            ArrayList arrayListA0w = 18l.A0w(c3009Lm9);
                            if (numValueOf2 != null) {
                                iIntValue2 = numValueOf2.intValue() + c4847Mce.A04;
                            } else {
                                iIntValue2 = 0;
                            }
                            mqj = this.A04;
                            c5221Mk0 = new C5221Mk0(mqj.A0P);
                            1Rt r6 = Fv6.A0R(r32, jA0E);
                            C3010LmA c3010LmAA04 = A04(mcs, mqj.A0A, C5221Mk0.A00(c5221Mk0, this.A03.A04), true);
                            String str25 = mqj.A0G;
                            if (numValueOf != null || (iIntValue3 = numValueOf.intValue()) <= 0 || iIntValue3 >= 10001) {
                                strA01 = mqj.A0N;
                            } else {
                                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(iIntValue3, 2);
                                csz.A0a(bigDecimalValueOf);
                                strA01 = c5221Mk0.A01(bigDecimalValueOf);
                                if (strA01 == null) {
                                    strA01 = mqj.A0N;
                                }
                            }
                            C3010LmA c3010LmAA05 = A04(mcs, str25, strA01, false);
                            String str26 = mqj.A09;
                            if (iIntValue2 > 0) {
                                strA00 = C5221Mk0.A00(c5221Mk0, iIntValue2);
                            } else {
                                strA00 = mqj.A0N;
                                mcs2 = mcs;
                            }
                            C3010LmA c3010LmAA06 = A04(mcs2, str26, strA00, true);
                            L7G l7gA03 = L7G.A03(this, 90);
                            C3011LmB c3011LmB = new C3011LmB();
                            c3011LmB.A00 = c3010LmAA04;
                            c3011LmB.A01 = c3010LmAA05;
                            c3011LmB.A02 = c3010LmAA06;
                            c3011LmB.A05 = l7gA03;
                            c3011LmB.A04 = r29;
                            c3011LmB.A03 = r6;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0w.add(c3011LmB);
                            2IP r2 = new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
                            gVc = new C3008Lm8();
                            gVc.A01 = r12;
                            gVc.A00 = r28;
                            gVc.A03 = c3234Lpm;
                            gVc.A04 = r2;
                            gVc.A02 = r30;
                            gVc.A05 = true;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            zA1W2 = false;
                            r7 = 1Rt.A02;
                            1Rt r13 = Fv4.A0S(r7, 2J6.A0D());
                            c3664Lwk = null;
                            MCS mcs4 = MCS.ICON_PRIMARY;
                            C2786LiY c2786LiY = new C2786LiY();
                            c2786LiY.A00 = 2132542445;
                            c2786LiY.A02 = mcs4;
                            c2786LiY.A01 = r13;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (str9 != null) {
                                z2 = zA1W3 ? false : true;
                            }
                            function1 = mqj2.A0T;
                            String str27 = (String) function1.invoke(numValueOf3);
                            1Rt r42 = 2QL.A0Q(r7, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null);
                            csz.A0q(spannableString2, 0);
                            csz.A0q(str27, 1);
                            2QO r1 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r42, 2Qs.A02, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A06, c6002MzC3.A01, (4Yd) null, (4Yc) null, spannableString2, (CharSequence) null, str27, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, false, false, false, false, false);
                            C2785LiX c2785LiX = new C2785LiX();
                            c2785LiX.A00 = r1;
                            c2785LiX.A01 = c2786LiY;
                            c2785LiX.A02 = z2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (numValueOf != null) {
                                str6 = (String) mqj2.A0U.invoke(Integer.valueOf(numValueOf.intValue()), c4847Mce.A09);
                            } else {
                                str6 = null;
                            }
                            if (!zA1W3 || c4847Mce.A0J) {
                                r5 = null;
                                if (zA1W3) {
                                    c2690Lh0 = null;
                                    if (!zA1W3) {
                                        if (!c4847Mce.A0J) {
                                            int i4 = c4847Mce.A04;
                                            int i5 = c4847Mce.A03;
                                            int i6 = c4847Mce.A02;
                                            int i7 = c4847Mce.A05;
                                            Function1 function6 = this.A02.A0F;
                                            csz.A0q(function6, 5);
                                            c3664Lwk = new C3664Lwk();
                                            c3664Lwk.A03 = i4;
                                            c3664Lwk.A01 = i5;
                                            c3664Lwk.A00 = i6;
                                            c3664Lwk.A02 = i7;
                                            c3664Lwk.A06 = function1;
                                            c3664Lwk.A05 = function6;
                                            c3664Lwk.A07 = true;
                                            c3664Lwk.A04 = r7;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                    }
                                }
                                String str28 = mqj2.A0J;
                                gVc = new C3087LnP();
                                gVc.A02 = c3009Lm9;
                                gVc.A00 = c2785LiX;
                                gVc.A06 = spannableString;
                                gVc.A05 = str6;
                                gVc.A03 = r5;
                                gVc.A01 = c2690Lh0;
                                gVc.A04 = c3664Lwk;
                                gVc.A07 = str28;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                2JS r41 = 2JS.A04;
                                2JR r43 = 2JR.A03;
                                long jA09 = 2J6.A09();
                                1S9 r36 = 1S9.A06(jA09);
                                long jA0E2 = 2J6.A0E();
                                1Rt r35 = Fv8.A0W(r7, jA0E2, jA09);
                                ArrayList arrayListA0z3 = 001.A0z();
                                Iterator it = A05.iterator();
                                while (it.hasNext()) {
                                    int iA03 = 18m.A03(it);
                                    C6002MzC c6002MzC4 = this.A01;
                                    String str29 = (String) AbstractC1601L6u.A10(this.A04.A0R, iA03);
                                    C4847Mce c4847Mce3 = this.A03;
                                    boolean zA1S = ANS.A1S(c4847Mce3.A04, c4847Mce3.A02);
                                    MBP mbp2 = MBP.FILLED;
                                    1Rt r8 = 20Y.A0N(2H1.A09(r7, 2J6.A0A()), Fv5.A0s());
                                    L7X l7xA00 = L7X.A00(this, iA03, 27);
                                    csz.A0q(str29, 0);
                                    C4826McI c4826McI = new C4826McI();
                                    c4826McI.A05 = str29;
                                    c4826McI.A06 = l7xA00;
                                    c4826McI.A07 = zA1S;
                                    c4826McI.A08 = false;
                                    c4826McI.A04 = null;
                                    c4826McI.A03 = null;
                                    c4826McI.A00 = jA0E2;
                                    c4826McI.A02 = mbp2;
                                    c4826McI.A01 = r8;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0z3.add(new C3274LqQ(c6002MzC4, c4826McI, num5));
                                }
                                C6002MzC c6002MzC5 = this.A01;
                                String str30 = this.A04.A06;
                                boolean zA1T = 001.A1T(this.A03.A0D);
                                1Rt r11 = 2H1.A09(2H1.A0E(r7, 2J6.A0B()), 2J6.A0A());
                                MPZ mpzA04 = A03(num3, str30, C1612L7f.A03(this, 33), true, zA1T);
                                mpzA04.A00 = r11;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0z3.add(new C3232Lpk(c6002MzC5, mpzA04));
                                r5 = new 2JV(r35, r36, (1S9) null, (1S9) null, (2JS) null, r41, r43, (5tT) null, (String) null, arrayListA0z3, false);
                            }
                            if (str9 != null || c4847Mce.A0J) {
                                c2690Lh0 = null;
                                if (!zA1W3) {
                                }
                                String str210 = mqj2.A0J;
                                gVc = new C3087LnP();
                                gVc.A02 = c3009Lm9;
                                gVc.A00 = c2785LiX;
                                gVc.A06 = spannableString;
                                gVc.A05 = str6;
                                gVc.A03 = r5;
                                gVc.A01 = c2690Lh0;
                                gVc.A04 = c3664Lwk;
                                gVc.A07 = str210;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                csz.A0p(numberFormat);
                                C6615NOm c6615NOmA04 = C6615NOm.A04(numberFormat, this, 22);
                                C3274LqQ c3274LqQ2 = new C3274LqQ(this.A01, new C4826McI(20Y.A0O(2H1.A09(r7, 2J6.A0C()), Fv6.A0u(2)), MBP.OUTLINED, num4, "", this.A04.A07, L7G.A03(this, 88), 76, false, false), num5);
                                c2690Lh0 = new C2690Lh0();
                                c2690Lh0.A01 = c6615NOmA04;
                                c2690Lh0.A00 = c3274LqQ2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            if (!c4847Mce.A0J) {
                                int i8 = c4847Mce.A04;
                                int i9 = c4847Mce.A03;
                                int i10 = c4847Mce.A02;
                                int i11 = c4847Mce.A05;
                                Function1 function7 = this.A02.A0F;
                                csz.A0q(function7, 5);
                                c3664Lwk = new C3664Lwk();
                                c3664Lwk.A03 = i8;
                                c3664Lwk.A01 = i9;
                                c3664Lwk.A00 = i10;
                                c3664Lwk.A02 = i11;
                                c3664Lwk.A06 = function1;
                                c3664Lwk.A05 = function7;
                                c3664Lwk.A07 = true;
                                c3664Lwk.A04 = r7;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            String str211 = mqj2.A0J;
                            gVc = new C3087LnP();
                            gVc.A02 = c3009Lm9;
                            gVc.A00 = c2785LiX;
                            gVc.A06 = spannableString;
                            gVc.A05 = str6;
                            gVc.A03 = r5;
                            gVc.A01 = c2690Lh0;
                            gVc.A04 = c3664Lwk;
                            gVc.A07 = str211;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    } else {
                        C4408MOj c4408MOj2 = new C4408MOj();
                        c4408MOj2.A03 = str8;
                        c4408MOj2.A02 = "";
                        c4408MOj2.A00 = i2;
                        c4408MOj2.A01 = 24;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3233Lpl = new C3233Lpl(c6002MzC3, c4408MOj2);
                    }
                    c3232Lpk = null;
                    csz.A0q(str16, 0);
                    c3009Lm9 = new C3009Lm9();
                    c3009Lm9.A03 = str16;
                    c3009Lm9.A04 = str17;
                    c3009Lm9.A01 = c3233Lpl2;
                    c3009Lm9.A00 = c3232Lpk;
                    c3009Lm9.A05 = zA1W;
                    c3009Lm9.A02 = c3233Lpl;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (zA1W) {
                        String str212 = mqj2.A0D;
                        csz.A0q(str212, 0);
                        2QO r14 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A0E, c6002MzC3.A01, (4Yd) null, (4Yc) null, str212, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, false, false, false, false, false);
                        20X r33 = 1Rt.A02;
                        8zP r31 = new 8zP(ImageView.ScaleType.CENTER_INSIDE, 1i4.A1o, 1zw.A05, Fv4.A0S(r33, 2J6.A0G()), AbstractC4925Mdv.A00(MCS.ICON_PRIMARY), c6002MzC3.A01, num5);
                        2JS r210 = 2JS.A04;
                        1S9 r44 = Fv5.A0t();
                        ArrayList arrayListA0z4 = 001.A0z();
                        String str213 = c4847Mce.A0A;
                        csz.A0q(str213, 0);
                        UserKey userKeyA02 = UserKey.A01(str213);
                        MigColorScheme migColorScheme2 = c6002MzC3.A01;
                        FbUserSession fbUserSession2 = c6002MzC3.A00;
                        2sW r65 = 2sV.A08;
                        2qm r67 = 2qm.A09;
                        arrayListA0z4.add(new 3HB(fbUserSession2, (5nA) null, (1Rt) null, (5bq) null, r65, (2sZ) null, r67, r67, 2sY.A05, migColorScheme2, userKeyA02, (PicSquare) null, (5WY) null, (Long) null, (String) null, (String) null, (int[]) null, 0, false, false, false));
                        str7 = c4847Mce.A0B;
                        if (str7 == null) {
                            str7 = mqj2.A0O;
                        }
                        Integer num9 = 0Rv.A1G;
                        zA1W2 = false;
                        mcs = MCS.TEXT_PRIMARY;
                        arrayListA0z4.add(this.A01.E8D(new C5147Mhm(null, r33, null, mcs, str7, num9, Integer.MAX_VALUE, true)));
                        C4744Maw c4744Maw2 = MWB.A05;
                        long jA0E3 = 2J6.A0E();
                        arrayListA0z4.add(c6002MzC3.Dr8(new C5136Mhb(c4744Maw2, null, null, 122, jA0E3)));
                        2JV r211 = new 2JV(r33, r44, (1S9) null, (1S9) null, (2JS) null, r210, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                        String str214 = c4847Mce.A0G;
                        String str215 = mqj2.A0M;
                        String str216 = mqj2.A0O;
                        if (!c4847Mce.A0L) {
                            if (c4847Mce.A0M) {
                            }
                        }
                        MQF mqf3 = this.A02;
                        Function1 function8 = mqf3.A0G;
                        Function0 function9 = mqf3.A00;
                        csz.A0q(str214, 0);
                        csz.A0q(str215, 1);
                        csz.A0q(function8, 4);
                        csz.A0q(function9, 5);
                        csz.A0j(str216);
                        C4440MPp c4440MPp2 = new C4440MPp();
                        c4440MPp2.A03 = str214;
                        c4440MPp2.A02 = str215;
                        c4440MPp2.A06 = z3;
                        c4440MPp2.A00 = 280;
                        c4440MPp2.A05 = function8;
                        c4440MPp2.A04 = function9;
                        c4440MPp2.A01 = str216;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C3234Lpm c3234Lpm2 = new C3234Lpm(c6002MzC3, c4440MPp2);
                        ArrayList arrayListA0w2 = 18l.A0w(c3009Lm9);
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue() + c4847Mce.A04;
                        } else {
                            iIntValue2 = 0;
                        }
                        mqj = this.A04;
                        c5221Mk0 = new C5221Mk0(mqj.A0P);
                        1Rt r9 = Fv6.A0R(r33, jA0E3);
                        C3010LmA c3010LmAA07 = A04(mcs, mqj.A0A, C5221Mk0.A00(c5221Mk0, this.A03.A04), true);
                        String str217 = mqj.A0G;
                        if (numValueOf != null) {
                            strA01 = mqj.A0N;
                        } else {
                            strA01 = mqj.A0N;
                        }
                        C3010LmA c3010LmAA08 = A04(mcs, str217, strA01, false);
                        String str218 = mqj.A09;
                        if (iIntValue2 > 0) {
                            strA00 = C5221Mk0.A00(c5221Mk0, iIntValue2);
                        } else {
                            strA00 = mqj.A0N;
                            mcs2 = mcs;
                        }
                        C3010LmA c3010LmAA09 = A04(mcs2, str218, strA00, true);
                        L7G l7gA04 = L7G.A03(this, 90);
                        C3011LmB c3011LmB2 = new C3011LmB();
                        c3011LmB2.A00 = c3010LmAA07;
                        c3011LmB2.A01 = c3010LmAA08;
                        c3011LmB2.A02 = c3010LmAA09;
                        c3011LmB2.A05 = l7gA04;
                        c3011LmB2.A04 = r210;
                        c3011LmB2.A03 = r9;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0w2.add(c3011LmB2);
                        2IP r3 = new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w2, false);
                        gVc = new C3008Lm8();
                        gVc.A01 = r14;
                        gVc.A00 = r211;
                        gVc.A03 = c3234Lpm2;
                        gVc.A04 = r3;
                        gVc.A02 = r31;
                        gVc.A05 = true;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        zA1W2 = false;
                        r7 = 1Rt.A02;
                        1Rt r15 = Fv4.A0S(r7, 2J6.A0D());
                        c3664Lwk = null;
                        MCS mcs5 = MCS.ICON_PRIMARY;
                        C2786LiY c2786LiY2 = new C2786LiY();
                        c2786LiY2.A00 = 2132542445;
                        c2786LiY2.A02 = mcs5;
                        c2786LiY2.A01 = r15;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (str9 != null) {
                            if (zA1W3) {
                            }
                        }
                        function1 = mqj2.A0T;
                        String str219 = (String) function1.invoke(numValueOf3);
                        1Rt r45 = 2QL.A0Q(r7, (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null);
                        csz.A0q(spannableString2, 0);
                        csz.A0q(str219, 1);
                        2QO r10 = new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r45, 2Qs.A02, 2QN.A04, 2QF.A0B, (5Dq) null, 20V.A06, c6002MzC3.A01, (4Yd) null, (4Yc) null, spannableString2, (CharSequence) null, str219, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, false, false, false, false, false);
                        C2785LiX c2785LiX2 = new C2785LiX();
                        c2785LiX2.A00 = r10;
                        c2785LiX2.A01 = c2786LiY2;
                        c2785LiX2.A02 = z2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (numValueOf != null) {
                            str6 = (String) mqj2.A0U.invoke(Integer.valueOf(numValueOf.intValue()), c4847Mce.A09);
                        } else {
                            str6 = null;
                        }
                        if (zA1W3) {
                            r5 = null;
                            if (zA1W3) {
                                if (str9 != null) {
                                }
                            }
                            String str2110 = mqj2.A0J;
                            gVc = new C3087LnP();
                            gVc.A02 = c3009Lm9;
                            gVc.A00 = c2785LiX2;
                            gVc.A06 = spannableString;
                            gVc.A05 = str6;
                            gVc.A03 = r5;
                            gVc.A01 = c2690Lh0;
                            gVc.A04 = c3664Lwk;
                            gVc.A07 = str2110;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            r5 = null;
                            if (zA1W3) {
                                if (str9 != null) {
                                }
                            }
                            String str2111 = mqj2.A0J;
                            gVc = new C3087LnP();
                            gVc.A02 = c3009Lm9;
                            gVc.A00 = c2785LiX2;
                            gVc.A06 = spannableString;
                            gVc.A05 = str6;
                            gVc.A03 = r5;
                            gVc.A01 = c2690Lh0;
                            gVc.A04 = c3664Lwk;
                            gVc.A07 = str2111;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        c2690Lh0 = null;
                        if (!zA1W3) {
                            if (!c4847Mce.A0J) {
                                int i12 = c4847Mce.A04;
                                int i13 = c4847Mce.A03;
                                int i14 = c4847Mce.A02;
                                int i15 = c4847Mce.A05;
                                Function1 function10 = this.A02.A0F;
                                csz.A0q(function10, 5);
                                c3664Lwk = new C3664Lwk();
                                c3664Lwk.A03 = i12;
                                c3664Lwk.A01 = i13;
                                c3664Lwk.A00 = i14;
                                c3664Lwk.A02 = i15;
                                c3664Lwk.A06 = function1;
                                c3664Lwk.A05 = function10;
                                c3664Lwk.A07 = true;
                                c3664Lwk.A04 = r7;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                        String str2112 = mqj2.A0J;
                        gVc = new C3087LnP();
                        gVc.A02 = c3009Lm9;
                        gVc.A00 = c2785LiX2;
                        gVc.A06 = spannableString;
                        gVc.A05 = str6;
                        gVc.A03 = r5;
                        gVc.A01 = c2690Lh0;
                        gVc.A04 = c3664Lwk;
                        gVc.A07 = str2112;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            }
            4z0 r16 = AbstractC4595MVu.A00;
            C6002MzC c6002MzC6 = this.A01;
            02y[] r34 = 02y.A01(r16, c6002MzC6);
            1Rt r17 = this.A00;
            String str31 = zA1W2 ? mqj2.A04 : zA1W ? mqj2.A00 : mqj2.A0F;
            Integer num10 = 0Rv.A00;
            String str32 = mqj2.A01;
            boolean z5 = c4847Mce.A0L;
            20X r18 = 1Rt.A02;
            long jA0C = 2J6.A0C();
            1Rt r19 = Fv4.A0S(r18, jA0C);
            long jA0d = 2J6.A0d(2);
            1Rt r22 = 20Y.A0O(r19, 1S9.A06(jA0d));
            MPZ mpzA05 = A03(num10, str32, new NOL(this, 3, zA1W3, zA1W2), !z5, false);
            mpzA05.A00 = r22;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C3232Lpk c3232Lpk2 = new C3232Lpk(c6002MzC6, mpzA05);
            boolean z6 = !zA1W;
            if (!zA1W3) {
                if (num6 == num3 && !zA1W2) {
                    if (c4847Mce.A0J) {
                        if (zA1W) {
                        }
                        c2787LiZ = null;
                        if (c4847Mce.A0J || zA1W) {
                            str4 = null;
                            if (zA1W) {
                                if (!c4847Mce.A0M) {
                                    str5 = mqj2.A0L;
                                } else if (c4847Mce.A0K) {
                                    str5 = mqj2.A0K;
                                }
                                str10 = str5;
                            }
                            csz.A0q(str31, 0);
                            csz.A0m(r17);
                            C3122Lny c3122Lny = new C3122Lny();
                            c3122Lny.A08 = str31;
                            c3122Lny.A00 = c3232Lpk2;
                            c3122Lny.A01 = gVc;
                            c3122Lny.A02 = c3274LqQ;
                            c3122Lny.A04 = c3274LqQ;
                            c3122Lny.A07 = str4;
                            c3122Lny.A06 = str10;
                            c3122Lny.A03 = c2787LiZ;
                            c3122Lny.A09 = z6;
                            c3122Lny.A05 = r17;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return Fv3.A0Y(c3122Lny, (02y[]) null, r34);
                        }
                        str4 = mqj2.A03;
                        if (!zA1W2 || c4847Mce.A0I || str9 == null || str9.length() == 0) {
                            if (!c4847Mce.A0M) {
                                str5 = mqj2.A0L;
                            } else if (c4847Mce.A0K) {
                                str5 = mqj2.A0K;
                            }
                            str10 = str5;
                        } else {
                            str10 = (String) AbstractC1601L6u.A10(mqj2.A0Q, c4847Mce.A02);
                        }
                        csz.A0q(str31, 0);
                        csz.A0m(r17);
                        C3122Lny c3122Lny2 = new C3122Lny();
                        c3122Lny2.A08 = str31;
                        c3122Lny2.A00 = c3232Lpk2;
                        c3122Lny2.A01 = gVc;
                        c3122Lny2.A02 = c3274LqQ;
                        c3122Lny2.A04 = c3274LqQ;
                        c3122Lny2.A07 = str4;
                        c3122Lny2.A06 = str10;
                        c3122Lny2.A03 = c2787LiZ;
                        c3122Lny2.A09 = z6;
                        c3122Lny2.A05 = r17;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return Fv3.A0Y(c3122Lny2, (02y[]) null, r34);
                    }
                    if (!zA1W) {
                        str2 = mqj2.A0C;
                    }
                    if (z5 && c4409MOk != null && (zA1W || c4847Mce.A0I)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    mqf = this.A02;
                    if (zA1W) {
                        function0 = mqf.A09;
                    } else {
                        function0 = mqf.A08;
                    }
                    mbp = null;
                    num = null;
                    str3 = null;
                    c3274LqQ = new C3274LqQ(c6002MzC6, new C4826McI(AbstractC1602L6v.A0c(2H1.A09(r18, jA0C), jA0d), null, null, str2, null, function0, 240, z, z5), num10);
                    str2 = mqj2.A08;
                    if (z5) {
                        z = false;
                    } else {
                        z = false;
                    }
                    mqf = this.A02;
                    if (zA1W) {
                        function0 = mqf.A09;
                    } else {
                        function0 = mqf.A08;
                    }
                    mbp = null;
                    num = null;
                    str3 = null;
                    c3274LqQ = new C3274LqQ(c6002MzC6, new C4826McI(AbstractC1602L6v.A0c(2H1.A09(r18, jA0C), jA0d), null, null, str2, null, function0, 240, z, z5), num10);
                }
                c3274LqQ = null;
                c2787LiZ = null;
                if (c4847Mce.A0J) {
                    str4 = null;
                    if (zA1W) {
                        if (zA1W2) {
                        }
                    }
                    csz.A0q(str31, 0);
                    csz.A0m(r17);
                    C3122Lny c3122Lny3 = new C3122Lny();
                    c3122Lny3.A08 = str31;
                    c3122Lny3.A00 = c3232Lpk2;
                    c3122Lny3.A01 = gVc;
                    c3122Lny3.A02 = c3274LqQ;
                    c3122Lny3.A04 = c3274LqQ;
                    c3122Lny3.A07 = str4;
                    c3122Lny3.A06 = str10;
                    c3122Lny3.A03 = c2787LiZ;
                    c3122Lny3.A09 = z6;
                    c3122Lny3.A05 = r17;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return Fv3.A0Y(c3122Lny3, (02y[]) null, r34);
                }
                str4 = null;
                if (zA1W) {
                    if (zA1W2) {
                    }
                }
                csz.A0q(str31, 0);
                csz.A0m(r17);
                C3122Lny c3122Lny4 = new C3122Lny();
                c3122Lny4.A08 = str31;
                c3122Lny4.A00 = c3232Lpk2;
                c3122Lny4.A01 = gVc;
                c3122Lny4.A02 = c3274LqQ;
                c3122Lny4.A04 = c3274LqQ;
                c3122Lny4.A07 = str4;
                c3122Lny4.A06 = str10;
                c3122Lny4.A03 = c2787LiZ;
                c3122Lny4.A09 = z6;
                c3122Lny4.A05 = r17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3122Lny4, (02y[]) null, r34);
                if (!c4847Mce.A0M) {
                    if (c4847Mce.A0K) {
                        str5 = mqj2.A0K;
                    }
                    csz.A0q(str31, 0);
                    csz.A0m(r17);
                    C3122Lny c3122Lny5 = new C3122Lny();
                    c3122Lny5.A08 = str31;
                    c3122Lny5.A00 = c3232Lpk2;
                    c3122Lny5.A01 = gVc;
                    c3122Lny5.A02 = c3274LqQ;
                    c3122Lny5.A04 = c3274LqQ;
                    c3122Lny5.A07 = str4;
                    c3122Lny5.A06 = str10;
                    c3122Lny5.A03 = c2787LiZ;
                    c3122Lny5.A09 = z6;
                    c3122Lny5.A05 = r17;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return Fv3.A0Y(c3122Lny5, (02y[]) null, r34);
                }
                str5 = mqj2.A0L;
                str10 = str5;
                csz.A0q(str31, 0);
                csz.A0m(r17);
                C3122Lny c3122Lny6 = new C3122Lny();
                c3122Lny6.A08 = str31;
                c3122Lny6.A00 = c3232Lpk2;
                c3122Lny6.A01 = gVc;
                c3122Lny6.A02 = c3274LqQ;
                c3122Lny6.A04 = c3274LqQ;
                c3122Lny6.A07 = str4;
                c3122Lny6.A06 = str10;
                c3122Lny6.A03 = c2787LiZ;
                c3122Lny6.A09 = z6;
                c3122Lny6.A05 = r17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3122Lny6, (02y[]) null, r34);
            }
            2JR r38 = 2JR.A03;
            1Rt r37 = 2H1.A09(r18, jA0C);
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(c6002MzC6.E8D(new C5147Mhm(null, r18, 2Qs.A02, MCS.TEXT_DISABLED, mqj2.A0E, num3, Integer.MAX_VALUE, false)));
            mbp = null;
            num = null;
            str3 = null;
            c3274LqQ = new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r38, (5tT) null, (String) null, arrayListA0z5, false);
            if (zA1W3) {
                int i16 = c4847Mce.A00;
                int i17 = 3 - i16;
                if (i16 < 0) {
                    i16 = 0;
                }
                long jA01 = HqB.A01(i16);
                c2787LiZ = new C2787LiZ();
                c2787LiZ.A00 = i17;
                c2787LiZ.A01 = 3;
                c2787LiZ.A02 = jA01;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C3274LqQ c3274LqQ3 = z5 ? null : new C3274LqQ(c6002MzC6, new C4826McI(AbstractC1602L6v.A0c(2H1.A09(r18, jA0C), jA0d), mbp, num, mqj2.A02, str3, this.A02.A04, 252, false, false), num5);
                if (c4847Mce.A0J) {
                    str4 = null;
                    if (zA1W) {
                        if (zA1W2) {
                        }
                    }
                    csz.A0q(str31, 0);
                    csz.A0m(r17);
                    C3122Lny c3122Lny7 = new C3122Lny();
                    c3122Lny7.A08 = str31;
                    c3122Lny7.A00 = c3232Lpk2;
                    c3122Lny7.A01 = gVc;
                    c3122Lny7.A02 = c3274LqQ;
                    c3122Lny7.A04 = c3274LqQ3;
                    c3122Lny7.A07 = str4;
                    c3122Lny7.A06 = str10;
                    c3122Lny7.A03 = c2787LiZ;
                    c3122Lny7.A09 = z6;
                    c3122Lny7.A05 = r17;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return Fv3.A0Y(c3122Lny7, (02y[]) null, r34);
                }
                str4 = null;
                if (zA1W) {
                    if (zA1W2) {
                    }
                }
                csz.A0q(str31, 0);
                csz.A0m(r17);
                C3122Lny c3122Lny8 = new C3122Lny();
                c3122Lny8.A08 = str31;
                c3122Lny8.A00 = c3232Lpk2;
                c3122Lny8.A01 = gVc;
                c3122Lny8.A02 = c3274LqQ;
                c3122Lny8.A04 = c3274LqQ3;
                c3122Lny8.A07 = str4;
                c3122Lny8.A06 = str10;
                c3122Lny8.A03 = c2787LiZ;
                c3122Lny8.A09 = z6;
                c3122Lny8.A05 = r17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3122Lny8, (02y[]) null, r34);
                if (!c4847Mce.A0M) {
                    if (c4847Mce.A0K) {
                        str5 = mqj2.A0K;
                    }
                    csz.A0q(str31, 0);
                    csz.A0m(r17);
                    C3122Lny c3122Lny9 = new C3122Lny();
                    c3122Lny9.A08 = str31;
                    c3122Lny9.A00 = c3232Lpk2;
                    c3122Lny9.A01 = gVc;
                    c3122Lny9.A02 = c3274LqQ;
                    c3122Lny9.A04 = c3274LqQ3;
                    c3122Lny9.A07 = str4;
                    c3122Lny9.A06 = str10;
                    c3122Lny9.A03 = c2787LiZ;
                    c3122Lny9.A09 = z6;
                    c3122Lny9.A05 = r17;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return Fv3.A0Y(c3122Lny9, (02y[]) null, r34);
                }
                str5 = mqj2.A0L;
                str10 = str5;
                csz.A0q(str31, 0);
                csz.A0m(r17);
                C3122Lny c3122Lny10 = new C3122Lny();
                c3122Lny10.A08 = str31;
                c3122Lny10.A00 = c3232Lpk2;
                c3122Lny10.A01 = gVc;
                c3122Lny10.A02 = c3274LqQ;
                c3122Lny10.A04 = c3274LqQ3;
                c3122Lny10.A07 = str4;
                c3122Lny10.A06 = str10;
                c3122Lny10.A03 = c2787LiZ;
                c3122Lny10.A09 = z6;
                c3122Lny10.A05 = r17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3122Lny10, (02y[]) null, r34);
            }
            c2787LiZ = null;
            if (c4847Mce.A0J) {
                str4 = null;
                if (zA1W) {
                    if (zA1W2) {
                    }
                }
                csz.A0q(str31, 0);
                csz.A0m(r17);
                C3122Lny c3122Lny11 = new C3122Lny();
                c3122Lny11.A08 = str31;
                c3122Lny11.A00 = c3232Lpk2;
                c3122Lny11.A01 = gVc;
                c3122Lny11.A02 = c3274LqQ;
                c3122Lny11.A04 = c3274LqQ3;
                c3122Lny11.A07 = str4;
                c3122Lny11.A06 = str10;
                c3122Lny11.A03 = c2787LiZ;
                c3122Lny11.A09 = z6;
                c3122Lny11.A05 = r17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3122Lny11, (02y[]) null, r34);
            }
            str4 = null;
            if (zA1W) {
                if (zA1W2) {
                }
            }
            csz.A0q(str31, 0);
            csz.A0m(r17);
            C3122Lny c3122Lny12 = new C3122Lny();
            c3122Lny12.A08 = str31;
            c3122Lny12.A00 = c3232Lpk2;
            c3122Lny12.A01 = gVc;
            c3122Lny12.A02 = c3274LqQ;
            c3122Lny12.A04 = c3274LqQ3;
            c3122Lny12.A07 = str4;
            c3122Lny12.A06 = str10;
            c3122Lny12.A03 = c2787LiZ;
            c3122Lny12.A09 = z6;
            c3122Lny12.A05 = r17;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return Fv3.A0Y(c3122Lny12, (02y[]) null, r34);
            if (!c4847Mce.A0M) {
                if (c4847Mce.A0K) {
                    str5 = mqj2.A0K;
                }
                csz.A0q(str31, 0);
                csz.A0m(r17);
                C3122Lny c3122Lny13 = new C3122Lny();
                c3122Lny13.A08 = str31;
                c3122Lny13.A00 = c3232Lpk2;
                c3122Lny13.A01 = gVc;
                c3122Lny13.A02 = c3274LqQ;
                c3122Lny13.A04 = c3274LqQ3;
                c3122Lny13.A07 = str4;
                c3122Lny13.A06 = str10;
                c3122Lny13.A03 = c2787LiZ;
                c3122Lny13.A09 = z6;
                c3122Lny13.A05 = r17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return Fv3.A0Y(c3122Lny13, (02y[]) null, r34);
            }
            str5 = mqj2.A0L;
            str10 = str5;
            csz.A0q(str31, 0);
            csz.A0m(r17);
            C3122Lny c3122Lny14 = new C3122Lny();
            c3122Lny14.A08 = str31;
            c3122Lny14.A00 = c3232Lpk2;
            c3122Lny14.A01 = gVc;
            c3122Lny14.A02 = c3274LqQ;
            c3122Lny14.A04 = c3274LqQ3;
            c3122Lny14.A07 = str4;
            c3122Lny14.A06 = str10;
            c3122Lny14.A03 = c2787LiZ;
            c3122Lny14.A09 = z6;
            c3122Lny14.A05 = r17;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return Fv3.A0Y(c3122Lny14, (02y[]) null, r34);
        } catch (Throwable th) {
            r83.A07();
            throw th;
        }
    }
}
