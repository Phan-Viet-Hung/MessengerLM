package X;

import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lw9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3627Lw9 extends 1NX {
    public static final float A0D = (float) Math.pow(0.20000000298023224d, 0.25d);
    public static final 1zw A0E = 1zw.A07;
    public final FbUserSession A00;
    public final 1PX A01;
    public final 5nA A02;
    public final hVi A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final 5nA A07;
    public final 5OT A08;
    public final 66S A09;
    public final Integer A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C3627Lw9(FbUserSession fbUserSession, 1PX r2, 5nA r3, 5nA r4, hVi hvi, 5OT r6, 66S r7, Integer num, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        4HX.A1O(fbUserSession, r7, r3);
        csz.A0h(hvi);
        csz.A0i(r2);
        this.A00 = fbUserSession;
        this.A08 = r6;
        this.A09 = r7;
        this.A02 = r3;
        this.A03 = hvi;
        this.A01 = r2;
        this.A0A = num;
        this.A0C = z;
        this.A04 = z2;
        this.A06 = z3;
        this.A0B = z4;
        this.A07 = r4;
        this.A05 = z5;
    }

    public static final 1PX A03(2Gk r8, 1PX r9, Function1 function1, boolean z, boolean z2) {
        r8.A09(980910766, 0);
        try {
            2Vu r5 = Fv5.A0H(r8, new C6524NKy(5, r9, function1, z));
            r8.A09(980910767, 0);
            2Vw.A00(r8, new NLI(1, r9, function1, r5, z2, z), new Object[]{r9, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return (1PX) Fv4.A0i(r8, r5);
        } catch (Throwable th) {
            r8.A07();
            throw th;
        }
    }

    public static final 1Qc A04(5nA r3, String str, 61W[] r5, boolean z) {
        csz.A0q(str, 0);
        2mN r2 = 1QY.A07(str);
        r2.A07((61W[]) Arrays.copyOf(r5, r5.length));
        r2.A03(z ? RPt.A01 : RPt.A00);
        2mN r1 = 1QY.A07(str);
        r1.A04(2ae.A00);
        r1.A03(RPt.A01);
        if (r3 != null) {
            ((3DM) r1).A05 = r3;
        }
        return AbstractC1601L6u.A0Q(r2, r1);
    }

    public static final B50 A05(FbUserSession fbUserSession, 1zx r20, 5nA r21, 65P r22, int i, int i2, boolean z) {
        return new B50(2ZT.A0G(r22, Integer.valueOf(r20.A05(1i4.A6B, A0E))), ImageView.ScaleType.CENTER, fbUserSession, (5nA) null, r21, 20Y.A0G(20Y.A0S(Fv7.A0W(1Rt.A02), "quicksnap_reply_send_button"), 0), (CharSequence) null, (Runnable) null, (Function1) null, i, i, i2, z, false, false, false, false, false, false, false, true);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x038d  */
    /* JADX WARN: Code duplicated, block: B:103:0x039e  */
    /* JADX WARN: Code duplicated, block: B:106:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:109:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x0445  */
    /* JADX WARN: Code duplicated, block: B:115:0x044b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x044d  */
    /* JADX WARN: Code duplicated, block: B:118:0x045c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0479  */
    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    /* JADX WARN: Code duplicated, block: B:121:0x048a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0490  */
    /* JADX WARN: Code duplicated, block: B:126:0x0494  */
    /* JADX WARN: Code duplicated, block: B:129:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x0131  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134 A[Catch: all -> 0x0511, TRY_ENTER, TryCatch #0 {all -> 0x0511, blocks: (B:24:0x006e, B:26:0x0085, B:28:0x0098, B:30:0x00cc, B:32:0x00d0, B:34:0x00d4, B:38:0x00df, B:40:0x00fe, B:46:0x015a, B:45:0x0134), top: B:134:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0162  */
    /* JADX WARN: Code duplicated, block: B:51:0x016c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0172  */
    /* JADX WARN: Code duplicated, block: B:56:0x018a  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0221  */
    /* JADX WARN: Code duplicated, block: B:67:0x0239  */
    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Code duplicated, block: B:70:0x0272  */
    /* JADX WARN: Code duplicated, block: B:72:0x0282  */
    /* JADX WARN: Code duplicated, block: B:74:0x0294  */
    /* JADX WARN: Code duplicated, block: B:83:0x0307  */
    /* JADX WARN: Code duplicated, block: B:86:0x031f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0322  */
    /* JADX WARN: Code duplicated, block: B:90:0x0326  */
    /* JADX WARN: Code duplicated, block: B:93:0x0353  */
    /* JADX WARN: Code duplicated, block: B:95:0x036f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0389  */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x0490, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x0053, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x016c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0322, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x0353, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x0389, please report this as an issue */
    public 1Jx render(2Gk r59) {
        boolean z;
        boolean z2;
        C4314MKl c4314MKl;
        boolean z3;
        boolean z4;
        1PX r33;
        1PX r32;
        boolean z5;
        int i;
        int i2;
        C5711MuJ c5711MuJ;
        boolean z6;
        int i3;
        boolean z7;
        Drawable drawableA07;
        1QY r1;
        20X r7;
        int i4;
        long j;
        1Rt r24;
        ArrayList arrayListA0z;
        FbUserSession fbUserSession;
        5nA r15;
        5nA r20;
        boolean z8;
        boolean z9;
        2ZX r22;
        1Rt r5;
        1Rt r4;
        boolean z10;
        boolean z11;
        1Rt r2;
        1Rt r14;
        1Rt r3;
        1Rt r6;
        5nA r8;
        boolean z12;
        boolean z13;
        boolean z14;
        5nA r9;
        5nA r18;
        1Rt r10;
        csz.A0q(r59, 0);
        18v r35 = 18v.A00(98841);
        boolean z15 = this.A05;
        if (z15) {
            z = this.A06 ? false : true;
        }
        if (!z15) {
            z2 = this.A06;
        }
        int iA00 = 2ZT.A00(r59, 2132344936);
        hVi hvi = this.A03;
        int iA01 = 2ZT.A00(r59, hvi.A0i.sendGlyph);
        Integer num = this.A0A;
        int i5 = 255;
        try {
            if (z2) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    c4314MKl = new C4314MKl();
                    c4314MKl.A01 = iIntValue;
                    c4314MKl.A00 = 255;
                    c4314MKl.A02 = iA00;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                z3 = this.A06;
                if (!z3) {
                    z4 = hvi.A11 ? false : true;
                }
                r59.A09(1002071720, 0);
                1PX r11 = this.A01;
                boolean z16 = this.A0C;
                r33 = A03(r59, r11, C6608NOf.A01(142), z16, z4);
                r59.A07();
                r59.A09(1002071721, 0);
                r32 = A03(r59, r11, C6608NOf.A01(143), z16, z4);
                r59.A07();
                r59.A09(1002071722, 0);
                z5 = hvi.A0n;
                Boolean boolValueOf = Boolean.valueOf(z5);
                i = hvi.A0P;
                Integer numValueOf = Integer.valueOf(i);
                i2 = hvi.A0X;
                c5711MuJ = (C5711MuJ) C6569NMr.A02(r59, this, new Object[]{boolValueOf, numValueOf, Integer.valueOf(i2), Integer.valueOf(hvi.A0Q)}, 159);
                r59.A07();
                r59.A09(1002071723, 0);
                if (!this.A05 || this.A06 || this.A03.A11) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                2Vw.A00(r59, new C6524NKy(4, c5711MuJ, this, z4), new Object[]{c5711MuJ, Boolean.valueOf(z6), r11, Boolean.valueOf(z4)});
                r59.A07();
                r59.A09(1002071724, 0);
                Integer numValueOf2 = Integer.valueOf(c4314MKl.A01);
                i3 = c4314MKl.A00;
                Integer numValueOf3 = Integer.valueOf(i3);
                z7 = hvi.A0o;
                drawableA07 = Fv6.A07(r59, C6569NMr.A03(c4314MKl, this, 158), new Object[]{numValueOf2, numValueOf3, Boolean.valueOf(z7), Integer.valueOf(hvi.A0V)});
                r59.A09(1002071725, 0);
                if (z5) {
                    5nA r12 = this.A07;
                    Interpolator interpolator = 1QY.A00;
                    61W r13 = 2ae.A05;
                    r1 = 1QY.A01(new 1QY[]{A04(r12, "qs_reply_send_capsule_glyph", new 61W[]{r13, 2ae.A02}, z3), A04(r12, "qs_reply_send_capsule_fill", new 61W[]{r13}, z3)});
                } else {
                    r1 = null;
                }
                2mc.A00(r59, r1);
                r59.A07();
                if (drawableA07 == null) {
                    1zx r16 = (1zx) r35.get();
                    FbUserSession fbUserSession2 = this.A00;
                    if (z) {
                        z13 = this.A04;
                    }
                    int iFZA = this.A09.A03.FZA(0Rv.A0M);
                    int i6 = hvi.A0Y;
                    z14 = !z7;
                    r9 = this.A02;
                    r18 = null;
                    if (this.A04) {
                        r18 = r9;
                    }
                    boolean zA1Z = ANS.A1Z(r16, fbUserSession2);
                    Drawable drawableA0G = 2ZT.A0G(r59, Integer.valueOf(r16.A05(1i4.A6B, A0E)));
                    20X r17 = 1Rt.A02;
                    r10 = 20Y.A0S(2H1.A0M(r17.A00(2QL.A0Q(r17, (1S9) null, ANR.A0i(), (Float) null, (Float) null)), ANT.A0U(i6)), "quicksnap_reply_send_button_legacy");
                    if (z14) {
                        r10 = 20Y.A02(5wl.A00(Fv3.A05(r59)), r10);
                    }
                    return new B50(drawableA0G, (ImageView.ScaleType) null, fbUserSession2, (5nA) null, r18, r10, (CharSequence) null, (Runnable) null, (Function1) null, iFZA, -5196872, Fv4.A02(r59, ANR.A01(2QH.A05)), z13, false, false, false, false, false, false, false, zA1Z);
                }
                r7 = 1Rt.A02;
                1Rt r19 = Fv3.A0W(2QL.A0Q(r7, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), i2 + i);
                i4 = hvi.A0Z;
                j = ((long) i4) | 9221401712017801216L;
                r24 = 2H1.A09(r19, j);
                if (this.A0B) {
                    r24 = r24.A00(2QL.A0B(2QL.A06(r7), 1S9.A06(9221401712017801216L)));
                }
                arrayListA0z = 001.A0z();
                if (c5711MuJ != null) {
                    r22 = 2ZX.A02;
                    1Rt r21 = 2QL.A06(r7);
                    int i7 = hvi.A0W;
                    long j2 = ((long) i) | 9221401712017801216L;
                    long j3 = ((long) i2) | 9221401712017801216L;
                    r14 = 20Y.A0b(20Y.A02(drawableA07, Fv4.A0R(2H1.A0E(2QL.A0I(r21, Fv4.A0d((i4 - i7) / 2), 1S9.A06(j2)), j3), i7)), false);
                    if (z15 || z3) {
                        r14 = r14.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_fill"));
                        if (z3) {
                            r14 = r14.A00(20Y.A0E(20Y.A0C(r7, 0.0f), A0D));
                        }
                    }
                    if (z6) {
                        r14 = r14.A00(5H5.A00(r33, r7));
                    }
                    arrayListA0z.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    1zx r37 = (1zx) r35.get();
                    1PX r110 = c5711MuJ.A02;
                    int iA06 = 1xk.A06(c4314MKl.A02, i3);
                    r3 = 5H5.A05(r110, 2H1.A09(2H1.A0E(2QL.A0I(2QL.A06(r7), 1S9.A06(9221401712017801216L), 1S9.A06(j2)), j3), j));
                    if (hvi.A11 || z15 || z3 || !this.A04) {
                        r6 = 20Y.A0b(r3, false);
                        if (z15 || z3) {
                            r6 = r6.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_glyph"));
                            if (z3) {
                                r6 = r6.A00(2Jv.A01(20Y.A0D(20Y.A0E(20Y.A0C(r7, 0.0f), 0.2f), 120.0f)));
                            }
                        }
                    } else {
                        r6 = 2Jv.A01(L8W.A00(r3, this, 47));
                    }
                    if (z6) {
                        r6 = r6.A00(5H5.A00(r33, r7));
                    }
                    ArrayList arrayListA0z2 = 001.A0z();
                    fbUserSession = this.A00;
                    r8 = this.A02;
                    r20 = r8;
                    z8 = this.A04;
                    if (!z8) {
                        r8 = null;
                    }
                    if (z) {
                        z12 = z8;
                    }
                    arrayListA0z2.add(A05(fbUserSession, r37, r8, r59, iA06, 0, z12));
                    arrayListA0z.add(new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                } else {
                    1zx r23 = (1zx) r35.get();
                    fbUserSession = this.A00;
                    5nA r25 = this.A02;
                    r15 = r25;
                    r20 = r25;
                    z8 = this.A04;
                    if (!z8) {
                        r15 = null;
                    }
                    int i8 = c4314MKl.A02;
                    if (z) {
                        z9 = z8;
                    }
                    int i9 = hvi.A0W;
                    csz.A0q(r23, 1);
                    csz.A0q(fbUserSession, 2);
                    csz.A0e(r33);
                    2JS r42 = 2JS.A04;
                    2JR r43 = 2JR.A03;
                    r22 = 2ZX.A02;
                    r5 = 20Y.A02(drawableA07, 20Y.A0b(Fv4.A0R(Fv3.A0W(2QL.A0I(2QL.A06(r7), 1S9.A06(9221401712017801216L), Fv4.A0d(i)), i2), i9), false));
                    if (!z9) {
                        r5 = r5.A00(5H5.A00(r33, r7));
                    }
                    ArrayList arrayListA0z3 = 001.A0z();
                    arrayListA0z3.add(A05(fbUserSession, r23, r15, r59, i8, i, z9));
                    arrayListA0z.add(new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, r43, (5tT) null, (String) null, arrayListA0z3, false));
                }
                if (z6) {
                    2JS r52 = 2JS.A04;
                    2JR r53 = 2JR.A05;
                    r4 = 5H5.A00(r32, 2QL.A0E(2QL.A0U(r7, r22), 1S9.A06(9221401712017801216L)));
                    if (c5711MuJ != null) {
                        r4 = r4.A00(5H5.A05(c5711MuJ.A01, r7));
                    }
                    1Rt r47 = 20Y.A0b(r4, false);
                    ArrayList arrayListA0z4 = 001.A0z();
                    1zx r26 = (1zx) r35.get();
                    if (z) {
                        z10 = z8;
                    }
                    int iFZA2 = this.A09.A03.FZA(0Rv.A0M);
                    int iA02 = 2ZT.A00(r59, z5 ? 2132345466 : 2132345468);
                    int i10 = hvi.A0Y;
                    z11 = !z7;
                    5nA r30 = z8 ? r20 : null;
                    boolean zA1Z2 = ANS.A1Z(r26, fbUserSession);
                    Drawable drawableA0G2 = 2ZT.A0G(r59, Integer.valueOf(r26.A05(1i4.A6B, A0E)));
                    r2 = 2H1.A0M(r7.A00(2QL.A0Q(r7, (1S9) null, ANR.A0i(), (Float) null, (Float) null)), ANT.A0U(i10));
                    if (z11) {
                        r2 = 20Y.A02(5wl.A00(Fv3.A05(r59)), r2);
                    }
                    arrayListA0z4.add(new B50(drawableA0G2, (ImageView.ScaleType) null, fbUserSession, (5nA) null, r30, r2, (CharSequence) null, (Runnable) null, (Function1) null, iFZA2, iA02, Fv4.A02(r59, ANR.A01(2QH.A05)), z10, false, false, false, false, false, false, false, zA1Z2));
                    arrayListA0z.add(new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z4, false));
                }
                return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            i5 = 77;
            1PX r111 = this.A01;
            boolean z17 = this.A0C;
            r33 = A03(r59, r111, C6608NOf.A01(142), z17, z4);
            r59.A07();
            r59.A09(1002071721, 0);
            r32 = A03(r59, r111, C6608NOf.A01(143), z17, z4);
            r59.A07();
            r59.A09(1002071722, 0);
            z5 = hvi.A0n;
            Boolean boolValueOf2 = Boolean.valueOf(z5);
            i = hvi.A0P;
            Integer numValueOf4 = Integer.valueOf(i);
            i2 = hvi.A0X;
            c5711MuJ = (C5711MuJ) C6569NMr.A02(r59, this, new Object[]{boolValueOf2, numValueOf4, Integer.valueOf(i2), Integer.valueOf(hvi.A0Q)}, 159);
            r59.A07();
            r59.A09(1002071723, 0);
            if (this.A05) {
                z6 = false;
            } else {
                z6 = false;
            }
            2Vw.A00(r59, new C6524NKy(4, c5711MuJ, this, z4), new Object[]{c5711MuJ, Boolean.valueOf(z6), r111, Boolean.valueOf(z4)});
            r59.A07();
            r59.A09(1002071724, 0);
            Integer numValueOf5 = Integer.valueOf(c4314MKl.A01);
            i3 = c4314MKl.A00;
            Integer numValueOf6 = Integer.valueOf(i3);
            z7 = hvi.A0o;
            drawableA07 = Fv6.A07(r59, C6569NMr.A03(c4314MKl, this, 158), new Object[]{numValueOf5, numValueOf6, Boolean.valueOf(z7), Integer.valueOf(hvi.A0V)});
            r59.A09(1002071725, 0);
            if (z5) {
                5nA r112 = this.A07;
                Interpolator interpolator2 = 1QY.A00;
                61W r113 = 2ae.A05;
                r1 = 1QY.A01(new 1QY[]{A04(r112, "qs_reply_send_capsule_glyph", new 61W[]{r113, 2ae.A02}, z3), A04(r112, "qs_reply_send_capsule_fill", new 61W[]{r113}, z3)});
            } else {
                r1 = null;
            }
            2mc.A00(r59, r1);
            r59.A07();
            if (drawableA07 == null) {
                1zx r114 = (1zx) r35.get();
                FbUserSession fbUserSession3 = this.A00;
                if (z) {
                    if (this.A04) {
                    }
                }
                int iFZA3 = this.A09.A03.FZA(0Rv.A0M);
                int i11 = hvi.A0Y;
                z14 = !z7;
                r9 = this.A02;
                r18 = null;
                if (this.A04) {
                    r18 = r9;
                }
                boolean zA1Z3 = ANS.A1Z(r114, fbUserSession3);
                Drawable drawableA0G3 = 2ZT.A0G(r59, Integer.valueOf(r114.A05(1i4.A6B, A0E)));
                20X r115 = 1Rt.A02;
                r10 = 20Y.A0S(2H1.A0M(r115.A00(2QL.A0Q(r115, (1S9) null, ANR.A0i(), (Float) null, (Float) null)), ANT.A0U(i11)), "quicksnap_reply_send_button_legacy");
                if (z14) {
                    r10 = 20Y.A02(5wl.A00(Fv3.A05(r59)), r10);
                }
                return new B50(drawableA0G3, (ImageView.ScaleType) null, fbUserSession3, (5nA) null, r18, r10, (CharSequence) null, (Runnable) null, (Function1) null, iFZA3, -5196872, Fv4.A02(r59, ANR.A01(2QH.A05)), z13, false, false, false, false, false, false, false, zA1Z3);
            }
            r7 = 1Rt.A02;
            1Rt r116 = Fv3.A0W(2QL.A0Q(r7, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), i2 + i);
            i4 = hvi.A0Z;
            j = ((long) i4) | 9221401712017801216L;
            r24 = 2H1.A09(r116, j);
            if (this.A0B) {
                r24 = r24.A00(2QL.A0B(2QL.A06(r7), 1S9.A06(9221401712017801216L)));
            }
            arrayListA0z = 001.A0z();
            if (c5711MuJ != null) {
                r22 = 2ZX.A02;
                1Rt r27 = 2QL.A06(r7);
                int i12 = hvi.A0W;
                long j4 = ((long) i) | 9221401712017801216L;
                long j5 = ((long) i2) | 9221401712017801216L;
                r14 = 20Y.A0b(20Y.A02(drawableA07, Fv4.A0R(2H1.A0E(2QL.A0I(r27, Fv4.A0d((i4 - i12) / 2), 1S9.A06(j4)), j5), i12)), false);
                if (z15) {
                    r14 = r14.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_fill"));
                    if (z3) {
                        r14 = r14.A00(20Y.A0E(20Y.A0C(r7, 0.0f), A0D));
                    }
                } else {
                    r14 = r14.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_fill"));
                    if (z3) {
                        r14 = r14.A00(20Y.A0E(20Y.A0C(r7, 0.0f), A0D));
                    }
                }
                if (z6) {
                    r14 = r14.A00(5H5.A00(r33, r7));
                }
                arrayListA0z.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                1zx r38 = (1zx) r35.get();
                1PX r117 = c5711MuJ.A02;
                int iA07 = 1xk.A06(c4314MKl.A02, i3);
                r3 = 5H5.A05(r117, 2H1.A09(2H1.A0E(2QL.A0I(2QL.A06(r7), 1S9.A06(9221401712017801216L), 1S9.A06(j4)), j5), j));
                if (hvi.A11) {
                    r6 = 20Y.A0b(r3, false);
                    if (z15) {
                        r6 = r6.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_glyph"));
                        if (z3) {
                            r6 = r6.A00(2Jv.A01(20Y.A0D(20Y.A0E(20Y.A0C(r7, 0.0f), 0.2f), 120.0f)));
                        }
                    } else {
                        r6 = r6.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_glyph"));
                        if (z3) {
                            r6 = r6.A00(2Jv.A01(20Y.A0D(20Y.A0E(20Y.A0C(r7, 0.0f), 0.2f), 120.0f)));
                        }
                    }
                } else {
                    r6 = 20Y.A0b(r3, false);
                    if (z15) {
                        r6 = r6.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_glyph"));
                        if (z3) {
                            r6 = r6.A00(2Jv.A01(20Y.A0D(20Y.A0E(20Y.A0C(r7, 0.0f), 0.2f), 120.0f)));
                        }
                    } else {
                        r6 = r6.A00(4bK.A02(r59.A0D, r7, "qs_reply_send_capsule_glyph"));
                        if (z3) {
                            r6 = r6.A00(2Jv.A01(20Y.A0D(20Y.A0E(20Y.A0C(r7, 0.0f), 0.2f), 120.0f)));
                        }
                    }
                }
                if (z6) {
                    r6 = r6.A00(5H5.A00(r33, r7));
                }
                ArrayList arrayListA0z5 = 001.A0z();
                fbUserSession = this.A00;
                r8 = this.A02;
                r20 = r8;
                z8 = this.A04;
                if (!z8) {
                    r8 = null;
                }
                if (z) {
                    if (z8) {
                    }
                }
                arrayListA0z5.add(A05(fbUserSession, r38, r8, r59, iA07, 0, z12));
                arrayListA0z.add(new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            } else {
                1zx r28 = (1zx) r35.get();
                fbUserSession = this.A00;
                5nA r29 = this.A02;
                r15 = r29;
                r20 = r29;
                z8 = this.A04;
                if (!z8) {
                    r15 = null;
                }
                int i13 = c4314MKl.A02;
                if (z) {
                    if (z8) {
                    }
                }
                int i14 = hvi.A0W;
                csz.A0q(r28, 1);
                csz.A0q(fbUserSession, 2);
                csz.A0e(r33);
                2JS r44 = 2JS.A04;
                2JR r45 = 2JR.A03;
                r22 = 2ZX.A02;
                r5 = 20Y.A02(drawableA07, 20Y.A0b(Fv4.A0R(Fv3.A0W(2QL.A0I(2QL.A06(r7), 1S9.A06(9221401712017801216L), Fv4.A0d(i)), i2), i14), false));
                if (!z9) {
                    r5 = r5.A00(5H5.A00(r33, r7));
                }
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(A05(fbUserSession, r28, r15, r59, i13, i, z9));
                arrayListA0z.add(new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r44, r45, (5tT) null, (String) null, arrayListA0z6, false));
            }
            if (z6) {
                2JS r54 = 2JS.A04;
                2JR r55 = 2JR.A05;
                r4 = 5H5.A00(r32, 2QL.A0E(2QL.A0U(r7, r22), 1S9.A06(9221401712017801216L)));
                if (c5711MuJ != null) {
                    r4 = r4.A00(5H5.A05(c5711MuJ.A01, r7));
                }
                1Rt r48 = 20Y.A0b(r4, false);
                ArrayList arrayListA0z7 = 001.A0z();
                1zx r210 = (1zx) r35.get();
                if (z) {
                    if (z8) {
                    }
                }
                int iFZA4 = this.A09.A03.FZA(0Rv.A0M);
                int iA03 = 2ZT.A00(r59, z5 ? 2132345466 : 2132345468);
                int i15 = hvi.A0Y;
                z11 = !z7;
                if (z8) {
                }
                boolean zA1Z4 = ANS.A1Z(r210, fbUserSession);
                Drawable drawableA0G4 = 2ZT.A0G(r59, Integer.valueOf(r210.A05(1i4.A6B, A0E)));
                r2 = 2H1.A0M(r7.A00(2QL.A0Q(r7, (1S9) null, ANR.A0i(), (Float) null, (Float) null)), ANT.A0U(i15));
                if (z11) {
                    r2 = 20Y.A02(5wl.A00(Fv3.A05(r59)), r2);
                }
                arrayListA0z7.add(new B50(drawableA0G4, (ImageView.ScaleType) null, fbUserSession, (5nA) null, r30, r2, (CharSequence) null, (Runnable) null, (Function1) null, iFZA4, iA03, Fv4.A02(r59, ANR.A01(2QH.A05)), z10, false, false, false, false, false, false, false, zA1Z4));
                arrayListA0z.add(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z7, false));
            }
            return new 2JV(r24, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r59.A07();
            throw th;
        }
        c4314MKl = new C4314MKl();
        c4314MKl.A01 = iA00;
        c4314MKl.A00 = i5;
        c4314MKl.A02 = iA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        z3 = this.A06;
        if (!z3) {
            if (hvi.A11) {
            }
        }
        r59.A09(1002071720, 0);
    }
}
