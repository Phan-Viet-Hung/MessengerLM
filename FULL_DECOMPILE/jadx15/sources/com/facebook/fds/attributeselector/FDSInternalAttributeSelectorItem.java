package com.facebook.fds.attributeselector;

import X.001;
import X.0Rv;
import X.0Up;
import X.18k;
import X.18l;
import X.18m;
import X.195;
import X.1Dr;
import X.1Jx;
import X.1Oi;
import X.1PS;
import X.1PW;
import X.1Rt;
import X.1S9;
import X.1js;
import X.1tf;
import X.20X;
import X.20Y;
import X.2Gk;
import X.2Gp;
import X.2H1;
import X.2J8;
import X.2JR;
import X.2JS;
import X.2JV;
import X.2KU;
import X.2QL;
import X.2Qs;
import X.4MF;
import X.4MH;
import X.5Hc;
import X.5LO;
import X.5tT;
import X.5vf;
import X.65P;
import X.69D;
import X.7Bs;
import X.9BM;
import X.AbstractC1600L6t;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.AbstractC1604L6x;
import X.AbstractC3495Ltz;
import X.AbstractC4474MQz;
import X.AbstractC4861Mcs;
import X.AbstractC4864Mcv;
import X.AbstractC5343Mmn;
import X.BqV;
import X.C1661L9c;
import X.C1836LHj;
import X.C2362Lal;
import X.C2496Ld7;
import X.C5022MfV;
import X.C5087Mgl;
import X.C5208Mjk;
import X.C5621Msr;
import X.C5623Mst;
import X.C6514NKo;
import X.C6569NMr;
import X.Dhg;
import X.EnumC4092MBm;
import X.EnumC4248MHx;
import X.EnumC4250MHz;
import X.Fv3;
import X.Fv5;
import X.Fv6;
import X.Fv7;
import X.Fv8;
import X.HqD;
import X.InterfaceC6752NTz;
import X.MAH;
import X.MAV;
import X.MBE;
import X.MBF;
import X.MM5;
import X.MXY;
import X.NME;
import X.NQK;
import X.QJa;
import X.Sma;
import X.TGq;
import X.ady;
import X.csz;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.text.FDSText;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FDSInternalAttributeSelectorItem extends AbstractC3495Ltz {
    public static final CallerContext CALLER_CONTEXT = CallerContext.A0A("FDSInternalAttributeSelectorItem");
    public static final float DISABLED_ASSET_ALPHA = 0.3f;
    public final String accessibilityName;
    public final NQK content;
    public final String contentDescription;
    public final boolean enabled;
    public final C1836LHj fdsStyle;
    public final boolean isSelected;
    public final int itemPosition;
    public final String label;
    public final boolean labelHidden;
    public final ady leadingIcon;
    public final Function1 onClick;
    public final MBE parentContentType;
    public final MAV shape;
    public final MAH size;
    public final int totalItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FDSInternalAttributeSelectorItem(String str, NQK nqk, MAH mah, ady adyVar, MAV mav, MBE mbe, boolean z, boolean z2, boolean z3, String str2, Function1 function1, int i, int i2, String str3, C1836LHj c1836LHj) {
        super("FDSInternalAttributeSelectorItem");
        HqD.A1P(str, nqk, mah, mav);
        csz.A0i(mbe);
        csz.A0q(str3, 13);
        this.label = str;
        this.content = nqk;
        this.size = mah;
        this.leadingIcon = adyVar;
        this.shape = mav;
        this.parentContentType = mbe;
        this.isSelected = z;
        this.enabled = z2;
        this.labelHidden = z3;
        this.contentDescription = str2;
        this.onClick = function1;
        this.itemPosition = i;
        this.totalItems = i2;
        this.accessibilityName = str3;
        this.fdsStyle = c1836LHj;
    }

    public static final /* synthetic */ String access$getEffectiveContentDescription(FDSInternalAttributeSelectorItem fDSInternalAttributeSelectorItem) {
        String str = fDSInternalAttributeSelectorItem.contentDescription;
        if (str == null) {
            return null;
        }
        return str;
    }

    private final 1Jx buildDisabledDiagonalOverlay(65P r13, Drawable drawable) {
        return new 2JV(20Y.A02(drawable, Fv7.A0W(2QL.A0E(AbstractC1600L6t.A0S(), Fv8.A0o()))), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }

    private final 1Oi createBorder(1PS r4, float f, float f2, 1js r7) {
        9BM r2 = 1Oi.A01(r4);
        2J8 r1 = 2J8.A02;
        r2.A06(r1, f);
        r2.A02(f2);
        r2.A07(r1, Fv5.A01(r7, r4));
        return r2.A01();
    }

    /* JADX INFO: renamed from: createBorder-n9DXHZs, reason: not valid java name */
    private final 1Oi m289createBordern9DXHZs(65P r5, long j, float f, int i) {
        9BM r3 = 1Oi.A01(r5.BMg());
        2J8 r2 = 2J8.A02;
        r3.A08(r2, AbstractC1600L6t.A08(r5.Ctt(), 1, j));
        r3.A02(f);
        r3.A07(r2, i);
        return r3.A01();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 4MH getCornerRadius(NQK nqk) throws 0Up {
        int iOrdinal = this.shape.ordinal();
        if (iOrdinal == 0) {
            return 4MH.A0r;
        }
        if (iOrdinal == 1) {
            return 4MH.A0s;
        }
        throw 18k.A1A();
    }

    private final String getEffectiveContentDescription() {
        String str = this.contentDescription;
        if (str == null) {
            return null;
        }
        return str;
    }

    private final float getHeight(MAH mah, 4MF r3, boolean z) {
        return getSize(mah, r3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final EnumC4092MBm getHighlightType(MBE mbe) throws 0Up {
        int iOrdinal = mbe.ordinal();
        if (iOrdinal == 0) {
            return EnumC4092MBm.NON_MEDIA;
        }
        if (iOrdinal == 2 || iOrdinal == 1) {
            return EnumC4092MBm.HIGH_CONTRAST;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 1js getSelectionRingColor(MBE mbe) throws 0Up {
        int iOrdinal = mbe.ordinal();
        if (iOrdinal == 0) {
            return 1js.A01;
        }
        if (iOrdinal == 2 || iOrdinal == 1) {
            return 1js.A09;
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final float getSize(MAH mah, 4MF r4) throws 0Up {
        5vf r0;
        int iOrdinal = mah.ordinal();
        if (iOrdinal == 0) {
            r0 = 5vf.A06;
        } else if (iOrdinal == 1) {
            r0 = 5vf.A04;
        } else if (iOrdinal == 2) {
            r0 = 5vf.A03;
        } else if (iOrdinal == 3) {
            r0 = 5vf.A02;
        } else {
            if (iOrdinal != 4) {
                throw 18k.A1A();
            }
            r0 = 5vf.A05;
        }
        return r4.A03(r0);
    }

    private final boolean getSupportsLabel() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTalkBackString(65P r5) {
        return AbstractC1604L6x.A0g(this.accessibilityName, Fv5.A0y(r5, Integer.valueOf(this.itemPosition), Integer.valueOf(this.totalItems), 2132023737));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final C2362Lal getTextAndIconColors() throws 0Up {
        1js r2;
        1js r0;
        C2362Lal c2362Lal;
        if (this.enabled) {
            boolean z = this.isSelected;
            int iOrdinal = this.parentContentType.ordinal();
            if (z) {
                if (iOrdinal != 0) {
                    if (iOrdinal == 2) {
                        r0 = 1js.A10;
                    } else {
                        if (iOrdinal != 1) {
                            throw 18k.A1A();
                        }
                        r0 = 1js.A11;
                    }
                    c2362Lal = new C2362Lal();
                    c2362Lal.A01 = r0;
                } else {
                    r2 = 1js.A0E;
                    r0 = 1js.A01;
                }
                c2362Lal.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2362Lal;
            }
            if (iOrdinal == 0) {
                r2 = 1js.A2C;
                r0 = 1js.A29;
            } else if (iOrdinal == 2) {
                r2 = 1js.A2D;
                r0 = 1js.A2A;
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                r2 = 1js.A2E;
                r0 = 1js.A2B;
            }
        } else {
            r2 = 1js.A0i;
            r0 = 1js.A0f;
        }
        c2362Lal = new C2362Lal();
        c2362Lal.A01 = r2;
        c2362Lal.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2362Lal;
    }

    private final 1Jx getTextComponent(65P r37, 4MF r38) {
        1PS r7 = r37.BMg();
        float fA00 = AbstractC4861Mcs.A00(69D.A08, r7) - (this.isSelected ? r38.A03(5vf.A0E) : 0.0f);
        if (fA00 < 0.0f) {
            fA00 = 0.0f;
        }
        20X r0 = 1Rt.A02;
        Float fA0d = 7Bs.A0d();
        1Rt r21 = Fv6.A0c(2H1.A0B(2QL.A0Q(r0, (1S9) null, fA0d, (Float) null, (Float) null), Fv3.A03(getSize(this.size, r38))), Fv7.A0w(fA00), AbstractC1602L6v.A0G(4MF.A01(r7), 69D.A09));
        2JR r27 = 2JR.A03;
        2JS r26 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        CharSequence charSequenceRenderLabelAndIcon = renderLabelAndIcon(r37);
        5Hc r31 = 5Hc.A08;
        1js r1 = getTextAndIconColors().A01;
        C2496Ld7 c2496Ld7 = new C2496Ld7(null, null, 2Qs.A02, null, null, null, 2, 516031, 0L, false, false);
        MXY mxy = new MXY();
        mxy.A00 = null;
        mxy.A01 = fA0d;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(new FDSText(r1, null, r31, mxy, MBF.ON_SURFACE, c2496Ld7, charSequenceRenderLabelAndIcon));
        return new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r26, r27, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final float getWidth(MAH mah, 4MF r3, boolean z) {
        return getSize(mah, r3);
    }

    private final boolean isTextOnMedia() {
        return false;
    }

    private final 1Jx maybeAddPressedState(65P r14, 1Jx r15, 4MF r16) {
        Function1 function1 = this.onClick;
        if (function1 == null || !this.enabled) {
            return r15;
        }
        String str = this.contentDescription;
        if (str == null) {
            str = null;
        }
        return AbstractC4864Mcv.A00(null, new C5208Mjk(getHighlightType(this.parentContentType)), new C5087Mgl(str, function1), new C5621Msr(AbstractC1602L6v.A0F(r16, getCornerRadius(null))), new C5022MfV(C5623Mst.A00, 0Rv.A00), r15, r14, null, QJa.A00, null, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final 1Jx renderItem(65P r2, NQK nqk, 4MF r4, int i, Drawable drawable, Drawable drawable2, 1js r8) throws 0Up {
        throw 18k.A1A();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x004a  */
    private final CharSequence renderLabelAndIcon(65P r9) {
        boolean z;
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(this.label);
        if (this.leadingIcon != null) {
            InterfaceC6752NTz interfaceC6752NTzA0S = AbstractC1602L6v.A0S();
            1PS r3 = r9.BMg();
            Context context = r3.A0B;
            TGq tGqMutate = interfaceC6752NTzA0S.At8(context, this.leadingIcon, EnumC4248MHx.SIZE_12, EnumC4250MHz.FILLED).mutate();
            csz.A0a(tGqMutate);
            if (1tf.A01(((1tf) 195.A02(131081)).A00)) {
                z = 1tf.A00(spannableStringBuilderA0A.subSequence(0, spannableStringBuilderA0A.length()).toString()) == 0;
            }
            tGqMutate.setBounds(0, 0, tGqMutate.getIntrinsicWidth(), tGqMutate.getIntrinsicHeight());
            tGqMutate.setColorFilter(2KU.A00(Fv5.A01(getTextAndIconColors().A00, r3)));
            if (this.parentContentType == MBE.ON_MEDIA && Build.VERSION.SDK_INT >= 31) {
                tGqMutate = AbstractC4474MQz.A00(18l.A0A(context), tGqMutate);
                Drawable drawable = ((Sma) tGqMutate).A00;
                tGqMutate.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            int length = z ? spannableStringBuilderA0A.length() : 0;
            if (z) {
                spannableStringBuilderA0A.append((CharSequence) " ");
            } else {
                spannableStringBuilderA0A.insert(length, (CharSequence) " ");
            }
            int i = length + 1;
            spannableStringBuilderA0A.setSpan(new BqV(tGqMutate, 2), length, i, 33);
            if (!z) {
                spannableStringBuilderA0A.insert(i, (CharSequence) " ");
                return spannableStringBuilderA0A;
            }
            spannableStringBuilderA0A.insert(length, (CharSequence) " ");
        }
        return spannableStringBuilderA0A;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final float tapExpansionDP(4MF r4, boolean z) throws 0Up {
        float size = getSize(this.size, r4);
        if (size >= 44.0f) {
            return 0.0f;
        }
        return 44.0f - size;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r23, MM5 mm5) throws 0Up {
        boolean zA1Q = 18m.A1Q(r23, mm5);
        4MF r5 = mm5.A00();
        float fA08 = r5.A08(getCornerRadius(null));
        boolean zA1W = 18k.A1W(1Dr.A0A, AbstractC1603L6w.A0S(), 72339657429880338L);
        r23.A09(1740808601, 0);
        try {
            2Gp.A00(r23, C6569NMr.A03(r5, r23, 21), new Object[]{r5});
            r23.A07();
            r23.A09(1740808602, 0);
            int iA00 = AbstractC5343Mmn.A00(1js.A2N, mm5, r23);
            r23.A07();
            r23.A09(1740808603, 0);
            int iA01 = AbstractC5343Mmn.A00(1js.A0A, mm5, r23);
            r23.A07();
            r23.A09(1740808604, 0);
            5vf r11 = 5vf.A0C;
            long jA07 = AbstractC5343Mmn.A07(mm5, r11, r23);
            r23.A07();
            r23.A09(1740808605, 0);
            AbstractC5343Mmn.A07(mm5, 5vf.A0E, r23);
            r23.A07();
            r23.A09(1740808606, 0);
            C1661L9c c1661L9cA0D = AbstractC5343Mmn.A0D(mm5, 5LO.A06, r23);
            r23.A07();
            r23.A09(1740808607, 0);
            AbstractC5343Mmn.A00((1js) c1661L9cA0D.A01, mm5, r23);
            r23.A07();
            r23.A09(1740808608, 0);
            AbstractC5343Mmn.A07(mm5, 5vf.A10, r23);
            r23.A07();
            r23.A09(1740808609, 0);
            1js r12 = 1js.A08;
            AbstractC5343Mmn.A00(r12, mm5, r23);
            r23.A07();
            long jA03 = Fv3.A03(r5.A03(r11));
            1PS r10 = r23.A0D;
            1PW r3 = r10.A0E;
            int iA08 = AbstractC1600L6t.A08(r3, zA1Q ? 1 : 0, jA03);
            r23.A09(1740808610, 0);
            4MH cornerRadius = getCornerRadius(null);
            r23.A09(-1198763903, 0);
            try {
                int iA05 = AbstractC5343Mmn.A05(mm5.A00().A00, cornerRadius, r23);
                r23.A07();
                r23.A07();
                int i = iA05 - iA08;
                if (i < 0) {
                    i = 0;
                }
                r23.A09(-1869508138, 0);
                Integer numValueOf = Integer.valueOf(iA00);
                Integer numValueOf2 = Integer.valueOf(i);
                2Gp.A00(r23, new C6514NKo(iA00, i, 0), new Object[]{numValueOf, numValueOf2});
                r23.A07();
                float fA09 = AbstractC1600L6t.A08(r3, zA1Q ? 1 : 0, jA07);
                r23.A09(-1869508137, 0);
                2Gp.A00(r23, new NME(fA09, i, iA01, 0), new Object[]{Integer.valueOf(iA01), Float.valueOf(fA09), numValueOf2});
                r23.A07();
                20X r4 = 1Rt.A02;
                Float fValueOf = Float.valueOf(1.0f);
                20Y.A0Q(2QL.A00(createBorder(r10, r5.A03(r11), fA08, r12), Fv6.A0J(Fv5.A0P(2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null), getSize(this.size, r5)), getSize(this.size, r5))), (1S9) null, (1S9) null, Fv7.A0w(tapExpansionDP(r5, zA1W)), (1S9) null, (1S9) null, (1S9) null, (1S9) null);
                2QL.A00(createBorder(r10, r5.A03(r11), fA08, 1js.A15), Fv7.A0W(2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null)));
                r23.A09(-1869508136, 0);
                long jA08 = AbstractC5343Mmn.A07(mm5, 5vf.A07, r23);
                r23.A07();
                1Rt r6 = 2QL.A0Q(r4, (1S9) null, fValueOf, (Float) null, (Float) null);
                C1836LHj c1836LHj = this.fdsStyle;
                2H1.A0D(r6.A00(c1836LHj != null ? c1836LHj.A01 : null), jA08);
                throw 18k.A1A();
            } catch (Throwable th) {
                r23.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r23.A07();
            throw th2;
        }
    }

    public /* synthetic */ FDSInternalAttributeSelectorItem(String str, NQK nqk, MAH mah, ady adyVar, MAV mav, MBE mbe, boolean z, boolean z2, boolean z3, String str2, Function1 function1, int i, int i2, String str3, C1836LHj c1836LHj, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, nqk, mah, (i3 & 8) != 0 ? null : adyVar, (i3 & 16) != 0 ? MAV.ROUND : mav, (i3 & 32) != 0 ? MBE.ON_SURFACE : mbe, Dhg.A1P(i3 & 64, z), (i3 & 128) != 0 ? true : z2, Dhg.A1P(i3 & 256, z3), (i3 & 512) != 0 ? str : str2, (i3 & 1024) != 0 ? null : function1, i, i2, str3, (i3 & 16384) != 0 ? null : c1836LHj);
    }
}
