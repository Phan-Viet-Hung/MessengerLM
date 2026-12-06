package X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LsJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3391LsJ extends 1NX {
    public static final long A08;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final long A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public static final long A0I;
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public N6I A02;
    public java.util.Map A03;
    public C5309Mm7 A04;
    public boolean A05;
    public static final long A07 = 2J6.A0A();
    public static final long A06 = 2J6.A0H();
    public static final long A09 = 2J6.A0d(3);

    static {
        long jA0E = 2J6.A0E();
        A0D = jA0E;
        A0C = 2J6.A0d(1);
        A08 = 2J6.A0d(170);
        A0B = 2J6.A0d(28);
        A0A = 2J6.A07();
        long jA09 = 2J6.A09();
        A0E = jA09;
        A0G = jA0E;
        A0F = jA09;
        A0H = jA09;
        A0I = 2J6.A06();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x018e  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0205  */
    /* JADX WARN: Code duplicated, block: B:93:0x0211  */
    public 1Jx render(2Gk r83) {
        boolean z;
        String string;
        int iIntValue;
        StringBuilder sbA0u;
        String str;
        int iIntValue2;
        7HS r8;
        Fqo fqoA04;
        GZk gZkA01;
        Gad gad;
        Fqo fqoA05;
        String str2;
        String str3;
        String str4;
        String str5;
        csz.A0q(r83, 0);
        r83.A09(-80805986, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(120);
            Object[] objArr = 1OA.A00;
            2Vu r26 = Fv5.A0I(r83, c6564NMmA05, objArr);
            r83.A09(-80805985, 0);
            2Vu r3 = C6564NMm.A02(r83, objArr, 119);
            N6I n6i = this.A02;
            boolean z2 = n6i.A0B;
            C5309Mm7 c5309Mm7 = this.A04;
            String strA00 = C5309Mm7.A00(InterfaceC7020Nbp.class, c5309Mm7);
            java.util.Map map = c5309Mm7.A00;
            Iterator itA17 = 001.A17(map);
            while (itA17.hasNext() && !Fv9.A1X(InterfaceC7020Nbp.class, itA17)) {
            }
            Iterator itA01 = C5309Mm7.A01(InterfaceC7021Nbq.class, strA00, map, c5309Mm7);
            while (itA01.hasNext() && !Fv9.A1X(InterfaceC7021Nbq.class, itA01)) {
            }
            r83.A09(-80805984, 0);
            2Vu r14 = C6564NMm.A03(r83, objArr, 121);
            r83.A09(-80805983, 0);
            2Vw.A00(r83, new C6571NMt(r14, this, 143), new Object[]{n6i.A00});
            r83.A07();
            r83.A09(-80805982, 0);
            2Vu r13 = C6564NMm.A03(r83, objArr, 122);
            r83.A09(-80805981, 0);
            C4434MPj c4434MPj = n6i.A01;
            2Vw.A00(r83, new C6571NMt(r13, this, 144), new Object[]{c4434MPj});
            r83.A07();
            r83.A09(-80805980, 0);
            2Vu r12 = C6564NMm.A03(r83, objArr, 117);
            r83.A09(-80805979, 0);
            String str6 = n6i.A08;
            String str7 = n6i.A06;
            2Vw.A00(r83, new C1643L8k(r12, this, z2), new Object[]{str6, c4434MPj, str7});
            r83.A07();
            if (!z2) {
                Iterator itA02 = C5309Mm7.A01(InterfaceC7018Nbn.class, strA00, map, c5309Mm7);
                while (true) {
                    if (itA02.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA02);
                        5wd r9 = Fv3.A15(entryA1A);
                        Object value = entryA1A.getValue();
                        if (Fv4.A1b(InterfaceC7018Nbn.class, r9)) {
                            if (!(value instanceof InterfaceC7018Nbn)) {
                                value = null;
                            }
                            6wr r4 = (InterfaceC7018Nbn) value;
                            if (r4 != null) {
                                z = 6wr.A00(r4, n6i.A05) != null;
                            }
                        }
                    }
                }
            }
            r83.A09(-80805978, 0);
            2Vu r65 = C6564NMm.A03(r83, objArr, 118);
            NMT nmt = new NMT(r26, r3, r65, this, z2);
            C6568NMq c6568NMqA01 = C6568NMq.A01(r3, r26, 18);
            Context context = r83.A0D.A0B;
            csz.A0q(context, 0);
            N6I n6i2 = this.A02;
            if (n6i2.A0B) {
                string = context.getString(2132029789);
            } else {
                Iterator itA03 = C5309Mm7.A02(InterfaceC7017Nbm.class, strA00, this.A04);
                do {
                    string = null;
                    if (!itA03.hasNext()) {
                        break;
                    }
                } while (!Fv9.A1X(InterfaceC7017Nbm.class, itA03));
                ArrayList arrayListA0z = 001.A0z();
                Integer num = n6i2.A03;
                if (num != null && (iIntValue2 = num.intValue()) > 0) {
                    String strA0i = 4HX.A0i(context.getResources(), iIntValue2, 2131886337);
                    csz.A0a(strA0i);
                    arrayListA0z.add(strA0i);
                }
                Integer num2 = n6i2.A02;
                if (num2 != null && (iIntValue = num2.intValue()) > 0) {
                    double d = iIntValue;
                    if (d < 1000.0d) {
                        sbA0u = AbstractC1601L6u.A13(iIntValue);
                        str = "B";
                    } else {
                        double d2 = d / 1000.0d;
                        if (d2 < 1000.0d) {
                            sbA0u = AbstractC1601L6u.A13((int) d2);
                            str = "KB";
                        } else {
                            double d3 = d2 / 1000.0d;
                            Locale locale = Locale.US;
                            if (d3 < 1000.0d) {
                                sbA0u = 001.A0u(String.format(locale, "%.1f", Dhh.A1b(Double.valueOf(d3), 1)));
                                str = "MB";
                            } else {
                                sbA0u = 001.A0u(String.format(locale, "%.1f", Dhh.A1b(Double.valueOf(d3 / 1000.0d), 1)));
                                str = "GB";
                            }
                        }
                    }
                    arrayListA0z.add(001.A0j(str, sbA0u));
                }
                String str8 = n6i2.A04;
                if (str8 != null && !QJX.A19(str8)) {
                    Locale locale2 = Locale.US;
                    csz.A0b(locale2);
                    arrayListA0z.add(str8.toUpperCase(locale2));
                }
                String strA01 = 39B.A01(" · ", arrayListA0z);
                if (strA01.length() != 0) {
                    string = strA01;
                }
            }
            String strA0x = Fv3.A0x(r13);
            if (strA0x == null) {
                strA0x = Fv3.A0x(r12);
            }
            float fA00 = Fv3.A00(r83, A0D);
            float fA01 = Fv3.A00(r83, AbstractC5346Mmq.A08(r83, MGW.A0q));
            int iA06 = AbstractC5346Mmq.A06(r83, MGY.A1P, null);
            GradientDrawable gradientDrawableA08 = Fv4.A08(0);
            gradientDrawableA08.setColor(iA06);
            gradientDrawableA08.setCornerRadius(fA00);
            long jA08 = AbstractC5346Mmq.A08(r83, MGW.A0p);
            long jA09 = AbstractC5346Mmq.A08(r83, MGW.A0o);
            String str9 = n6i.A04;
            if (str9 != null) {
                Locale locale3 = Locale.US;
                csz.A0b(locale3);
                String lowerCase = str9.toLowerCase(locale3);
                switch (lowerCase.hashCode()) {
                    case 98822:
                        str2 = "csv";
                        if (lowerCase.equals(str2)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1F;
                        }
                        break;
                    case 99640:
                        str3 = "doc";
                        if (lowerCase.equals(str3)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1G;
                        }
                        break;
                    case 109883:
                        str4 = "odp";
                        if (!lowerCase.equals(str4)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1D;
                        }
                        break;
                    case 109886:
                        str5 = "ods";
                        if (!lowerCase.equals(str5)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1E;
                        }
                        break;
                    case 109887:
                        str2 = "odt";
                        if (lowerCase.equals(str2)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1F;
                        }
                        break;
                    case 110834:
                        if (!lowerCase.equals("pdf")) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1C;
                        }
                        break;
                    case 111220:
                        str4 = "ppt";
                        if (!lowerCase.equals(str4)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1D;
                        }
                        break;
                    case 113252:
                        str2 = "rtf";
                        if (lowerCase.equals(str2)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1F;
                        }
                        break;
                    case 115312:
                        str2 = "txt";
                        if (lowerCase.equals(str2)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1F;
                        }
                        break;
                    case 118783:
                        str5 = "xls";
                        if (!lowerCase.equals(str5)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1E;
                        }
                        break;
                    case 3088960:
                        str3 = "docx";
                        if (lowerCase.equals(str3)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1G;
                        }
                        break;
                    case 3447940:
                        str4 = "pptx";
                        if (!lowerCase.equals(str4)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1D;
                        }
                        break;
                    case 3682393:
                        str5 = "xlsx";
                        if (!lowerCase.equals(str5)) {
                            r8 = 7HS.A1B;
                        } else {
                            r8 = 7HS.A1E;
                        }
                        break;
                    default:
                        r8 = 7HS.A1B;
                        break;
                }
            } else {
                r8 = 7HS.A1B;
            }
            String strA0x2 = Fv3.A0x(r14);
            if (strA0x2 != null) {
                fqoA04 = 8f3.A04(strA0x2, this.A03);
            } else {
                String str10 = n6i.A07;
                fqoA04 = (str10 == null || str10.length() <= 0) ? null : 8f3.A04(str10, this.A03);
            }
            r83.A09(-80805977, 0);
            String str11 = n6i.A0A;
            Drawable drawableA06 = Fv6.A06(r83, new C1643L8k(18, r8, this, r83, z2), new Object[]{r8, str11, str9, Boolean.valueOf(z2)});
            20X r6 = 1Rt.A02;
            1Rt r64 = Fv6.A0X(r6, this.A05 ? A0G : A0E);
            2JS r69 = 2JS.A04;
            2JR r70 = 2JR.A08;
            ArrayList arrayListA0z2 = 001.A0z();
            if (!z2 || fqoA04 == null) {
                1Rt r1 = 2H1.A0E(r6, jA08);
                gZkA01 = drawableA06 != null ? 2ZU.A01(drawableA06, 2H1.A09(r1, jA09)) : new C3288Lqe(2H1.A09(r1, jA09), r8, null);
            } else {
                gZkA01 = new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A00(Fv3.A00(r83, A0A)), fqoA04, (1Jx) null, Fv4.A0S(r6, A0B), MC9.PHOTO, (CharSequence) null, (Object) null, "GenAiSpaceCardIcon", (Function1) null, 0, true, false, false, false, false);
            }
            1Rt r72 = Fv6.A0L(2QL.A0Q(r6, (1S9) null, AbstractC1604L6x.A0a(gZkA01, arrayListA0z2), (Float) null, (Float) null), A0H);
            ArrayList arrayListA0z3 = 001.A0z();
            MGV mgv = MGV.A0V;
            MGY mgy = MGY.A2d;
            1QN r32 = 1QN.A07;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            1RT r34 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z3.add(new C3489Ltt(truncateAt, null, null, r32, null, r34, mgy, mgv, gqK, str11, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            if (string != null) {
                arrayListA0z3.add(new C3489Ltt(truncateAt, null, ANS.A0P(r6, A0I), r32, null, r34, MGY.A2p, MGV.A0U, gqK, string, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            }
            arrayListA0z2.add(new 2IP(r72, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            if (r26.getValue() != null || (!z && !4HX.A1X(r65))) {
                Number number = (Number) r26.getValue();
                if (number == null) {
                    gad = new Gad(Fv4.A0S(r6, A07), 7HS.A17, (Integer) null, AbstractC5346Mmq.A0N(r83, mgy, null), 2ZT.A0I(r83, 2132029343), C6612NOj.A03(nmt, 117), 12, 0, true);
                } else {
                    long j = A07;
                    1Rt r29 = Fv4.A0S(r6, j);
                    2JR r35 = 2JR.A03;
                    ArrayList arrayListA0z4 = 001.A0z();
                    AbstractC1604L6x.A0u(Fv4.A0S(2QL.A06(r6), j), arrayListA0z4, new NN7(AbstractC5346Mmq.A06(r83, MGY.A2j, null), AbstractC5346Mmq.A06(r83, MGY.A2U, null), Fv3.A00(r83, A09), number.floatValue()));
                    arrayListA0z4.add(new Gad(Fv4.A0S(r6, A06), 7HS.A16, (Integer) null, AbstractC5346Mmq.A0N(r83, mgy, null), 2ZT.A0I(r83, 2132029342), C6612NOj.A03(c6568NMqA01, 118), 12, 0, true));
                    gad = new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, r69, r35, (5tT) null, (String) null, arrayListA0z4, false);
                }
                arrayListA0z2.add(gad);
            }
            2JV r5 = new 2JV(r64, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r69, r70, (5tT) null, (String) null, arrayListA0z2, false);
            1Rt r19 = C6605NOc.A00(20Y.A0b(Fv7.A0Z(20Y.A02(gradientDrawableA08, this.A00.A00(Fv6.A0W(r6, A0F))), str11), z2 ? false : true), nmt, this, r26, 16);
            ArrayList arrayListA0z5 = 001.A0z();
            if (strA0x == null) {
                if (str7 != null && str7.length() > 0) {
                    fqoA05 = 8f3.A04(str7, this.A03);
                }
                arrayListA0z5.add(r5);
                return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
            }
            fqoA05 = 8f3.A04(strA0x, this.A03);
            long j2 = A0C;
            1Rt r7 = 2H1.A0r(r6, 1S9.A06(j2), 1S9.A06(j2), 1S9.A06(j2));
            int iA07 = AbstractC5346Mmq.A06(r83, MGY.A1Q, null);
            float fA02 = Fv3.A00(r83, j2);
            LA3 la3 = new LA3();
            la3.A01 = fA01;
            la3.A00 = fA02;
            Paint paintA0F = AbstractC1600L6t.A0F(1);
            AbstractC1600L6t.A1J(paintA0F);
            paintA0F.setColor(iA07);
            paintA0F.setStrokeWidth(fA02);
            la3.A02 = paintA0F;
            la3.A03 = AbstractC1600L6t.A0G();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            1Rt r10 = 20Y.A03(la3, r7);
            ArrayList arrayListA0z6 = 001.A0z();
            arrayListA0z6.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A01(fA01, fA01, 0.0f, 0.0f), fqoA05, (1Jx) null, 2H1.A09(r6, A08), MC9.PHOTO, (CharSequence) null, (Object) null, "GenAiFileCardPreview", (Function1) null, 0, true, false, true, false, false));
            arrayListA0z5.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            arrayListA0z5.add(r5);
            return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
        } catch (Throwable th) {
            r83.A07();
            throw th;
        }
    }
}
