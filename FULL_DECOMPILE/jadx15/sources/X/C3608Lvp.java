package X;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lvp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3608Lvp extends 1NX {
    public static final long A04;
    public static final long A05;
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public N6J A02;
    public java.util.Map A03;

    static {
        long jA09 = 2J6.A09();
        A04 = jA09;
        A05 = jA09;
    }

    public static final 9A6 A03(65P r5, boolean z) {
        9A6 r4 = 9A6.A00();
        if (z) {
            r4.setShape(1);
        } else {
            r4.setCornerRadius(r5.Fzs(A04));
        }
        AbstractC5346Mmq.A0O(r4, r5, MGY.A3N);
        r4.setStroke(r5.Fzs(2J6.A0d(1)), AbstractC5346Mmq.A06(r5, MGY.A28, null));
        return r4;
    }

    private final 2IP A04(65P r32, String str, boolean z) {
        2JV r9;
        20X r1 = 1Rt.A02;
        1Rt r21 = 2QL.A0Q(r1, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        if (str == null) {
            r9 = new 2JV(20Y.A02(A03(r32, z), Fv8.A0P(r1, 56.0f)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
        } else {
            8f6 r2 = z ? 8f6.A06 : 8f6.A00(r32.Fzs(A04));
            8f2 r10 = AbstractC1601L6u.A0J(r32);
            r10.A28("CompactEntityComponent");
            r10.A0f(56.0f);
            r10.A0S(56.0f);
            2Qr r11 = AbstractC1602L6v.A0T();
            r11.A0M = r2;
            r11.A0K = new 4u6(1.0f, 0.0f, AbstractC5346Mmq.A06(r32, MGY.A28, null), true);
            r11.A06(A03(r32, z));
            ANS.A1A(r10, r11);
            Fv4.A1B(r10, str, this.A03);
            r9 = Fv5.A0C(r10);
        }
        arrayListA0z.add(r9);
        return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final C3489Ltt A05(MGY mgy, MGV mgv, String str, int i) {
        if (str == null) {
            return null;
        }
        return new C3489Ltt(TextUtils.TruncateAt.END, null, null, 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, i, 0, 0, false, false, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:41:0x015a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0160  */
    /* JADX WARN: Code duplicated, block: B:46:0x017e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0195  */
    /* JADX WARN: Code duplicated, block: B:66:0x025e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0262  */
    /* JADX WARN: Code duplicated, block: B:68:0x0266  */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    public 1Jx render(2Gk r70) throws 0Up {
        int i;
        1Rt r10;
        1Rt r9;
        1Rt r19;
        int i2;
        C6568NMq c6568NMqA01;
        C1704LAu c1704LAu;
        MGY mgy;
        MGV mgv;
        csz.A0q(r70, 0);
        r70.A09(-183836830, 0);
        try {
            C6564NMm c6564NMmA05 = C6564NMm.A05(115);
            Object[] objArr = 1OA.A00;
            2Vu r21 = ANR.A0U(r70, c6564NMmA05, objArr);
            N6J n6j = this.A02;
            String str = n6j.A06;
            if (str != null) {
                i = str.length() == 0 ? 2 : 1;
            }
            String str2 = n6j.A04;
            if (str2 != null) {
                r9 = 1Rt.A02;
                r10 = 20Y.A0T(r9, new NON(this, r70, str2, 17));
                r19 = 20Y.A0T(r9, new C6603NOa(r21, r70, this, str2, 6));
            } else {
                r10 = 1Rt.A02;
                r9 = r10;
                r19 = r10;
            }
            r70.A09(-183836829, 0);
            2Vu r18 = ANR.A0U(r70, C6563NMl.A03(this, 154), objArr);
            1Rt r4 = this.A00;
            Float fA0d = 7Bs.A0d();
            1Rt r5 = Fv3.A0U(AbstractC1603L6w.A0J(2QL.A0Q(r4, (1S9) null, (Float) null, fA0d, (Float) null), 2J6.A09()).A00(r10));
            String str3 = n6j.A07;
            1Rt r51 = 2Jv.A07(r5, str3);
            2JS r56 = 2JS.A07;
            2JR r57 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            Uri uri = n6j.A01;
            String string = uri != null ? uri.toString() : null;
            int iIntValue = this.A02.A03.intValue();
            if (iIntValue != 2) {
                arrayListA0z.add(iIntValue != 0 ? A04(r70, string, false) : A04(r70, string, true));
            }
            1Rt r59 = Fv6.A0L(2QL.A0Q(r9, (1S9) null, fA0d, (Float) null, (Float) null), A05);
            ArrayList arrayListA0z2 = 001.A0z();
            InterfaceC6686NRg interfaceC6686NRg = n6j.A02;
            boolean z = interfaceC6686NRg instanceof N5K;
            2JS r45 = 2JS.A04;
            ArrayList arrayListA0z3 = 001.A0z();
            MGV mgv2 = z ? MGV.A0f : MGV.A1l;
            MGY mgy2 = MGY.A2d;
            1QN r26 = 1QN.A07;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            1RT r28 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z3.add(new C3489Ltt(truncateAt, null, null, r26, null, r28, mgy2, mgv2, gqK, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            if (n6j.A08) {
                AbstractC1601L6u.A1R(Fv6.A0V(Fv5.A0W(r9, 2J6.A0G()), 2J6.A08()), 7HS.A2P, AbstractC5346Mmq.A0N(r70, MGY.A3h, null), arrayListA0z3);
            }
            if (interfaceC6686NRg != null) {
                boolean z2 = interfaceC6686NRg instanceof N5J;
                if (z2) {
                    i2 = 2132029196;
                    if (4HX.A1X(r18)) {
                        i2 = 2132029197;
                    }
                } else if (interfaceC6686NRg instanceof N5I) {
                    i2 = 2132029198;
                    if (4HX.A1X(r18)) {
                        i2 = 2132029200;
                    }
                } else {
                    if (!z) {
                        throw 18k.A1A();
                    }
                    i2 = 2132029199;
                }
                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(0SF.A0b(" · ", 2ZT.A0I(r70, i2)));
                if (z2) {
                    c6568NMqA01 = C6568NMq.A01(r18, this, 14);
                } else if (interfaceC6686NRg instanceof N5I) {
                    if (4HX.A1X(r18)) {
                        c1704LAu = null;
                    } else {
                        c6568NMqA01 = C6568NMq.A01(r18, this, 15);
                    }
                    Object objA0J = AbstractC1600L6t.A0J(!z ? 1 : 0);
                    if (z2) {
                        if (4HX.A1X(r18)) {
                            mgy = MGY.A2p;
                        } else {
                            mgy = MGY.A1x;
                        }
                    } else {
                        if (!(interfaceC6686NRg instanceof N5I) && !z) {
                            throw 18k.A1A();
                        }
                        mgy = MGY.A1x;
                    }
                    Object foregroundColorSpan = new ForegroundColorSpan(AbstractC5346Mmq.A06(r70, mgy, null));
                    spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r70, MGY.A2p, null)), 0, 3, 33);
                    if (c1704LAu != null) {
                        spannableStringBuilderA0A.setSpan(c1704LAu, 3, spannableStringBuilderA0A.length(), 33);
                    }
                    spannableStringBuilderA0A.setSpan(objA0J, 3, spannableStringBuilderA0A.length(), 33);
                    spannableStringBuilderA0A.setSpan(foregroundColorSpan, 3, spannableStringBuilderA0A.length(), 33);
                    if (z) {
                        mgv = MGV.A0f;
                    } else {
                        mgv = MGV.A1l;
                    }
                    arrayListA0z3.add(new C3489Ltt(null, null, null, r26, null, r28, mgy2, mgv, gqK, spannableStringBuilderA0A, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                } else {
                    if (!z) {
                        throw 18k.A1A();
                    }
                    c6568NMqA01 = C6568NMq.A01(r70, this, 16);
                }
                c1704LAu = new C1704LAu();
                c1704LAu.A00 = c6568NMqA01;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objA0J2 = AbstractC1600L6t.A0J(!z ? 1 : 0);
                if (z2) {
                    if (4HX.A1X(r18)) {
                        mgy = MGY.A2p;
                    } else {
                        mgy = MGY.A1x;
                    }
                } else {
                    if (!(interfaceC6686NRg instanceof N5I)) {
                        throw 18k.A1A();
                    }
                    mgy = MGY.A1x;
                }
                Object foregroundColorSpan2 = new ForegroundColorSpan(AbstractC5346Mmq.A06(r70, mgy, null));
                spannableStringBuilderA0A.setSpan(new ForegroundColorSpan(AbstractC5346Mmq.A06(r70, MGY.A2p, null)), 0, 3, 33);
                if (c1704LAu != null) {
                    spannableStringBuilderA0A.setSpan(c1704LAu, 3, spannableStringBuilderA0A.length(), 33);
                }
                spannableStringBuilderA0A.setSpan(objA0J2, 3, spannableStringBuilderA0A.length(), 33);
                spannableStringBuilderA0A.setSpan(foregroundColorSpan2, 3, spannableStringBuilderA0A.length(), 33);
                if (z) {
                    mgv = MGV.A0f;
                } else {
                    mgv = MGV.A1l;
                }
                arrayListA0z3.add(new C3489Ltt(null, null, null, r26, null, r28, mgy2, mgv, gqK, spannableStringBuilderA0A, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            arrayListA0z2.add(new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r45, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            String str4 = n6j.A05;
            if (csz.areEqual(r21.getValue(), false)) {
                i = Integer.MAX_VALUE;
            }
            1Rt r6 = null;
            if (csz.A1A(r21.getValue())) {
                r6 = r19;
            }
            if (str4 != null) {
                1Rt r7 = Fv8.A0X(r9, 8fz.A03, new C5920Mxh(r21), new Object[]{str4}, C6564NMm.A05(113)).A00(r6);
                2Ib r3 = 2IW.A00(r70.A0D);
                C3489Ltt c3489LttA05 = A05(MGY.A2p, MGV.A0D, str4, i);
                if (c3489LttA05 == null) {
                    throw 001.A0P();
                }
                arrayListA0z2.add(Fv7.A0c(c3489LttA05, r7, r3));
            }
            C3489Ltt c3489LttA06 = A05(MGY.A2p, MGV.A0D, str, 1);
            if (c3489LttA06 != null) {
                arrayListA0z2.add(c3489LttA06);
            }
            arrayListA0z.add(new 2IP(r59, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r56, r57, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r70.A07();
            throw th;
        }
    }
}
