package X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import dalvik.annotation.optimization.NeverInline;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mmq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5346Mmq {
    public static final float A00(65P r0, MGT mgt) {
        csz.A0n(r0);
        csz.A0o(mgt);
        return AbstractC5253Mkf.A01(r0).Aal(mgt);
    }

    public static final float A01(65P r1, MCQ mcq) {
        csz.A0n(r1);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r1);
        return C5205Mjh.A00(ns1A00).FHp(mcq, ns1A00.DwR());
    }

    public static final float A02(65P r0, MGW mgw) {
        csz.A0n(r0);
        csz.A0o(mgw);
        return AbstractC5253Mkf.A01(r0).FuR(mgw);
    }

    public static final float A03(65P r0, MGX mgx) {
        csz.A0n(r0);
        return AbstractC5253Mkf.A01(r0).FvB(mgx);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final int A04(65P r7, MEJ mej, MGY mgy) throws 0Up {
        boolean zA1Q = 18m.A1Q(r7, mgy);
        csz.A0q(mej, 2);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r7);
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1A00);
        int iOrdinal = mej.ordinal();
        boolean zDwR = true;
        if (iOrdinal != 0) {
            if (iOrdinal == zA1Q) {
                zDwR = false;
            } else {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                zDwR = ns1A00.DwR();
            }
        }
        return interfaceC7005NbaA00.AYS(mgy, zDwR);
    }

    public static int A05(65P r1, MGY mgy) {
        return A06(r1, mgy, null);
    }

    @NeverInline
    public static final int A06(65P r1, MGY mgy, String str) {
        InterfaceC7005Nba interfaceC7005NbaA00;
        csz.A0n(r1);
        csz.A0o(mgy);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r1);
        if (str == null || (interfaceC7005NbaA00 = BCh.A00(str)) == null) {
            interfaceC7005NbaA00 = C5205Mjh.A00(ns1A00);
        }
        return interfaceC7005NbaA00.AYS(mgy, ns1A00.DwR());
    }

    public static long A07(65P r0, MGT mgt) {
        return Double.doubleToRawLongBits(A00(r0, mgt));
    }

    public static long A08(65P r0, MGW mgw) {
        return Double.doubleToRawLongBits(A02(r0, mgw));
    }

    public static long A09(65P r0, MGX mgx) {
        return Double.doubleToRawLongBits(A03(r0, mgx));
    }

    public static PorterDuffColorFilter A0A(65P r1, MGY mgy) {
        return new PorterDuffColorFilter(A06(r1, mgy, null), PorterDuff.Mode.SRC_IN);
    }

    public static final Drawable A0B(65P r0, int i) {
        csz.A0n(r0);
        Drawable drawable = Fv3.A05(r0).getDrawable(i);
        if (drawable != null) {
            return drawable;
        }
        throw 001.A0Q(0SF.A0V("Unable to find the drawable for icon ", i));
    }

    public static Drawable A0C(65P r1, 7HS r2) {
        csz.A0n(r1);
        csz.A0o(r2);
        return A0E(r1, r2, null);
    }

    public static final Drawable A0D(65P r1, 7HS r2, MGY mgy) {
        csz.A0n(r1);
        csz.A0o(r2);
        return A0E(r1, r2, mgy != null ? A0N(r1, mgy, null) : null);
    }

    public static final Drawable A0E(65P r4, 7HS r5, Integer num) {
        boolean zA1S = 18m.A1S(r4, r5);
        Object objA0L = r4.BMg().A0L(7HR.class);
        if (objA0L == null) {
            throw 001.A0P();
        }
        NTI nti = ((7HR) objA0L).A01;
        boolean zA1Z = AbstractC1603L6w.A1Z(Fv3.A05(r4), zA1S ? 1 : 0);
        Drawable drawableA0B = A0B(r4, nti.BuO(r5));
        if (num != null) {
            drawableA0B = drawableA0B.mutate();
            csz.A0a(drawableA0B);
            AbstractC1602L6v.A1A(drawableA0B, num.intValue());
        }
        if (!zA1Z || !r5.shouldMirrorInRtl) {
            return drawableA0B;
        }
        Drawable drawableMutate = drawableA0B.mutate();
        csz.A0a(drawableMutate);
        drawableMutate.setAutoMirrored(zA1S);
        drawableMutate.setLayoutDirection(zA1S ? 1 : 0);
        return drawableMutate;
    }

    public static final 2RE A0F(65P r0, MGV mgv) {
        csz.A0n(r0);
        csz.A0o(mgv);
        return AbstractC5253Mkf.A01(r0).G1M(mgv);
    }

    public static 8vz A0G(65P r0, 7HS r1, Integer num) {
        Drawable drawableA0E = A0E(r0, r1, num);
        8f4 r2 = 8f3.A04;
        csz.A0n(drawableA0E);
        return new 8vz(drawableA0E);
    }

    public static 1Rt A0H(65P r0, 1Rt r1, MGY mgy, String str) {
        return 20Y.A0G(r1, A06(r0, mgy, str));
    }

    public static 1Rt A0I(65P r1, 1Rt r2, MGW mgw) {
        return 2H1.A0E(r2, Double.doubleToRawLongBits(A02(r1, mgw)));
    }

    public static 1Rt A0J(65P r1, 1Rt r2, MGW mgw) {
        return 2H1.A09(r2, Double.doubleToRawLongBits(A02(r1, mgw)));
    }

    public static 1S9 A0K(65P r1, MGX mgx) {
        return new 1S9(Double.doubleToRawLongBits(A03(r1, mgx)));
    }

    public static M90 A0L(65P r11) {
        if (A0P(r11, MGU.A0W)) {
            return null;
        }
        int iA06 = A06(r11, MGY.A2p, null);
        int iA07 = A06(r11, MGY.A1M, null);
        M90 m90 = new M90();
        m90.A03 = iA06;
        m90.A04 = iA07;
        m90.A05 = 1000L;
        m90.A07 = true;
        m90.A00 = 0.5f;
        m90.A02 = 20.0f;
        m90.A01 = 0.1f;
        m90.A06 = 300L;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m90;
    }

    public static Integer A0M(65P r1) {
        return A0P(r1, MGU.A1C) ? 0Rv.A0C : 0Rv.A01;
    }

    public static Integer A0N(65P r0, MGY mgy, String str) {
        return Integer.valueOf(A06(r0, mgy, str));
    }

    public static void A0O(GradientDrawable gradientDrawable, 65P r2, MGY mgy) {
        gradientDrawable.setColor(A06(r2, mgy, null));
    }

    public static final boolean A0P(65P r0, MGU mgu) {
        csz.A0n(r0);
        return AbstractC5253Mkf.A01(r0).Aqe(mgu);
    }
}
