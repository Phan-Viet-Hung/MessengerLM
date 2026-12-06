package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lve, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3597Lve extends 1NX {
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final long A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public static final long A0I;
    public static final long A0J;
    public static final Typeface A0K;
    public static final Typeface A0L;
    public int A00;
    public emx A01;
    public fh8 A02;
    public dI8 A03;
    public CardDetails A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;

    static {
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        csz.A0a(typefaceCreate);
        A0L = typefaceCreate;
        Typeface typefaceCreate2 = Typeface.create("sans-serif", 0);
        csz.A0a(typefaceCreate2);
        A0K = typefaceCreate2;
        A0G = 2J6.A0C();
        long jA0E = 2J6.A0E();
        A0E = jA0E;
        A0F = 2J6.A09();
        A0H = jA0E;
        A0B = jA0E;
        A0D = jA0E;
        A09 = 2J6.A07();
        A0C = 2J6.A0K();
        A0A = 2J6.A0H();
        A0J = 2J6.A0b(13.0f);
        A0I = 2J6.A02();
    }

    public static final 1Nm A03(C3597Lve c3597Lve, 2Qp r5, 65P r6, WsZ wsZ) {
        String str = c3597Lve.A04.A0G;
        if (str == null || str.length() == 0) {
            return C5329MmZ.A05(c3597Lve.A01, r6.BMg(), null, wsZ.A02(), A0C, A0A);
        }
        8f2 r1 = AbstractC1601L6u.A0J(r6);
        r1.A24(Uri.parse(str));
        r1.A28(CallerContext.A0A("VirtualCardSoftKeyboardComponent"));
        r1.A26(r5);
        r1.A0f(32.0f);
        r1.A0S(20.0f);
        return Fv5.A0C(r1);
    }

    public static final 2IP A04(C3597Lve c3597Lve, 65P r12, CharSequence charSequence, CharSequence charSequence2) {
        1Rt r2 = 2H1.A0I(1Rt.A02, 1S9.A06(A0B));
        ArrayList arrayListA0z = 001.A0z();
        long j = A0J;
        C4850Mch c4850Mch = c3597Lve.A01.A0O;
        arrayListA0z.add(8hY.A0D(A0L, r12, charSequence, C4850Mch.A00(c4850Mch, 1js.A1h), j));
        long j2 = A0I;
        arrayListA0z.add(8hY.A0D(A0K, r12, charSequence2, C4850Mch.A00(c4850Mch, 1js.A2C), j2));
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0112  */
    /* JADX WARN: Code duplicated, block: B:33:0x014a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0150  */
    /* JADX WARN: Code duplicated, block: B:39:0x017c  */
    /* JADX WARN: Code duplicated, block: B:42:0x020c  */
    /* JADX WARN: Code duplicated, block: B:56:0x024a A[DONT_INVERT, PHI: r12 r14 r16
      0x024a: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v9 java.lang.String), (r12v9 java.lang.String) binds: [B:53:0x0244, B:24:0x00e1, B:25:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x024a: PHI (r14v5 java.lang.String) = (r14v4 java.lang.String), (r14v8 java.lang.String), (r14v8 java.lang.String) binds: [B:53:0x0244, B:24:0x00e1, B:25:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x024a: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v4 java.lang.String), (r16v4 java.lang.String) binds: [B:53:0x0244, B:24:0x00e1, B:25:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x024c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0259  */
    /* JADX WARN: Code duplicated, block: B:60:0x0262  */
    public 1Jx render(2Gk r74) {
        String strA0y;
        String strA0I;
        String strA0y2;
        String strA0y3;
        String strA0J;
        int i;
        Object[] objArr;
        20X r1;
        Float fA0d;
        ArrayList arrayListA0z;
        ArrayList arrayListA0z2;
        1Nm r3;
        dLv dlv;
        csz.A0q(r74, 0);
        CardDetails cardDetails = this.A04;
        WsZ wsZA01 = emu.A01(cardDetails);
        long j = A0G;
        float fA01 = AbstractC1600L6t.A01(AbstractC1600L6t.A08(r74.A0D.A0E, 1, j));
        C4850Mch c4850Mch = this.A01.A0O;
        1js r8 = 1js.A0K;
        Context context = c4850Mch.A00;
        1k9 r19 = 1k7.A02;
        int iA04 = r19.A04(context, r8);
        int iA05 = r19.A04(c4850Mch.A00, 1js.A0M);
        r74.A09(118803439, 0);
        try {
            ColorDrawable colorDrawable = (ColorDrawable) NMB.A00(r74, new Object[]{Integer.valueOf(iA04)}, iA04, 1);
            r74.A07();
            r74.A09(118803440, 0);
            Drawable drawableA07 = Fv6.A07(r74, new C6513NKn(fA01, iA05, 1), new Object[]{Float.valueOf(fA01), Integer.valueOf(iA05)});
            r74.A09(118803441, 0);
            2Qp r9 = (2Qp) 2Gp.A00(r74, C6569NMr.A03(wsZA01, r74, 7), new Object[]{Integer.valueOf(wsZA01.A02())});
            r74.A07();
            dLv dlv2 = this.A02;
            String strA0y4 = (!(dlv2 instanceof dLv) || (dlv = dlv2) == null) ? null : Fv5.A0y(r74, dlv.A00, dlv.A01, 2132017765);
            String str = cardDetails.A0H;
            if (str == null) {
                str = wsZA01.humanReadableName;
            }
            String strA0I2 = 2ZT.A0I(r74, 2132017771);
            dI8 di8 = this.A03;
            if (di8 != null) {
                strA0y = Fv5.A0y(r74, di8.A02, di8.A03, 2132017765);
                strA0I = 2ZT.A0I(r74, 2132017769);
                if (this.A07) {
                    strA0y2 = di8.A00;
                    if (strA0y != null) {
                        strA0y3 = Fv5.A0y(r74, strA0y, di8.A01, 2132017767);
                    }
                    if (this.A07 || strA0y == null) {
                        if (strA0I != null) {
                            i = 2132017770;
                            objArr = new Object[]{strA0I, strA0I2};
                        } else if (strA0y4 != null) {
                            strA0J = 2ZT.A0J(r74, strA0y4, 2132017766);
                        } else {
                            strA0J = null;
                        }
                        r1 = 1Rt.A02;
                        1Rt r7 = 2H1.A0U(Fv5.A0L(drawableA07, r1, j), 1S9.A06(A0H));
                        fA0d = 7Bs.A0d();
                        1Rt r22 = 2QL.A0Q(r7, (1S9) null, (Float) null, fA0d, (Float) null).A00(di8 == null ? 2Jv.A07(r1, strA0J) : null);
                        1Rt r63 = 2H1.A0R(r1, ANT.A0U(this.A00));
                        ArrayList arrayListA0z3 = 001.A0z();
                        1Rt r53 = Fv6.A0e(20Y.A02(colorDrawable, r1), 1S9.A06(A0E), A0F);
                        ArrayList arrayListA0z4 = 001.A0z();
                        2JS r27 = 2JS.A04;
                        2JR r35 = 2JR.A08;
                        arrayListA0z = 001.A0z();
                        arrayListA0z2 = 001.A0z();
                        if (di8 == null) {
                            r3 = A03(this, r9, r74, wsZA01);
                            if (r3 != null) {
                                arrayListA0z2.add(r3);
                            }
                            arrayListA0z2.add(A04(this, r74, strA0y2, strA0y3));
                        } else {
                            Fv7.A1N(r74, 2QL.A0Q(r1, (1S9) null, (Float) null, fA0d, (Float) null), arrayListA0z2, new NNX(1, strA0J, r9, strA0y2, this, wsZA01, strA0y3));
                        }
                        arrayListA0z.add(new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                        if (this.A08) {
                            String strA0I3 = 2ZT.A0I(r74, 2132017768);
                            long j2 = A0J;
                            int iA06 = r19.A04(c4850Mch.A00, 1js.A0E);
                            Typeface typeface = A0L;
                            1Rt r38 = C6610NOh.A00(2QL.A0Q(Fv6.A0V(r1, A0D), (1S9) null, (Float) null, ANR.A0i(), (Float) null), this, 63);
                            long jA07 = ANS.A07();
                            arrayListA0z.add(8hY.A0A(typeface, r74, r38, strA0I3, iA06, j2, jA07, jA07, jA07, jA07, jA07));
                        }
                        arrayListA0z4.add(new 2JV(r1, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, r35, (5tT) null, (String) null, arrayListA0z, false));
                        arrayListA0z3.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                        return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                    }
                    i = 2132017763;
                    objArr = new Object[]{di8.A00, strA0y, di8.A01};
                    strA0J = 2ZT.A0K(r74, objArr, i);
                    r1 = 1Rt.A02;
                    1Rt r10 = 2H1.A0U(Fv5.A0L(drawableA07, r1, j), 1S9.A06(A0H));
                    fA0d = 7Bs.A0d();
                    1Rt r23 = 2QL.A0Q(r10, (1S9) null, (Float) null, fA0d, (Float) null).A00(di8 == null ? 2Jv.A07(r1, strA0J) : null);
                    1Rt r64 = 2H1.A0R(r1, ANT.A0U(this.A00));
                    ArrayList arrayListA0z5 = 001.A0z();
                    1Rt r54 = Fv6.A0e(20Y.A02(colorDrawable, r1), 1S9.A06(A0E), A0F);
                    ArrayList arrayListA0z6 = 001.A0z();
                    2JS r28 = 2JS.A04;
                    2JR r36 = 2JR.A08;
                    arrayListA0z = 001.A0z();
                    arrayListA0z2 = 001.A0z();
                    if (di8 == null) {
                        r3 = A03(this, r9, r74, wsZA01);
                        if (r3 != null) {
                            arrayListA0z2.add(r3);
                        }
                        arrayListA0z2.add(A04(this, r74, strA0y2, strA0y3));
                    } else {
                        Fv7.A1N(r74, 2QL.A0Q(r1, (1S9) null, (Float) null, fA0d, (Float) null), arrayListA0z2, new NNX(1, strA0J, r9, strA0y2, this, wsZA01, strA0y3));
                    }
                    arrayListA0z.add(new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                    if (this.A08) {
                        String strA0I4 = 2ZT.A0I(r74, 2132017768);
                        long j3 = A0J;
                        int iA07 = r19.A04(c4850Mch.A00, 1js.A0E);
                        Typeface typeface2 = A0L;
                        1Rt r39 = C6610NOh.A00(2QL.A0Q(Fv6.A0V(r1, A0D), (1S9) null, (Float) null, ANR.A0i(), (Float) null), this, 63);
                        long jA08 = ANS.A07();
                        arrayListA0z.add(8hY.A0A(typeface2, r74, r39, strA0I4, iA07, j3, jA08, jA08, jA08, jA08, jA08));
                    }
                    arrayListA0z6.add(new 2JV(r1, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, r36, (5tT) null, (String) null, arrayListA0z, false));
                    arrayListA0z5.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                    return new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
                }
                strA0y2 = strA0I;
            } else {
                strA0y = null;
                strA0I = null;
                if (strA0y4 == null) {
                    String str2 = cardDetails.A0B;
                    if (str2 == null && (str2 = cardDetails.A0L) == null) {
                        str2 = "••••";
                    }
                    strA0y2 = Fv5.A0y(r74, str, str2, 2132017764);
                } else {
                    strA0y2 = strA0y4;
                }
            }
            strA0y3 = strA0I2;
            if (di8 != null) {
                if (this.A07) {
                    if (strA0I != null) {
                        i = 2132017770;
                        objArr = new Object[]{strA0I, strA0I2};
                        strA0J = 2ZT.A0K(r74, objArr, i);
                    } else if (strA0y4 != null) {
                        strA0J = 2ZT.A0J(r74, strA0y4, 2132017766);
                    } else {
                        strA0J = null;
                    }
                } else if (strA0I != null) {
                    i = 2132017770;
                    objArr = new Object[]{strA0I, strA0I2};
                    strA0J = 2ZT.A0K(r74, objArr, i);
                } else if (strA0y4 != null) {
                    strA0J = 2ZT.A0J(r74, strA0y4, 2132017766);
                } else {
                    strA0J = null;
                }
            } else if (strA0I != null) {
                i = 2132017770;
                objArr = new Object[]{strA0I, strA0I2};
                strA0J = 2ZT.A0K(r74, objArr, i);
            } else if (strA0y4 != null) {
                strA0J = 2ZT.A0J(r74, strA0y4, 2132017766);
            } else {
                strA0J = null;
            }
            r1 = 1Rt.A02;
            1Rt r11 = 2H1.A0U(Fv5.A0L(drawableA07, r1, j), 1S9.A06(A0H));
            fA0d = 7Bs.A0d();
            1Rt r24 = 2QL.A0Q(r11, (1S9) null, (Float) null, fA0d, (Float) null).A00(di8 == null ? 2Jv.A07(r1, strA0J) : null);
            1Rt r65 = 2H1.A0R(r1, ANT.A0U(this.A00));
            ArrayList arrayListA0z7 = 001.A0z();
            1Rt r55 = Fv6.A0e(20Y.A02(colorDrawable, r1), 1S9.A06(A0E), A0F);
            ArrayList arrayListA0z8 = 001.A0z();
            2JS r29 = 2JS.A04;
            2JR r37 = 2JR.A08;
            arrayListA0z = 001.A0z();
            arrayListA0z2 = 001.A0z();
            if (di8 == null) {
                r3 = A03(this, r9, r74, wsZA01);
                if (r3 != null) {
                    arrayListA0z2.add(r3);
                }
                arrayListA0z2.add(A04(this, r74, strA0y2, strA0y3));
            } else {
                Fv7.A1N(r74, 2QL.A0Q(r1, (1S9) null, (Float) null, fA0d, (Float) null), arrayListA0z2, new NNX(1, strA0J, r9, strA0y2, this, wsZA01, strA0y3));
            }
            arrayListA0z.add(new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r29, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (this.A08) {
                String strA0I5 = 2ZT.A0I(r74, 2132017768);
                long j4 = A0J;
                int iA08 = r19.A04(c4850Mch.A00, 1js.A0E);
                Typeface typeface3 = A0L;
                1Rt r310 = C6610NOh.A00(2QL.A0Q(Fv6.A0V(r1, A0D), (1S9) null, (Float) null, ANR.A0i(), (Float) null), this, 63);
                long jA09 = ANS.A07();
                arrayListA0z.add(8hY.A0A(typeface3, r74, r310, strA0I5, iA08, j4, jA09, jA09, jA09, jA09, jA09));
            }
            arrayListA0z8.add(new 2JV(r1, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r29, r37, (5tT) null, (String) null, arrayListA0z, false));
            arrayListA0z7.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
            return new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false);
        } catch (Throwable th) {
            r74.A07();
            throw th;
        }
    }
}
