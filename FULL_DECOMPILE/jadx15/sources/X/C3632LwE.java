package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3632LwE extends 1NX {
    public int A00;
    public hVi A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    private final 5bU A03(Drawable drawable, 65P r50) {
        1Rt r4 = 1Rt.A02;
        1Rt r9 = 2H1.A08(r4, 100.0f);
        hVi hvi = this.A01;
        boolean z = this.A0C;
        csz.A0q(hvi, 1);
        long jFzs = ((long) (hvi.A02 - (z ? r50.Fzs(2J6.A07()) : 0))) | 9221401712017801216L;
        long jA0E = 2J6.A0E();
        boolean z2 = this.A0F;
        1Rt r37 = 2H1.A0s(r9, 1S9.A06(jA0E), 1S9.A06(jFzs), 1S9.A06(z2 ? ANS.A07() : 2ZT.A04(r50))).A00((z2 || this.A0K || !this.A0I || this.A0B == null) ? r4 : 20Y.A0U(r4, new Vun(12)));
        boolean z3 = this.A0D;
        2JS r31 = 2JS.A04;
        if (z3) {
            ArrayList arrayListA0z = 001.A0z();
            5bU r3 = A05(r50);
            AjZ.A00(r3, this.A05);
            arrayListA0z.add(r3);
            2JR r32 = 2JR.A03;
            1Rt r7 = 2H1.A05(r4, 100.0f);
            int i = hvi.A01;
            1Rt r26 = 2H1.A0C(r7, ((long) Math.max(i, Math.max(r50.Fzs(2ZT.A0C(r50, 2132410460)), r50.Fzs(2ZT.A06(r50))))) | 9221401712017801216L);
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r14 = 2QL.A0Q(Fv6.A0Q(r4, ((long) hvi.A00) | 9221401712017801216L), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new C3501Lu5(A09(r50, this.A06), i));
            arrayListA0z2.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z2.add(A06(drawable, r50));
            arrayListA0z.add(new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r31, r32, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, r31, (2JR) null, (5tT) null, (String) null, arrayListA0z, true);
        }
        ArrayList arrayListA0z4 = 001.A0z();
        2JR r25 = 2JR.A05;
        Float fA0d = 7Bs.A0d();
        Float fValueOf = Float.valueOf(0.0f);
        1Rt r19 = 2QL.A0Q(r4, (1S9) null, fA0d, fValueOf, (Float) null);
        ArrayList arrayListA0z5 = 001.A0z();
        arrayListA0z5.add(new C3501Lu5(A09(r50, this.A06), hvi.A01));
        arrayListA0z4.add(new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r25, (5tT) null, (String) null, arrayListA0z5, false));
        1Rt r15 = 2QL.A0Q(Fv6.A0V(r4, ((long) hvi.A00) | 9221401712017801216L), (1S9) null, fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z6 = 001.A0z();
        if (this.A0E) {
            arrayListA0z6.add(A08(r50, true));
        } else if (this.A0K) {
            arrayListA0z6.add(A04(2ZU.A01(2ZT.A0F(r50, 2132542546), Fv7.A0X(2Jv.A03(2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null)), 16.0d)), r50, Fv4.A0V(r4, r50, 2132030982), 2ZT.A0I(r50, 2132030981), 2ZT.A0C(r50, 2132410415), false));
        } else if (this.A0I) {
            5bU r5 = A05(r50);
            AjZ.A00(r5, this.A05);
            arrayListA0z6.add(r5);
        }
        arrayListA0z6.add(A06(drawable, r50));
        arrayListA0z4.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, true));
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r31, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
    }

    private final 5bU A04(1Jx r25, 65P r26, 1Rt r27, String str, long j, boolean z) {
        2JS r11 = 2JS.A04;
        2JR r12 = z ? 2JR.A03 : null;
        20X r2 = 1Rt.A02;
        1Rt r6 = 2Jv.A02(2QL.A0U(r2, z ? 2ZX.A03 : 2ZX.A02)).A00(r27).A00(z ? 2H1.A01(2H1.A0C(ANS.A0P(r2, 2J6.A07()), Fv5.A06(Math.max(r26.Fzs(2ZT.A0C(r26, 2132410416)), r26.Fzs(2J6.A0G()))))) : 2H1.A01(r2));
        ArrayList arrayListA0w = 18l.A0w(r25);
        int iA00 = 2ZT.A00(r26, this.A01.A0i.secondaryText);
        long jA07 = 2J6.A07();
        arrayListA0w.add(8hY.A0Q(r26, 2Jv.A03(2QL.A0Q(2H1.A0I(r2, 1S9.A06(jA07)), (1S9) null, (Float) null, 7Bs.A0d(), (Float) null)), str, iA00, -11550736, j));
        2JV r5 = new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r11, r12, (5tT) null, (String) null, arrayListA0w, false);
        return z ? r5 : new 2IP(Fv4.A0W(ANS.A0P(r2, jA07), r26, 2132410416), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r5), false);
    }

    private final 5bU A05(65P r26) {
        String strA0I = 2ZT.A0I(r26, 2132035976);
        boolean z = this.A0D;
        int i = z ? 12 : 16;
        Drawable drawableA0F = 2ZT.A0F(r26, 2132542543);
        1Rt r2 = 1Rt.A02;
        2Km r18 = 2ZU.A01(drawableA0F, 2Jv.A03(2QL.A0Q(Fv7.A0X(r2, i), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null)));
        1Rt r9 = 2QR.A07(2Jv.A07(r2, strA0I), L8W.A03(this, 56), 0.0f, 0.0f);
        Function0 function0 = this.A08;
        boolean z2 = this.A0H;
        if (function0 != null) {
            r2 = L8W.A00(Fv7.A0b(20Y.A0Q(Fv3.A0U(r2), (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, Fv6.A0x(r26)), new NOJ(2ZT.A0I(r26, z2 ? 2132035980 : 2132035977), 8)), function0, 59);
        }
        return A04(r18, r26, r9.A00(r2), strA0I, z ? 2J6.A0b(11.0f) : 2ZT.A0C(r26, 2132410415), z);
    }

    private final 2JV A06(Drawable drawable, 65P r36) {
        2JS r18 = 2JS.A04;
        boolean z = this.A0D;
        Float fA0d = 7Bs.A0d();
        1Rt r13 = 1Rt.A02;
        if (z) {
            r13 = 2QL.A0Q(r13, (1S9) null, (Float) null, fA0d, (Float) null);
        }
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A07;
        String strA0J = 2ZT.A0J(r36, this.A03, 2132035988);
        hVi hvi = this.A01;
        arrayListA0z.add(AbstractC4477MRc.A00(r36, 2QL.A0Q(r13, (1S9) null, (Float) null, fA0d, (Float) null), hvi.A0i, str, strA0J));
        if (this.A0G) {
            Fv4.A0v(2ZT.A0F(r36, 2132476140), Fv4.A0V(2QL.A0Q(2H1.A0Y(Fv4.A0S(r13, 2J6.A0I()), Fv5.A0t(), Fv5.A0r()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), r36, 2132030882), arrayListA0z);
        }
        Function0 function0 = this.A0B;
        if (function0 != null) {
            long jA06 = 2ZT.A06(r36);
            long jA0F = 2J6.A0F();
            int iFzs = r36.Fzs(jA0F);
            int iMin = this.A0C ? Math.min(iFzs, hvi.A02 - r36.Fzs(2J6.A07())) : iFzs;
            2JR r25 = 2JR.A03;
            1Rt r20 = 20Y.A0R(2Jv.A09(Fv4.A0V(L8W.A00(20Y.A0Q(2QL.A0Q(Fv6.A0V(Fv4.A0S(r13, jA06), 2J6.A07()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), (1S9) null, 1S9.A06(jA0F), (1S9) null, (1S9) null, AbstractC1600L6t.A0Z(iMin), (1S9) null, Fv4.A0d((iFzs * 2) - iMin)), function0, 57), r36, 2132036042), "android.widget.ImageView"), C4975Mej.A00);
            ArrayList arrayListA0z2 = 001.A0z();
            Fv4.A0v(drawable, Fv4.A0S(r13, 2J6.A0G()), arrayListA0z2);
            arrayListA0z.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r18, r25, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r18, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final 2JV A07(65P r48, 1Rt r49) {
        String str = this.A04;
        if (str == null || this.A0A == null) {
            return null;
        }
        2JS r41 = 2JS.A04;
        2JR r42 = 2JR.A03;
        1Rt r4 = L8W.A00(Fv7.A0a(r49, 2ZT.A0J(r48, str, 2132030306)), this, 55);
        long jA0G = 2J6.A0G();
        1Rt r36 = 20Y.A0N(r4, 1S9.A06(jA0G));
        ArrayList arrayListA0z = 001.A0z();
        MigColorScheme migColorScheme = this.A02;
        1i4 r13 = 1i4.A37;
        1zw r14 = 1zw.A07;
        20X r2 = 1Rt.A02;
        1Rt r15 = 2Jv.A03(Fv4.A0S(r2, jA0G));
        Integer num = 0Rv.A00;
        arrayListA0z.add(new 8zP(ImageView.ScaleType.CENTER_INSIDE, r13, r14, r15, 2HT.A0J, migColorScheme, num));
        20V r16 = 20V.A0A;
        2QF r17 = 2QF.A0B;
        1Rt r11 = 2Jv.A03(2QL.A0Q(Fv6.A0V(r2, 2J6.A07()), (1S9) null, (Float) null, Float.valueOf(1.0f), (Float) null));
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r11, (2Qs) null, 2QN.A04, r17, (5Dq) null, r16, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, 1, 0, -1, true, false, false, false, false, false, false));
        return new 2JV(r36, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r41, r42, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final C3438Lt4 A08(65P r62, boolean z) {
        20X r3;
        2JV r2;
        2QF r4 = z ? 2QF.A0D : 2QF.A0F;
        boolean z2 = this.A0J;
        if (z2) {
            2JS r55 = 2JS.A04;
            2JR r56 = 2JR.A03;
            r3 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            MigColorScheme migColorScheme = this.A02;
            arrayListA0z.add(Fv6.A0k(1i4.A4Q, 1zw.A07, Fv4.A0S(r3, 2J6.A0E()), r4, migColorScheme));
            String str = this.A04;
            if (str == null) {
                throw 001.A0Q("Required value was null.");
            }
            String strA0J = 2ZT.A0J(r62, str, 2132030304);
            long jA0b = 2J6.A0b(11.0f);
            Typeface typefaceA00 = 2R4.A05(20V.A0A).A00(Fv3.A05(r62));
            int iFZ9 = migColorScheme.FZ9(r4);
            1Rt r19 = Fv6.A0V(r3, 2J6.A07());
            long jA07 = ANS.A07();
            arrayListA0z.add(8hY.A00(typefaceA00, (TextUtils.TruncateAt) null, (5dD) null, (1PX) null, r62, r19, (2Qs) null, 2QN.A04, (1S9) null, (1S9) null, strA0J, (CharSequence) null, (Integer) null, (Integer) null, (String) null, 1.0f, 0.0f, iFZ9, 0, -7829368, 0, 0, 1, 0, 0, jA0b, jA07, jA07, jA07, jA07, jA07, false, false, false, true));
            r2 = new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r55, r56, (5tT) null, (String) null, arrayListA0z, false);
        } else {
            r3 = 1Rt.A02;
            r2 = A07(r62, r3);
            if (r2 == null) {
                throw 001.A0Q("Required value was null.");
            }
        }
        Function0 function0 = this.A0A;
        if (function0 == null) {
            throw 001.A0Q("Required value was null.");
        }
        5jK r1 = C3438Lt4.A0C;
        String str2 = this.A05;
        MigColorScheme migColorScheme2 = this.A02;
        Function0 function1 = this.A08;
        L75 l75A04 = L75.A04(97);
        csz.A0q(migColorScheme2, 0);
        C3041Lmf c3041Lmf = new C3041Lmf();
        c3041Lmf.A02 = migColorScheme2;
        c3041Lmf.A04 = l75A04;
        c3041Lmf.A03 = function1;
        c3041Lmf.A00 = r3;
        c3041Lmf.A01 = r4;
        c3041Lmf.A06 = false;
        c3041Lmf.A05 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0I = 2ZT.A0I(r62, 2132035976);
        String str3 = this.A04;
        if (str3 == null) {
            throw 001.A0Q("Required value was null.");
        }
        String strA0y = Fv5.A0y(r62, strA0I, str3, 2132030308);
        if (function1 == null) {
            function1 = function0;
        }
        Function0 function2 = this.A09;
        1Rt r0 = ANS.A0P(r3, z ? 2J6.A07() : Fv5.A06(this.A01.A0a));
        csz.A0q(str2, 0);
        csz.A0j(function2);
        C3438Lt4 c3438Lt4 = new C3438Lt4();
        c3438Lt4.A04 = str2;
        c3438Lt4.A00 = c3041Lmf;
        c3438Lt4.A01 = r2;
        c3438Lt4.A03 = strA0y;
        c3438Lt4.A05 = function1;
        c3438Lt4.A06 = function0;
        c3438Lt4.A07 = function2;
        c3438Lt4.A02 = r0;
        c3438Lt4.A08 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3438Lt4;
    }

    private final 99n A09(65P r5, String str) {
        return new 99n(new PicSquare(new PicSquareUrlWithSize(this.A00, str), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null), 2ZT.A0I(r5, 2132030853), 2qs.A03.asInt);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105  */
    /* JADX WARN: Code duplicated, block: B:41:0x0109  */
    /* JADX WARN: Code duplicated, block: B:44:0x0168  */
    /* JADX WARN: Code duplicated, block: B:47:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0225  */
    /* JADX WARN: Code duplicated, block: B:53:0x0230  */
    /* JADX WARN: Code duplicated, block: B:57:0x0261  */
    /* JADX WARN: Code duplicated, block: B:59:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:66:0x02e9 A[PHI: r16
      0x02e9: PHI (r16v9 boolean) = (r16v0 boolean), (r16v10 boolean) binds: [B:31:0x00a3, B:29:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x02ee  */
    public 1Jx render(2Gk r64) {
        boolean z;
        1Rt r13;
        1Rt r4;
        int iA01;
        ArrayList arrayListA0z;
        1S9 r2;
        1Rt r46;
        ArrayList arrayListA0z2;
        Float fValueOf;
        MigColorScheme migColorScheme;
        long jA09;
        1S9 r54;
        1S9 r55;
        1S9 r56;
        1S9 r59;
        1S9 r60;
        1S9 r61;
        1S9 r62;
        1S9 r31;
        1S9 r32;
        1S9 r20;
        Function0 function0;
        boolean z2;
        2JV r1;
        Object c3275LqR;
        csz.A0q(r64, 0);
        hVi hvi = this.A01;
        if (hvi.A0x) {
            int iA00 = 2ZT.A00(r64, hvi.A0i.foreground);
            r64.A09(-446858490, 0);
            try {
                Drawable drawableA07 = Fv6.A07(r64, new L7X(r64, iA00, 18), new Object[]{Integer.valueOf(iA00)});
                csz.A0p(drawableA07);
                if (!this.A0F) {
                    return A03(drawableA07, r64);
                }
                2JS r10 = 2JS.A04;
                1Rt r5 = 1Rt.A02;
                1Rt r6 = 2H1.A0R(r5, Fv6.A0x(r64)).A00((this.A0K || !this.A0I || this.A0B == null) ? r5 : 20Y.A0U(r5, new Vun(12)));
                ArrayList arrayListA0z3 = 001.A0z();
                2JV r3 = A07(r64, 2H1.A0N(r5, ANT.A0U(this.A01.A04)));
                if (r3 != null) {
                    arrayListA0z3.add(r3);
                }
                arrayListA0z3.add(A03(drawableA07, r64));
                return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, r10, (2JR) null, (5tT) null, (String) null, arrayListA0z3, true);
            } catch (Throwable th) {
                r64.A07();
                throw th;
            }
        }
        boolean z3 = hvi.A0s;
        boolean z4 = hvi.A0w;
        if (z3) {
            z = true;
            if (z4) {
                z = false;
                if (!z4) {
                    r13 = 1Rt.A02;
                    r4 = 2H1.A0U(2QL.A01(r13), Fv5.A0l());
                } else {
                    r4 = 1Rt.A02;
                    r13 = r4;
                    if (z) {
                        iA01 = hvi.A01;
                    }
                }
            } else {
                r4 = 1Rt.A02;
                r13 = r4;
                if (z) {
                    iA01 = hvi.A01;
                }
            }
            2JS r51 = 2JS.A04;
            2JR r52 = 2JR.A03;
            arrayListA0z = 001.A0z();
            if (z3) {
                r2 = null;
                r46 = 2H1.A0S(r13, ANT.A0U(hvi.A02)).A00(r4);
            } else {
                r2 = null;
                r46 = 2H1.A09(2H1.A0S(r13, Fv5.A0n()), 2ZT.A02(r64));
            }
            arrayListA0z2 = 001.A0z();
            fValueOf = Float.valueOf(0.0f);
            arrayListA0z2.add(Fv7.A0c(new C3501Lu5(A09(r64, this.A06), iA01), 2QL.A0Q(r13, r2, r2, fValueOf, r2), 2IW.A00(r64.A0D)));
            String str = this.A07;
            20V r26 = 20V.A03;
            migColorScheme = this.A02;
            2QF r24 = 2QF.A0B;
            int i = z4 ? 1 : Integer.MAX_VALUE;
            if (z) {
                jA09 = Fv5.A06(hvi.A00);
            } else {
                jA09 = 2J6.A09();
            }
            r54 = r2;
            r55 = r2;
            r56 = r2;
            r59 = r2;
            r60 = r2;
            r61 = r2;
            r62 = r2;
            1Rt r21 = 2H1.A0y(r13, r54, r55, r56, 1S9.A06(jA09), r2, r59, r60, r61, r62);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            5dD r19 = 1VA.A03;
            2QN r23 = 2QN.A04;
            1S9 r22 = r2;
            1S9 r25 = r2;
            1S9 r28 = r2;
            1S9 r29 = r2;
            r31 = r2;
            r32 = r2;
            r20 = r2;
            arrayListA0z2.add(new 2QO(alignment, truncateAt, r19, r20, r21, r22, r23, r24, r25, r26, migColorScheme, r28, r29, str, r31, r32, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, false, true, false, false, false, false));
            if (this.A0G) {
                Fv4.A0v(2ZT.A0F(r64, 2132476140), Fv4.A0V(2QL.A0Q(2H1.A0y(Fv4.A0S(r13, 2J6.A0I()), r54, r55, r56, Fv5.A0r(), Fv5.A0q(), r59, r60, r61, r62), r2, r2, fValueOf, r2), r64, 2132030882), arrayListA0z2);
            }
            arrayListA0z2.add(new 2QO(alignment, truncateAt, r19, r20, 2QL.A0Q(2H1.A0y(r13, r54, r55, r56, Fv5.A0r(), r2, r59, r60, r61, r62), r2, r2, fValueOf, r2), r22, r23, r24, r25, 20V.A02, migColorScheme, r28, r29, 2ZT.A0J(r64, this.A03, 2132035988), r31, r32, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            function0 = this.A0B;
            if (function0 != null) {
                1iX r17 = 1iX.A10;
                4Ib r18 = 4Ib.A03;
                String strA0I = 2ZT.A0I(r64, 2132036042);
                2LP r7 = new 2LP(r2, r2, L8W.A03(function0, 58));
                4eH r27 = 4eH.A04;
                2HT r210 = 2HT.A0J;
                arrayListA0z2.add(new 37A(r17, r18, r7, r20, 2QL.A0Q(2H1.A0y(r13, r31, r32, r2, Fv5.A0t(), r2, r2, r2, r2, r2), r2, r2, fValueOf, r2), r210, r2, r2, r210, r27, r2, migColorScheme, strA0I, true));
            }
            1S9 r48 = r2;
            1S9 r49 = r2;
            1S9 r50 = r2;
            1S9 r53 = r2;
            arrayListA0z.add(new 2JV(r46, r2, r48, r49, r50, r51, r52, r53, r54, arrayListA0z2, false));
            z2 = this.A0E;
            if (z2) {
                arrayListA0z.add(A08(r64, false));
            } else {
                r1 = A07(r64, 2H1.A0y(r13, r2, r2, r2, r20, ANT.A0U(this.A01.A04), r2, r2, r2, r2));
                if (r1 != null) {
                    arrayListA0z.add(r1);
                }
            }
            if (!this.A0K) {
                if (this.A0I && !z2) {
                    Function0 function1 = this.A09;
                    Function0 function2 = this.A08;
                    1Rt r8 = 2H1.A0y(r13, r2, r2, r2, r20, ANT.A0U(hvi.A0a), r2, r2, r2, r2);
                    boolean z5 = this.A0H;
                    boolean z6 = this.A0J;
                    2QF r9 = 2QF.A0F;
                    csz.A0q(function1, 1);
                    C3041Lmf c3041Lmf = new C3041Lmf();
                    c3041Lmf.A02 = migColorScheme;
                    c3041Lmf.A04 = function1;
                    c3041Lmf.A03 = function2;
                    c3041Lmf.A00 = r8;
                    c3041Lmf.A01 = r9;
                    c3041Lmf.A06 = z5;
                    c3041Lmf.A05 = z6;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3041Lmf, this.A05);
                    c3275LqR = c3041Lmf;
                }
                return new 2IP(r13, r48, r49, r50, r51, r52, r53, r54, arrayListA0z, false);
            }
            c3275LqR = new C3275LqR(2H1.A0y(r13, r2, r2, r2, r2, ANT.A0U(hvi.A0a), r2, r2, r2, r2), 2QF.A0I, migColorScheme);
            arrayListA0z.add(c3275LqR);
            return new 2IP(r13, r48, r49, r50, r51, r52, r53, r54, arrayListA0z, false);
        }
        z = false;
        if (!z4) {
            r4 = 1Rt.A02;
            r13 = r4;
            if (z) {
                iA01 = hvi.A01;
            }
            2JS r57 = 2JS.A04;
            2JR r58 = 2JR.A03;
            arrayListA0z = 001.A0z();
            if (z3) {
                r2 = null;
                r46 = 2H1.A0S(r13, ANT.A0U(hvi.A02)).A00(r4);
            } else {
                r2 = null;
                r46 = 2H1.A09(2H1.A0S(r13, Fv5.A0n()), 2ZT.A02(r64));
            }
            arrayListA0z2 = 001.A0z();
            fValueOf = Float.valueOf(0.0f);
            arrayListA0z2.add(Fv7.A0c(new C3501Lu5(A09(r64, this.A06), iA01), 2QL.A0Q(r13, r2, r2, fValueOf, r2), 2IW.A00(r64.A0D)));
            String str2 = this.A07;
            20V r211 = 20V.A03;
            migColorScheme = this.A02;
            2QF r212 = 2QF.A0B;
            if (z4) {
            }
            if (z) {
                jA09 = Fv5.A06(hvi.A00);
            } else {
                jA09 = 2J6.A09();
            }
            r54 = r2;
            r55 = r2;
            r56 = r2;
            r59 = r2;
            r60 = r2;
            r61 = r2;
            r62 = r2;
            1Rt r213 = 2H1.A0y(r13, r54, r55, r56, 1S9.A06(jA09), r2, r59, r60, r61, r62);
            TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
            5dD r110 = 1VA.A03;
            2QN r214 = 2QN.A04;
            1S9 r215 = r2;
            1S9 r216 = r2;
            1S9 r217 = r2;
            1S9 r218 = r2;
            r31 = r2;
            r32 = r2;
            r20 = r2;
            arrayListA0z2.add(new 2QO(alignment2, truncateAt2, r110, r20, r213, r215, r214, r212, r216, r211, migColorScheme, r217, r218, str2, r31, r32, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, false, true, false, false, false, false));
            if (this.A0G) {
                Fv4.A0v(2ZT.A0F(r64, 2132476140), Fv4.A0V(2QL.A0Q(2H1.A0y(Fv4.A0S(r13, 2J6.A0I()), r54, r55, r56, Fv5.A0r(), Fv5.A0q(), r59, r60, r61, r62), r2, r2, fValueOf, r2), r64, 2132030882), arrayListA0z2);
            }
            arrayListA0z2.add(new 2QO(alignment2, truncateAt2, r110, r20, 2QL.A0Q(2H1.A0y(r13, r54, r55, r56, Fv5.A0r(), r2, r59, r60, r61, r62), r2, r2, fValueOf, r2), r215, r214, r212, r216, 20V.A02, migColorScheme, r217, r218, 2ZT.A0J(r64, this.A03, 2132035988), r31, r32, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
            function0 = this.A0B;
            if (function0 != null) {
                1iX r111 = 1iX.A10;
                4Ib r112 = 4Ib.A03;
                String strA0I2 = 2ZT.A0I(r64, 2132036042);
                2LP r11 = new 2LP(r2, r2, L8W.A03(function0, 58));
                4eH r219 = 4eH.A04;
                2HT r2110 = 2HT.A0J;
                arrayListA0z2.add(new 37A(r111, r112, r11, r20, 2QL.A0Q(2H1.A0y(r13, r31, r32, r2, Fv5.A0t(), r2, r2, r2, r2, r2), r2, r2, fValueOf, r2), r2110, r2, r2, r2110, r219, r2, migColorScheme, strA0I2, true));
            }
            1S9 r410 = r2;
            1S9 r411 = r2;
            1S9 r510 = r2;
            1S9 r511 = r2;
            arrayListA0z.add(new 2JV(r46, r2, r410, r411, r510, r57, r58, r511, r54, arrayListA0z2, false));
            z2 = this.A0E;
            if (z2) {
                arrayListA0z.add(A08(r64, false));
            } else {
                r1 = A07(r64, 2H1.A0y(r13, r2, r2, r2, r20, ANT.A0U(this.A01.A04), r2, r2, r2, r2));
                if (r1 != null) {
                    arrayListA0z.add(r1);
                }
            }
            if (!this.A0K) {
                if (this.A0I) {
                    Function0 function3 = this.A09;
                    Function0 function4 = this.A08;
                    1Rt r12 = 2H1.A0y(r13, r2, r2, r2, r20, ANT.A0U(hvi.A0a), r2, r2, r2, r2);
                    boolean z7 = this.A0H;
                    boolean z8 = this.A0J;
                    2QF r14 = 2QF.A0F;
                    csz.A0q(function3, 1);
                    C3041Lmf c3041Lmf2 = new C3041Lmf();
                    c3041Lmf2.A02 = migColorScheme;
                    c3041Lmf2.A04 = function3;
                    c3041Lmf2.A03 = function4;
                    c3041Lmf2.A00 = r12;
                    c3041Lmf2.A01 = r14;
                    c3041Lmf2.A06 = z7;
                    c3041Lmf2.A05 = z8;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3041Lmf2, this.A05);
                    c3275LqR = c3041Lmf2;
                }
                return new 2IP(r13, r410, r411, r510, r57, r58, r511, r54, arrayListA0z, false);
            }
            c3275LqR = new C3275LqR(2H1.A0y(r13, r2, r2, r2, r2, ANT.A0U(hvi.A0a), r2, r2, r2, r2), 2QF.A0I, migColorScheme);
            arrayListA0z.add(c3275LqR);
            return new 2IP(r13, r410, r411, r510, r57, r58, r511, r54, arrayListA0z, false);
        }
        r13 = 1Rt.A02;
        r4 = 2H1.A0U(2QL.A01(r13), Fv5.A0l());
        iA01 = Fv4.A01(r64, 26);
        2JS r512 = 2JS.A04;
        2JR r513 = 2JR.A03;
        arrayListA0z = 001.A0z();
        if (z3) {
            r2 = null;
            r46 = 2H1.A0S(r13, ANT.A0U(hvi.A02)).A00(r4);
        } else {
            r2 = null;
            r46 = 2H1.A09(2H1.A0S(r13, Fv5.A0n()), 2ZT.A02(r64));
        }
        arrayListA0z2 = 001.A0z();
        fValueOf = Float.valueOf(0.0f);
        arrayListA0z2.add(Fv7.A0c(new C3501Lu5(A09(r64, this.A06), iA01), 2QL.A0Q(r13, r2, r2, fValueOf, r2), 2IW.A00(r64.A0D)));
        String str3 = this.A07;
        20V r2111 = 20V.A03;
        migColorScheme = this.A02;
        2QF r2112 = 2QF.A0B;
        if (z4) {
        }
        if (z) {
            jA09 = Fv5.A06(hvi.A00);
        } else {
            jA09 = 2J6.A09();
        }
        r54 = r2;
        r55 = r2;
        r56 = r2;
        r59 = r2;
        r60 = r2;
        r61 = r2;
        r62 = r2;
        1Rt r2113 = 2H1.A0y(r13, r54, r55, r56, 1S9.A06(jA09), r2, r59, r60, r61, r62);
        TextUtils.TruncateAt truncateAt3 = TextUtils.TruncateAt.END;
        Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
        5dD r113 = 1VA.A03;
        2QN r2114 = 2QN.A04;
        1S9 r2115 = r2;
        1S9 r2116 = r2;
        1S9 r2117 = r2;
        1S9 r2118 = r2;
        r31 = r2;
        r32 = r2;
        r20 = r2;
        arrayListA0z2.add(new 2QO(alignment3, truncateAt3, r113, r20, r2113, r2115, r2114, r2112, r2116, r2111, migColorScheme, r2117, r2118, str3, r31, r32, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, false, true, false, false, false, false));
        if (this.A0G) {
            Fv4.A0v(2ZT.A0F(r64, 2132476140), Fv4.A0V(2QL.A0Q(2H1.A0y(Fv4.A0S(r13, 2J6.A0I()), r54, r55, r56, Fv5.A0r(), Fv5.A0q(), r59, r60, r61, r62), r2, r2, fValueOf, r2), r64, 2132030882), arrayListA0z2);
        }
        arrayListA0z2.add(new 2QO(alignment3, truncateAt3, r113, r20, 2QL.A0Q(2H1.A0y(r13, r54, r55, r56, Fv5.A0r(), r2, r59, r60, r61, r62), r2, r2, fValueOf, r2), r2115, r2114, r2112, r2116, 20V.A02, migColorScheme, r2117, r2118, 2ZT.A0J(r64, this.A03, 2132035988), r31, r32, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        function0 = this.A0B;
        if (function0 != null) {
            1iX r114 = 1iX.A10;
            4Ib r115 = 4Ib.A03;
            String strA0I3 = 2ZT.A0I(r64, 2132036042);
            2LP r15 = new 2LP(r2, r2, L8W.A03(function0, 58));
            4eH r2119 = 4eH.A04;
            2HT r21110 = 2HT.A0J;
            arrayListA0z2.add(new 37A(r114, r115, r15, r20, 2QL.A0Q(2H1.A0y(r13, r31, r32, r2, Fv5.A0t(), r2, r2, r2, r2, r2), r2, r2, fValueOf, r2), r21110, r2, r2, r21110, r2119, r2, migColorScheme, strA0I3, true));
        }
        1S9 r412 = r2;
        1S9 r413 = r2;
        1S9 r514 = r2;
        1S9 r515 = r2;
        arrayListA0z.add(new 2JV(r46, r2, r412, r413, r514, r512, r513, r515, r54, arrayListA0z2, false));
        z2 = this.A0E;
        if (z2) {
            arrayListA0z.add(A08(r64, false));
        } else {
            r1 = A07(r64, 2H1.A0y(r13, r2, r2, r2, r20, ANT.A0U(this.A01.A04), r2, r2, r2, r2));
            if (r1 != null) {
                arrayListA0z.add(r1);
            }
        }
        if (!this.A0K) {
            if (this.A0I) {
                Function0 function5 = this.A09;
                Function0 function6 = this.A08;
                1Rt r16 = 2H1.A0y(r13, r2, r2, r2, r20, ANT.A0U(hvi.A0a), r2, r2, r2, r2);
                boolean z9 = this.A0H;
                boolean z10 = this.A0J;
                2QF r116 = 2QF.A0F;
                csz.A0q(function5, 1);
                C3041Lmf c3041Lmf3 = new C3041Lmf();
                c3041Lmf3.A02 = migColorScheme;
                c3041Lmf3.A04 = function5;
                c3041Lmf3.A03 = function6;
                c3041Lmf3.A00 = r16;
                c3041Lmf3.A01 = r116;
                c3041Lmf3.A06 = z9;
                c3041Lmf3.A05 = z10;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                AjZ.A00(c3041Lmf3, this.A05);
                c3275LqR = c3041Lmf3;
            }
            return new 2IP(r13, r412, r413, r514, r512, r513, r515, r54, arrayListA0z, false);
        }
        c3275LqR = new C3275LqR(2H1.A0y(r13, r2, r2, r2, r2, ANT.A0U(hvi.A0a), r2, r2, r2, r2), 2QF.A0I, migColorScheme);
        arrayListA0z.add(c3275LqR);
        return new 2IP(r13, r412, r413, r514, r512, r513, r515, r54, arrayListA0z, false);
    }
}
