package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHe extends AbstractC3495Ltz {
    public static final CallerContext A09 = CallerContext.A0A("FDSIconButton");
    public final ady A00;
    public final EnumC4250MHz A01;
    public final EnumC4148MDr A02;
    public final EnumC4125MCu A03;
    public final C1836LHj A04;
    public final C4742Mau A05;
    public final Integer A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LHe(ady adyVar, EnumC4250MHz enumC4250MHz, EnumC4148MDr enumC4148MDr, EnumC4125MCu enumC4125MCu, C1836LHj c1836LHj, C4742Mau c4742Mau, Integer num, boolean z) {
        super("FDSIconButton");
        csz.A0n(adyVar);
        this.A00 = adyVar;
        this.A02 = enumC4148MDr;
        this.A03 = enumC4125MCu;
        this.A08 = true;
        this.A06 = num;
        this.A05 = c4742Mau;
        this.A01 = enumC4250MHz;
        this.A07 = z;
        this.A04 = c1836LHj;
    }

    public static long A03(LHe lHe, 2Gk r2, 2J8 r3, int i) {
        return r2.Fzs(lHe.A04(r3)) - i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020 A[PHI: r1
      0x0020: PHI (r1v1 X.2J8) = (r1v0 X.2J8), (r1v2 X.2J8) binds: [B:13:0x001e, B:24:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        if (r2.get(r4) != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long A04(X.2J8 r4) {
        /*
            r3 = this;
            X.LHj r0 = r3.A04
            if (r0 == 0) goto L49
            X.L7A r0 = r0.A00
            java.util.Map r2 = r0.A06
            if (r2 == 0) goto L49
            java.lang.Object r0 = r2.get(r4)
            if (r0 != 0) goto L44
            X.2J8 r0 = X.2J8.A09
            if (r4 == r0) goto L18
            X.2J8 r0 = X.2J8.A03
            if (r4 != r0) goto L2b
        L18:
            X.2J8 r1 = X.2J8.A0A
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L2b
        L20:
            java.lang.Object r0 = r2.get(r1)
        L24:
            X.1S9 r0 = (X.1S9) r0
            if (r0 == 0) goto L49
            long r0 = r0.A00
            return r0
        L2b:
            X.2J8 r0 = X.2J8.A08
            if (r4 == r0) goto L33
            X.2J8 r0 = X.2J8.A04
            if (r4 != r0) goto L3c
        L33:
            X.2J8 r1 = X.2J8.A05
            java.lang.Object r0 = r2.get(r1)
            if (r0 == 0) goto L3c
            goto L20
        L3c:
            X.2J8 r4 = X.2J8.A02
            java.lang.Object r0 = r2.get(r4)
            if (r0 == 0) goto L49
        L44:
            java.lang.Object r0 = r2.get(r4)
            goto L24
        L49:
            long r0 = X.ANS.A07()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.LHe.A04(X.2J8):long");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final EnumC4150MDt A05(EnumC4125MCu enumC4125MCu) throws 0Up {
        switch (4HW.A03(enumC4125MCu)) {
            case 0:
                return EnumC4150MDt.A04;
            case TonePalette.NEUTRAL /* 1 */:
                return EnumC4150MDt.A07;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return EnumC4150MDt.A06;
            case 3:
                return EnumC4150MDt.A09;
            case 4:
                return EnumC4150MDt.A05;
            case 5:
                return EnumC4150MDt.A08;
            case 6:
                return EnumC4150MDt.A02;
            case 7:
                return EnumC4150MDt.A03;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    private final C5208Mjk A06() throws 0Up {
        EnumC4092MBm enumC4092MBm;
        EnumC4125MCu enumC4125MCu = this.A03;
        switch (this.A06.intValue()) {
            case 0:
            case 3:
            case 4:
            case 5:
                switch (enumC4125MCu.ordinal()) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 6:
                    case 7:
                        enumC4092MBm = EnumC4092MBm.NON_MEDIA;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                        enumC4092MBm = EnumC4092MBm.NON_MEDIA_ON_MEDIA;
                        break;
                    case 4:
                    case 5:
                        enumC4092MBm = EnumC4092MBm.HIGH_CONTRAST;
                        break;
                    default:
                        throw 18k.A1A();
                }
                return new C5208Mjk(enumC4092MBm);
            case TonePalette.NEUTRAL /* 1 */:
                enumC4092MBm = EnumC4092MBm.HIGH_CONTRAST;
                return new C5208Mjk(enumC4092MBm);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                enumC4092MBm = EnumC4092MBm.NON_MEDIA_ON_MEDIA;
                return new C5208Mjk(enumC4092MBm);
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final C1834LHb A07(EnumC4248MHx enumC4248MHx, L78 l78) throws 0Up {
        MCA mca;
        ady adyVar = this.A00;
        EnumC4250MHz enumC4250MHz = this.A01;
        if (enumC4250MHz == null) {
            enumC4250MHz = EnumC4250MHz.FILLED;
        }
        C5050Mg3 c5050Mg3 = C5050Mg3.A00;
        EnumC4150MDt enumC4150MDtA05 = A05(this.A03);
        Integer num = this.A06;
        1js r8 = c5050Mg3.A00(enumC4150MDtA05, A08(num), this.A08);
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
                mca = MCA.ON_SURFACE;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mca = MCA.ON_COLOR;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mca = MCA.ON_MEDIA;
                break;
            case 3:
                mca = MCA.ON_OVERLAY;
                break;
            case 4:
                mca = MCA.ON_OVERLAY_LIGHT;
                break;
            case 5:
                mca = MCA.ON_OVERLAY_EXTRA_LIGHT;
                break;
            default:
                throw 18k.A1A();
        }
        return new C1834LHb(adyVar, enumC4248MHx, enumC4250MHz, r8, l78, mca, this.A07);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MCB A08(Integer num) throws 0Up {
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
                return MCB.ON_SURFACE;
            case TonePalette.NEUTRAL /* 1 */:
                return MCB.ON_COLOR;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return MCB.ON_MEDIA;
            case 3:
                return MCB.ON_OVERLAY;
            case 4:
                return MCB.ON_OVERLAY_LIGHT;
            case 5:
                return MCB.ON_OVERLAY_EXTRA_LIGHT;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r30, MM5 mm5) throws 0Up {
        EnumC4149MDs enumC4149MDs;
        1PS r6 = Fv3.A0N(r30);
        if (!18k.A1Y(AbstractC1603L6w.A0S(), 72340933030518265L)) {
            LGH lgh = new LGH(r6);
            lgh.A0V(this.A00);
            C4742Mau c4742Mau = this.A05;
            lgh.A0P(c4742Mau.A00);
            lgh.A06 = ANR.A0T(c4742Mau.A01);
            lgh.A05 = A08(this.A06);
            lgh.A08 = this.A08;
            switch (7Br.A07(this.A02, 0)) {
                case 0:
                    enumC4149MDs = EnumC4149MDs.A04;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    enumC4149MDs = EnumC4149MDs.A02;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    enumC4149MDs = EnumC4149MDs.A07;
                    break;
                case 3:
                    enumC4149MDs = EnumC4149MDs.A03;
                    break;
                case 4:
                    enumC4149MDs = EnumC4149MDs.A06;
                    break;
                case 5:
                    enumC4149MDs = EnumC4149MDs.A05;
                    break;
                default:
                    throw 18k.A1A();
            }
            ((AbstractC1824LGq) lgh).A02 = enumC4149MDs;
            ((AbstractC1824LGq) lgh).A03 = A05(this.A03);
            EnumC4250MHz enumC4250MHz = this.A01;
            if (enumC4250MHz == null) {
                enumC4250MHz = EnumC4250MHz.FILLED;
            }
            ((AbstractC1824LGq) lgh).A01 = enumC4250MHz;
            lgh.A07 = this.A07;
            2J8 r7 = 2J8.A02;
            lgh.A0M(r7, r30.Fzs(A04(r7)));
            C1836LHj c1836LHj = this.A04;
            lgh.A0J(c1836LHj != null ? c1836LHj.A01 : null);
            return lgh.A0D(A09);
        }
        EnumC4148MDr enumC4148MDr = this.A02;
        EnumC4248MHx enumC4248MHx = enumC4148MDr.iconSize;
        float f = enumC4148MDr.pressedStateSize;
        Context context = r6.A0B;
        csz.A0q(enumC4248MHx, 0);
        int iA00 = 0AL.A00(context, (f - enumC4248MHx.mSizeDp) / 2.0f);
        if (enumC4148MDr != EnumC4148MDr.A05) {
            boolean z = this.A08;
            L79 l79 = L78.A00;
            long jA03 = Fv3.A03(f);
            AbstractC1610L7d abstractC1610L7dA0C = AbstractC1610L7d.A0C(l79.A0Q(jA03).A0P(jA03), 1S9.A06(A03(this, r30, 2J8.A08, iA00) | 9221401712017801216L), 1S9.A06(A03(this, r30, 2J8.A09, iA00) | 9221401712017801216L), 1S9.A06(A03(this, r30, 2J8.A04, iA00) | 9221401712017801216L), 1S9.A06(A03(this, r30, 2J8.A03, iA00) | 9221401712017801216L));
            20X r9 = 1Rt.A02;
            L78 l78 = (L78) abstractC1610L7dA0C.A0F(null, 20Y.A0e(r9, z)).A0F(null, AbstractC1602L6v.A0c(r9, f < 44.0f ? Fv3.A03(Math.max(0.0f, (44.0f - f) / 2.0f)) : ANS.A07()));
            C1836LHj c1836LHj2 = this.A04;
            if (c1836LHj2 != null) {
                l78 = (L78) l78.A0F(null, c1836LHj2.A01);
            }
            C1834LHb c1834LHbA07 = A07(enumC4248MHx, l78);
            Function1 function1A03 = z ? C6610NOh.A03(ANR.A0T(this.A05.A01), 87) : null;
            String str = this.A05.A00;
            if (function1A03 == null) {
                function1A03 = C6608NOf.A01(10);
            }
            return AbstractC4864Mcv.A01(A06(), new C5087Mgl(str, function1A03), C5620Msq.A00, c1834LHbA07, r30, "android.widget.ImageView", QJa.A00);
        }
        int iA01 = 0AL.A00(context, (44.0f - enumC4248MHx.mSizeDp) / 2.0f);
        boolean z2 = this.A08;
        L79 l710 = L78.A00;
        2JS r25 = 2JS.A04;
        L78 l711 = (L78) l710.A0L(r25);
        long jA04 = Fv3.A03(f);
        L78 l78A0P = l711.A0Q(jA04).A0P(jA04);
        20X r12 = 1Rt.A02;
        AbstractC1610L7d abstractC1610L7d = (AbstractC1610L7d) l78A0P.A0F(null, 20Y.A0e(r12, z2));
        2J8 r24 = 2J8.A08;
        long jA05 = A03(this, r30, r24, iA01) | 9221401712017801216L;
        2J8 r13 = 2J8.A04;
        long jA06 = A03(this, r30, r13, iA01) | 9221401712017801216L;
        2J8 r11 = 2J8.A09;
        long jA07 = A03(this, r30, r11, iA01) | 9221401712017801216L;
        2J8 r8 = 2J8.A03;
        L78 l712 = (L78) AbstractC1610L7d.A0C(abstractC1610L7d, 1S9.A06(jA05), 1S9.A06(jA07), 1S9.A06(jA06), 1S9.A06(A03(this, r30, r8, iA01) | 9221401712017801216L)).A0F(null, 20Y.A0N(r12, 1S9.A05(4.5f))).A0F(null, AbstractC1602L6v.A0c(r12, f < 44.0f ? Fv3.A03(Math.max(0.0f, (44.0f - f) / 2.0f)) : ANS.A07()));
        C1836LHj c1836LHj3 = this.A04;
        if (c1836LHj3 != null) {
            l712 = (L78) l712.A0F(null, c1836LHj3.A01);
        }
        C1834LHb c1834LHbA08 = A07(enumC4248MHx, l712);
        1Rt r10 = 2H1.A0v(Fv8.A0P(r12, 44.0f), 1S9.A06(A03(this, r30, r24, iA01) | 9221401712017801216L), 1S9.A06(A03(this, r30, r11, iA01) | 9221401712017801216L), 1S9.A06(A03(this, r30, r13, iA01) | 9221401712017801216L), 1S9.A06(A03(this, r30, r8, iA01) | 9221401712017801216L));
        2JR r14 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        C4742Mau c4742Mau2 = this.A05;
        arrayListA0z.add(AbstractC4864Mcv.A01(A06(), new C5087Mgl(c4742Mau2.A00, z2 ? c4742Mau2.A01 : C6608NOf.A01(9)), C5620Msq.A00, c1834LHbA08, r30, "android.widget.ImageView", QJa.A00));
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, r25, (2JS) null, r14, (5tT) null, (String) null, arrayListA0z, false);
    }
}
