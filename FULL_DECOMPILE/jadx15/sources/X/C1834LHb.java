package X;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LHb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1834LHb extends AbstractC3495Ltz {
    public C5077MgZ A00;
    public EnumC4248MHx A01;
    public EnumC4250MHz A02;
    public 1js A03;
    public L78 A04;
    public MCA A05;
    public boolean A06;

    public C1834LHb(ady adyVar, EnumC4248MHx enumC4248MHx, EnumC4250MHz enumC4250MHz, 1js r7, L78 l78, boolean z) {
        4HX.A1O(adyVar, enumC4248MHx, r7);
        C5077MgZ c5077MgZ = new C5077MgZ(adyVar);
        MCA mca = MCA.ON_SURFACE;
        super("FDSIcon");
        this.A00 = c5077MgZ;
        this.A02 = enumC4250MHz;
        this.A01 = enumC4248MHx;
        this.A03 = r7;
        this.A05 = mca;
        this.A04 = l78;
        this.A06 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C2475Lcj A03(MCA mca) {
        float fBXy;
        float f;
        float f2;
        MobileConfigUnsafeContext mobileConfigUnsafeContextA0S = AbstractC1603L6w.A0S();
        int iOrdinal = mca.ordinal();
        if (iOrdinal == 2) {
            fBXy = (float) mobileConfigUnsafeContextA0S.BXy(73183910556663882L);
            f = 2.0f;
            f2 = 0.62f;
        } else {
            if (iOrdinal != 5 && iOrdinal != 4) {
                return new C2475Lcj(0.0f, 0.0f, 0.0f, 0.0f);
            }
            f = 1.0f;
            f2 = 0.16f;
            fBXy = 0.8f;
        }
        return new C2475Lcj(f, 1.0f, f2, fBXy);
    }

    public static final TGq A04(Drawable drawable, C2475Lcj c2475Lcj, Object obj, int i) {
        return new TGq(drawable, Float.valueOf(c2475Lcj.A03), Float.valueOf(c2475Lcj.A01), obj, i, Color.argb((int) (c2475Lcj.A02 * 255.0f), 0, 0, 0));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r14, MM5 mm5) throws 0Up {
        MCB mcb;
        Drawable drawableA02;
        Drawable.ConstantState constantState;
        boolean zA1S = 18m.A1S(r14, mm5);
        if (!18k.A1Y(AbstractC1603L6w.A0S(), 72340933030583802L)) {
            C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r14.A0D);
            C5077MgZ c5077MgZ = this.A00;
            csz.A0n(c5077MgZ);
            ((AbstractC1828LGu) c1843LHwA0F).A01 = c5077MgZ;
            c1843LHwA0F.A0Z(this.A02);
            c1843LHwA0F.A0Y(this.A01);
            c1843LHwA0F.A0a(this.A03);
            switch (4HW.A03(this.A05)) {
                case 0:
                    mcb = MCB.ON_SURFACE;
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    mcb = MCB.ON_COLOR;
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    mcb = MCB.ON_MEDIA;
                    break;
                case 3:
                    mcb = MCB.ON_OVERLAY;
                    break;
                case 4:
                    mcb = MCB.ON_OVERLAY_LIGHT;
                    break;
                case 5:
                    mcb = MCB.ON_OVERLAY_EXTRA_LIGHT;
                    break;
                default:
                    throw 18k.A1A();
            }
            c1843LHwA0F.A05 = mcb;
            c1843LHwA0F.A06 = this.A06;
            L78 l78 = this.A04;
            c1843LHwA0F.A0J(l78 != null ? l78.A01 : null);
            return c1843LHwA0F.A0D(CallerContext.A08);
        }
        0oh r10 = new 0oh(Math.min(Math.max((int) ((Runtime.getRuntime().freeMemory() / 1048576) * 200), zA1S ? 1 : 0), 2000));
        InterfaceC6752NTz interfaceC6752NTzA0S = AbstractC1602L6v.A0S();
        C5077MgZ c5077MgZA00 = (this.A06 && 1tf.A01(r14.A0D.A0B)) ? bBM.A00(this.A00) : this.A00;
        EnumC4250MHz enumC4250MHz = this.A02;
        EnumC4248MHx enumC4248MHx = this.A01;
        1PS r5 = r14.A0D;
        Resources resourcesA04 = r5.A04();
        1js r3 = this.A03;
        MCA mca = (r3 == null || !((r3 == 1js.A1K || r3 == 1js.A1g || r3 == 1js.A2B) && this.A05 == MCA.ON_SURFACE)) ? this.A05 : MCA.ON_MEDIA;
        int iA01 = Fv5.A01(r3, r5);
        csz.A0n(c5077MgZA00);
        csz.A0q(enumC4250MHz, zA1S ? 1 : 0);
        csz.A0f(enumC4248MHx);
        csz.A0h(mca);
        C4353MMc c4353MMc = new C4353MMc();
        c4353MMc.A01 = c5077MgZA00;
        c4353MMc.A03 = enumC4250MHz;
        c4353MMc.A02 = enumC4248MHx;
        c4353MMc.A00 = iA01;
        c4353MMc.A04 = mca;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c5077MgZA00.A00 != null) {
            Drawable.ConstantState constantState2 = (Drawable.ConstantState) r10.A03(c4353MMc);
            if (constantState2 == null || (drawableA02 = constantState2.newDrawable(resourcesA04)) == null) {
                1PS r12 = r14.BMg();
                drawableA02 = 2KU.A02(r12.A04(), interfaceC6752NTzA0S.At6(r12.A0B, c5077MgZA00, enumC4248MHx, enumC4250MHz), iA01);
                if (drawableA02 == null) {
                    drawableA02 = null;
                } else {
                    C2475Lcj c2475LcjA03 = A03(mca);
                    if (Build.VERSION.SDK_INT >= 31) {
                        float f = c2475LcjA03.A00;
                        if (f > 0.0f) {
                            drawableA02 = A04(drawableA02, c2475LcjA03, c4353MMc, r12.A0E.A03(f));
                        }
                    }
                }
                if (drawableA02 != null && (constantState = drawableA02.getConstantState()) != null) {
                    r10.A05(c4353MMc, constantState);
                }
            }
        } else {
            1PS r11 = r14.BMg();
            drawableA02 = 2KU.A02(r11.A04(), interfaceC6752NTzA0S.At6(r11.A0B, c5077MgZA00, enumC4248MHx, enumC4250MHz), iA01);
            if (drawableA02 == null) {
                drawableA02 = null;
            } else {
                C2475Lcj c2475LcjA04 = A03(mca);
                if (Build.VERSION.SDK_INT >= 31) {
                    float f2 = c2475LcjA04.A00;
                    if (f2 > 0.0f) {
                        drawableA02 = A04(drawableA02, c2475LcjA04, c4353MMc, r11.A0E.A03(f2));
                    }
                }
            }
        }
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        20X r1 = 1Rt.A02;
        Float fValueOf = Float.valueOf(0.0f);
        1Rt r2 = Fv6.A0J(Fv5.A0P(2QL.A0Q(r1, (1S9) null, fValueOf, fValueOf, (Float) null), enumC4248MHx.mSizeDp + 0.0f), enumC4248MHx.mSizeDp + 0.0f);
        L78 l79 = this.A04;
        return new 2Km(drawableA02, scaleType, r2.A00(l79 != null ? l79.A01 : null), zA1S);
    }

    public C1834LHb(ady adyVar, EnumC4248MHx enumC4248MHx, EnumC4250MHz enumC4250MHz, 1js r6, L78 l78, MCA mca, boolean z) {
        csz.A0n(adyVar);
        csz.A0g(r6);
        C5077MgZ c5077MgZ = new C5077MgZ(adyVar);
        super("FDSIcon");
        this.A00 = c5077MgZ;
        this.A02 = enumC4250MHz;
        this.A01 = enumC4248MHx;
        this.A03 = r6;
        this.A05 = mca;
        this.A04 = l78;
        this.A06 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
