package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.AuthorizationStrategy;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: X.Llm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2986Llm extends 1NX {
    public emx A00;
    public CardDetails A01;
    public Boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:104:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:117:0x024d  */
    /* JADX WARN: Code duplicated, block: B:120:0x02af  */
    /* JADX WARN: Code duplicated, block: B:123:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:132:0x0341 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0343  */
    /* JADX WARN: Code duplicated, block: B:135:0x035c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0391  */
    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    /* JADX WARN: Code duplicated, block: B:141:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:142:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0137 A[PHI: r15
      0x0137: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String), (r15v4 java.lang.String) binds: [B:73:0x0134, B:58:0x00e9, B:60:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x0113, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [X.NTb] */
    /* JADX WARN: Type inference failed for: r1v26 */
    public 1Jx render(2Gk r57) throws 0Up {
        boolean z;
        boolean z2;
        String strA0J;
        String strA0J2;
        String str;
        String strA0I;
        String strA12;
        String strA0I2;
        String str2;
        boolean z3;
        long jA07;
        int iA02;
        1PS r10;
        8f0 r0;
        20X r13;
        ArrayList arrayListA0w;
        boolean z4;
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        emx emxVar;
        C4850Mch c4850Mch;
        1js r1;
        long jA03;
        Context context;
        MEL mel;
        int iA00;
        long jA0b;
        ArrayList arrayList;
        EnumC4215MGl enumC4215MGlA00;
        int iOrdinal;
        int i;
        csz.A0q(r57, 0);
        CardDetails cardDetails = this.A01;
        WsZ wsZA01 = emu.A01(cardDetails);
        Integer num = cardDetails.A07;
        Integer num2 = cardDetails.A08;
        boolean zA00 = MQY.A00(num, num2);
        boolean zA1V = 18m.A1V(cardDetails.A04, false);
        boolean zEquals = "TOKENIZED".equals(cardDetails.A0D);
        String strA0I3 = 2ZT.A0I(r57, 2132017771);
        ImmutableList immutableList = cardDetails.A01;
        if (immutableList != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
            Iterator it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if ("TOKENIZE".equals(((AuthorizationStrategy) it.next()).A01)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!this.A03) {
            z2 = z;
        }
        if (!zEquals || (strA0J = cardDetails.A0H) == null) {
            strA0J = wsZA01.humanReadableName;
        }
        csz.A0q(strA0J, 0);
        if (strA0J.length() > 20) {
            strA0J = 0SF.A0b(QJX.A0Z(2aC.A07(strA0J, 20)).toString(), "…");
        }
        String str3 = cardDetails.A0B;
        if (str3 == null && (str3 = cardDetails.A0L) == null) {
            str3 = "••••";
        }
        boolean z5 = this.A05;
        if (z5) {
            strA0J2 = null;
            strA0J = 2ZT.A0J(r57, Fv5.A0y(r57, strA0J, str3, 2132017463), 2132017761);
        } else {
            strA0J2 = 2ZT.A0J(r57, str3, 2132017466);
        }
        String str4 = cardDetails.A0E;
        if (str4 != null && str4.length() != 0 && 7Uc.A00(this.A00.A0F, eGv.A01, true)) {
            strA0J = 002.A0J(strA0J, ", ", 001.A0u(str4));
        }
        if (!zEquals) {
            if (num == null || num2 == null) {
                strA0I3 = null;
            } else if (!zA1V || z2) {
                if (18m.A1V(this.A02, true)) {
                    i = 2132017468;
                    if (!zA00) {
                        i = 2132017332;
                    }
                } else {
                    i = 2132017465;
                    if (!zA00) {
                        i = 2132017464;
                    }
                }
                strA0I3 = Fv5.A0y(r57, Xed.A03(num), Xed.A04(num2), i);
            } else {
                strA0I3 = 2ZT.A0I(r57, 2132017732);
            }
        }
        Address address = cardDetails.A00;
        try {
            if (address == null || (str = address.A05) == null || str.length() <= 0) {
                str = null;
                strA0I = null;
                if (address == null) {
                    strA12 = null;
                }
                strA0I2 = 2ZT.A0I(r57, 2132017526);
                str2 = cardDetails.A0G;
                if (str2 != null) {
                    z3 = str2.length() == 0;
                }
                boolean z6 = !z3;
                jA07 = 2J6.A07();
                float fA00 = Fv3.A00(r57, jA07);
                r57.A09(989008394, 0);
                iA02 = wsZA01.A02();
                2Qp r9 = (2Qp) 2Gp.A00(r57, new C6552NMa(wsZA01, fA00, 1), new Object[]{Integer.valueOf(iA02)});
                r57.A07();
                r57.A09(989008395, 0);
                Boolean boolValueOf = Boolean.valueOf(zEquals);
                Boolean boolValueOf2 = Boolean.valueOf(z6);
                String str5 = cardDetails.A0J;
                2Vw.A00(r57, new C6523NKx(this, 0, zEquals, z6), new Object[]{boolValueOf, boolValueOf2, str5});
                r57.A07();
                r57.A09(989008396, 0);
                String str6 = cardDetails.A0C;
                L8A l8a = (L8A) 2Gp.A00(r57, C6557NMf.A02(this, 47), new Object[]{str5, str6});
                r57.A07();
                if (z5 && (enumC4215MGlA00 = EnumC4215MGl.A00(str6)) != null) {
                    iOrdinal = enumC4215MGlA00.ordinal();
                    if (iOrdinal != 1) {
                        iA02 = 2132479398;
                    } else {
                        if (iOrdinal == 0) {
                            throw 18k.A1A();
                        }
                        iA02 = 2132479399;
                    }
                }
                if (str2 != null || str2.length() == 0) {
                    emx emxVar2 = this.A00;
                    r10 = r57.A0D;
                    r0 = C5329MmZ.A04(emxVar2, r10, strA0I2, null, null, iA02, 2J6.A0B(), 2J6.A0d(27));
                } else {
                    try {
                        r10 = r57.A0D;
                        8f2 r2 = 8f0.A05(r10);
                        r2.A24(Uri.parse(str2));
                        r2.A28(CallerContext.A0A("PaymentInfoComponent"));
                        r2.A26(r9);
                        r2.A25((InterfaceC6733NTb) (zEquals ? l8a : 0));
                        r2.A0f(40.0f);
                        r2.A0S(27.0f);
                        r2.A0B();
                        r0 = r2.A00;
                        csz.A0p(r0);
                    } catch (Exception unused) {
                        emx emxVar3 = this.A00;
                        r10 = r57.A0D;
                        r0 = C5329MmZ.A04(emxVar3, r10, strA0I2, null, null, iA02, 2J6.A0B(), 2J6.A0d(27));
                    }
                }
                r13 = 1Rt.A02;
                arrayListA0w = 18l.A0w(r0);
                1Rt r3 = 2H1.A0T(r13, Fv5.A0u());
                z4 = this.A04;
                1Rt r37 = 2QL.A0Q(r3, (1S9) null, Float.valueOf(Dhh.A01(z4 ? 1 : 0)), (Float) null, (Float) null);
                arrayListA0z = 001.A0z();
                arrayListA0z2 = 001.A0z();
                emxVar = this.A00;
                c4850Mch = emxVar.A0O;
                r1 = 1js.A1h;
                int iA01 = C4850Mch.A00(c4850Mch, r1);
                jA03 = 2J6.A03();
                context = r10.A0B;
                4MF r11 = 4MF.A01(r10);
                mel = MEL.HEADLINE4;
                arrayListA0z2.add(8hY.A03(AbstractC1602L6v.A0N(context, r11, mel), TextUtils.TruncateAt.END, r57, (1Rt) null, (2Qs) null, (1S9) null, strA0J, iA01, 0, strA0J2 != null ? 1 : Integer.MAX_VALUE, -1065006, jA03));
                if (strA0J2 != null) {
                    arrayListA0z2.add(8hY.A07(AbstractC1602L6v.A0N(context, 4MF.A01(r10), mel), r57, 2QL.A0Q(Fv6.A0V(r13, jA07), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), strA0J2, C4850Mch.A00(c4850Mch, r1), jA03));
                }
                arrayListA0z.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (!zEquals || ((!zA1V || z2) && zA00)) {
                    iA00 = C4850Mch.A00(c4850Mch, 1js.A2C);
                } else {
                    iA00 = 1k7.A02.A03(c4850Mch.A00);
                }
                jA0b = 2J6.A0b(13.0f);
                arrayListA0z.add(8hY.A0F(AbstractC1602L6v.A0M(context, 4MF.A01(r10), MEL.BODY4), r57, strA0I3, iA00, jA0b));
                if (7Uc.A01(emxVar.A0F, 7V0.A07, true)) {
                    if (str != null) {
                        arrayListA0z.add(8hY.A0F(c4850Mch.A04(r10), r57, str, C4850Mch.A00(c4850Mch, 1js.A2C), jA0b));
                    }
                    if (strA12 != null) {
                        arrayListA0z.add(8hY.A0F(c4850Mch.A04(r10), r57, strA12, C4850Mch.A00(c4850Mch, 1js.A2C), jA0b));
                    }
                }
                arrayList = arrayListA0w;
                arrayList.add(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                if (z4) {
                    1Rt r20 = 2H1.A0T(r13, Fv5.A0t());
                    ArrayList arrayListA0z3 = 001.A0z();
                    long jA0G = 2J6.A0G();
                    arrayListA0z3.add(C5329MmZ.A05(emxVar, r10, Integer.valueOf(C4850Mch.A00(c4850Mch, 1js.A29)), 2132476558, jA0G, jA0G));
                    arrayList = arrayListA0w;
                    arrayList.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                }
                return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayList, false);
            }
            String str7 = address.A01;
            if (str7 == null || str7.length() <= 0) {
                str7 = null;
            }
            String str8 = address.A04;
            if (str8 == null || str8.length() <= 0) {
                str8 = null;
            }
            strA0I = 39B.A01(", ", Dhk.A0x(str7, str8));
            iA02 = wsZA01.A02();
            2Qp r12 = (2Qp) 2Gp.A00(r57, new C6552NMa(wsZA01, fA00, 1), new Object[]{Integer.valueOf(iA02)});
            r57.A07();
            r57.A09(989008395, 0);
            Boolean boolValueOf3 = Boolean.valueOf(zEquals);
            Boolean boolValueOf4 = Boolean.valueOf(z6);
            String str9 = cardDetails.A0J;
            2Vw.A00(r57, new C6523NKx(this, 0, zEquals, z6), new Object[]{boolValueOf3, boolValueOf4, str9});
            r57.A07();
            r57.A09(989008396, 0);
            String str10 = cardDetails.A0C;
            L8A l8a2 = (L8A) 2Gp.A00(r57, C6557NMf.A02(this, 47), new Object[]{str9, str10});
            r57.A07();
            if (z5) {
                iOrdinal = enumC4215MGlA00.ordinal();
                if (iOrdinal != 1) {
                    iA02 = 2132479398;
                } else {
                    if (iOrdinal == 0) {
                        throw 18k.A1A();
                    }
                    iA02 = 2132479399;
                }
            }
            if (str2 != null) {
                emx emxVar4 = this.A00;
                r10 = r57.A0D;
                r0 = C5329MmZ.A04(emxVar4, r10, strA0I2, null, null, iA02, 2J6.A0B(), 2J6.A0d(27));
            } else {
                emx emxVar5 = this.A00;
                r10 = r57.A0D;
                r0 = C5329MmZ.A04(emxVar5, r10, strA0I2, null, null, iA02, 2J6.A0B(), 2J6.A0d(27));
            }
            r13 = 1Rt.A02;
            arrayListA0w = 18l.A0w(r0);
            1Rt r4 = 2H1.A0T(r13, Fv5.A0u());
            z4 = this.A04;
            1Rt r38 = 2QL.A0Q(r4, (1S9) null, Float.valueOf(Dhh.A01(z4 ? 1 : 0)), (Float) null, (Float) null);
            arrayListA0z = 001.A0z();
            arrayListA0z2 = 001.A0z();
            emxVar = this.A00;
            c4850Mch = emxVar.A0O;
            r1 = 1js.A1h;
            int iA03 = C4850Mch.A00(c4850Mch, r1);
            jA03 = 2J6.A03();
            context = r10.A0B;
            4MF r14 = 4MF.A01(r10);
            mel = MEL.HEADLINE4;
            arrayListA0z2.add(8hY.A03(AbstractC1602L6v.A0N(context, r14, mel), TextUtils.TruncateAt.END, r57, (1Rt) null, (2Qs) null, (1S9) null, strA0J, iA03, 0, strA0J2 != null ? 1 : Integer.MAX_VALUE, -1065006, jA03));
            if (strA0J2 != null) {
                arrayListA0z2.add(8hY.A07(AbstractC1602L6v.A0N(context, 4MF.A01(r10), mel), r57, 2QL.A0Q(Fv6.A0V(r13, jA07), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), strA0J2, C4850Mch.A00(c4850Mch, r1), jA03));
            }
            arrayListA0z.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (zEquals) {
                iA00 = C4850Mch.A00(c4850Mch, 1js.A2C);
            } else {
                iA00 = C4850Mch.A00(c4850Mch, 1js.A2C);
            }
            jA0b = 2J6.A0b(13.0f);
            arrayListA0z.add(8hY.A0F(AbstractC1602L6v.A0M(context, 4MF.A01(r10), MEL.BODY4), r57, strA0I3, iA00, jA0b));
            if (7Uc.A01(emxVar.A0F, 7V0.A07, true)) {
                if (str != null) {
                    arrayListA0z.add(8hY.A0F(c4850Mch.A04(r10), r57, str, C4850Mch.A00(c4850Mch, 1js.A2C), jA0b));
                }
                if (strA12 != null) {
                    arrayListA0z.add(8hY.A0F(c4850Mch.A04(r10), r57, strA12, C4850Mch.A00(c4850Mch, 1js.A2C), jA0b));
                }
            }
            arrayList = arrayListA0w;
            arrayList.add(new 2IP(r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            if (z4) {
                1Rt r21 = 2H1.A0T(r13, Fv5.A0t());
                ArrayList arrayListA0z4 = 001.A0z();
                long jA0G2 = 2J6.A0G();
                arrayListA0z4.add(C5329MmZ.A05(emxVar, r10, Integer.valueOf(C4850Mch.A00(c4850Mch, 1js.A29)), 2132476558, jA0G2, jA0G2));
                arrayList = arrayListA0w;
                arrayList.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            }
            return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayList, false);
        } catch (Throwable th) {
            r57.A07();
            throw th;
        }
        String str11 = address.A07;
        if (str11 == null || str11.length() <= 0) {
            strA12 = null;
        } else {
            if (str == null) {
                strA0I = 2ZT.A0I(r57, 2132017469);
            }
            strA12 = 4HW.A12(39B.A01(" ", Dhk.A0x(strA0I, str11)));
        }
        strA0I2 = 2ZT.A0I(r57, 2132017526);
        str2 = cardDetails.A0G;
        if (str2 != null) {
            if (str2.length() == 0) {
            }
        }
        boolean z7 = !z3;
        jA07 = 2J6.A07();
        float fA01 = Fv3.A00(r57, jA07);
        r57.A09(989008394, 0);
    }
}
