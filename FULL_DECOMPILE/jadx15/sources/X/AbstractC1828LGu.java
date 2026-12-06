package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1828LGu extends LH3 {
    public int A00;
    public C5077MgZ A01;
    public EnumC4248MHx A02;
    public EnumC4250MHz A03;
    public 1js A04;
    public MCB A05;
    public boolean A06;

    public AbstractC1828LGu(1PS r2) {
        super(r2);
        this.A05 = MCB.ON_SURFACE;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c6 A[PHI: r0
      0x00c6: PHI (r0v13 boolean) = (r0v12 boolean), (r0v15 boolean) binds: [B:29:0x00bb, B:31:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x0070, please report this as an issue */
    public static final Drawable A00(Resources resources, C5077MgZ c5077MgZ, InterfaceC6752NTz interfaceC6752NTz, EnumC4248MHx enumC4248MHx, EnumC4250MHz enumC4250MHz, C4439MPo c4439MPo, 1kA r23, AbstractC1828LGu abstractC1828LGu) {
        Object objG0G;
        MCB mcb;
        int iA00;
        C4714MaR c4714MaR;
        0oh r5;
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        int iA02;
        int iA01;
        Drawable drawableA01;
        int iA03;
        boolean z;
        boolean z2;
        Drawable.ConstantState constantState2;
        NTL ntl = r23.A00;
        if (ntl.E2A()) {
            1js r3 = abstractC1828LGu.A04;
            if (r3 == null || !((r3 == 1js.A1K || r3 == 1js.A1g || r3 == 1js.A2B) && abstractC1828LGu.A05 == MCB.ON_SURFACE)) {
                mcb = abstractC1828LGu.A05;
                if (r3 == null) {
                    iA00 = abstractC1828LGu.A00;
                }
                HqD.A1P(c5077MgZ, enumC4250MHz, enumC4248MHx, mcb);
                c4714MaR = new C4714MaR();
                c4714MaR.A01 = c5077MgZ;
                c4714MaR.A03 = enumC4250MHz;
                c4714MaR.A02 = enumC4248MHx;
                c4714MaR.A00 = iA00;
                c4714MaR.A04 = mcb;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r23.A01("icon_name", c5077MgZ.toString());
                r23.A01("icon_variant", enumC4250MHz.toString());
                r23.A01("icon_size", enumC4248MHx.toString());
                r5 = AbstractC5011MfK.A00;
                AbstractC1603L6w.A1D(r5, r23);
                if (c5077MgZ.A00 != null) {
                    constantState = (Drawable.ConstantState) r5.A03(c4714MaR);
                    if (constantState != null) {
                        drawableNewDrawable = constantState.newDrawable(resources);
                    } else {
                        drawableNewDrawable = null;
                    }
                    r23.A01("cache_hit", String.valueOf(001.A1T(drawableNewDrawable)));
                    objG0G = drawableNewDrawable;
                    if (drawableNewDrawable == null) {
                        iA02 = r5.A02();
                        iA01 = AbstractC5011MfK.A00();
                        drawableA01 = A01(c5077MgZ, interfaceC6752NTz, enumC4248MHx, enumC4250MHz, r23, abstractC1828LGu, c4714MaR, mcb, iA00);
                        if (drawableA01 != null && (constantState2 = drawableA01.getConstantState()) != null) {
                            r5.A05(c4714MaR, constantState2);
                        }
                        iA03 = r5.A02();
                        z = false;
                        if (iA02 >= iA01) {
                            z = true;
                            z2 = iA03 == iA02;
                        }
                        AbstractC1603L6w.A1F(r23, z2, z);
                        objG0G = drawableA01;
                    }
                } else {
                    objG0G = A01(c5077MgZ, interfaceC6752NTz, enumC4248MHx, enumC4250MHz, r23, abstractC1828LGu, c4714MaR, mcb, iA00);
                }
            } else {
                mcb = MCB.ON_MEDIA;
            }
            iA00 = c4439MPo.A00(r3);
            HqD.A1P(c5077MgZ, enumC4250MHz, enumC4248MHx, mcb);
            c4714MaR = new C4714MaR();
            c4714MaR.A01 = c5077MgZ;
            c4714MaR.A03 = enumC4250MHz;
            c4714MaR.A02 = enumC4248MHx;
            c4714MaR.A00 = iA00;
            c4714MaR.A04 = mcb;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r23.A01("icon_name", c5077MgZ.toString());
            r23.A01("icon_variant", enumC4250MHz.toString());
            r23.A01("icon_size", enumC4248MHx.toString());
            r5 = AbstractC5011MfK.A00;
            AbstractC1603L6w.A1D(r5, r23);
            if (c5077MgZ.A00 != null) {
                constantState = (Drawable.ConstantState) r5.A03(c4714MaR);
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(resources);
                } else {
                    drawableNewDrawable = null;
                }
                r23.A01("cache_hit", String.valueOf(001.A1T(drawableNewDrawable)));
                objG0G = drawableNewDrawable;
                if (drawableNewDrawable == null) {
                    iA02 = r5.A02();
                    iA01 = AbstractC5011MfK.A00();
                    drawableA01 = A01(c5077MgZ, interfaceC6752NTz, enumC4248MHx, enumC4250MHz, r23, abstractC1828LGu, c4714MaR, mcb, iA00);
                    if (drawableA01 != null) {
                        r5.A05(c4714MaR, constantState2);
                    }
                    iA03 = r5.A02();
                    z = false;
                    if (iA02 >= iA01) {
                        z = true;
                        if (iA03 == iA02) {
                        }
                    }
                    AbstractC1603L6w.A1F(r23, z2, z);
                    objG0G = drawableA01;
                }
            } else {
                objG0G = A01(c5077MgZ, interfaceC6752NTz, enumC4248MHx, enumC4250MHz, r23, abstractC1828LGu, c4714MaR, mcb, iA00);
            }
        } else {
            objG0G = ntl.G0G("fds_icon_get_drawable", new C1633L8a(0, c4439MPo, enumC4248MHx, c5077MgZ, interfaceC6752NTz, enumC4250MHz, r23, abstractC1828LGu, resources));
        }
        return (Drawable) objG0G;
    }

    public static final Drawable A01(C5077MgZ c5077MgZ, InterfaceC6752NTz interfaceC6752NTz, EnumC4248MHx enumC4248MHx, EnumC4250MHz enumC4250MHz, 1kA r10, AbstractC1828LGu abstractC1828LGu, C4714MaR c4714MaR, MCB mcb, int i) {
        Object tGq;
        NTL ntl = r10.A00;
        if (ntl.E2A()) {
            1PS r3 = ((LH3) abstractC1828LGu).A02;
            Drawable drawableA02 = 2KU.A02(r3.A04(), interfaceC6752NTz.At6(r3.A0B, c5077MgZ, enumC4248MHx, enumC4250MHz), i);
            if (drawableA02 == null) {
                tGq = null;
            } else {
                C2475Lcj c2475LcjA02 = A02(mcb);
                float f = c2475LcjA02.A00;
                r10.A01("needs_shadow", String.valueOf(002.A0p((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)))));
                int i2 = Build.VERSION.SDK_INT;
                r10.A01(000.A00(247), String.valueOf(i2));
                r10.A01("shadow_blur_radius", String.valueOf(f));
                tGq = drawableA02;
                if (i2 >= 31) {
                    tGq = drawableA02;
                    if (f > 0.0f) {
                        tGq = new TGq(drawableA02, Float.valueOf(c2475LcjA02.A03), Float.valueOf(c2475LcjA02.A01), c4714MaR, r3.A0E.A03(f), AbstractC1602L6v.A07(c2475LcjA02.A02));
                    }
                }
            }
        } else {
            tGq = ntl.G0G("fds_icon_create_drawable", new C6538NLm(i, 0, c5077MgZ, interfaceC6752NTz, enumC4248MHx, enumC4250MHz, r10, abstractC1828LGu, c4714MaR, mcb));
        }
        return (Drawable) tGq;
    }

    public static final C2475Lcj A02(MCB mcb) {
        float fA02;
        float f;
        float f2;
        int iOrdinal = mcb.ordinal();
        if (iOrdinal == 2) {
            fA02 = 18k.A02(AbstractC5011MfK.A05.getValue());
            f = 2.0f;
            f2 = 0.62f;
        } else {
            if (iOrdinal != 5 && iOrdinal != 4) {
                return new C2475Lcj(0.0f, 0.0f, 0.0f, 0.0f);
            }
            f = 1.0f;
            f2 = 0.16f;
            fA02 = 0.8f;
        }
        return new C2475Lcj(f, 1.0f, f2, fA02);
    }

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        Object objG0H;
        csz.A0n(c4439MPo);
        1kA r10 = 1kA.A00();
        NTL ntl = r10.A00;
        if (ntl.E2A()) {
            InterfaceC6752NTz interfaceC6752NTz = (InterfaceC6752NTz) 19I.A0F(A0B().A02);
            if (interfaceC6752NTz == null) {
                objG0H = null;
            } else {
                C5077MgZ c5077MgZA00 = this.A01;
                if (c5077MgZA00 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                if (this.A06 && 1tf.A01(super.A02.A0B)) {
                    c5077MgZA00 = bBM.A00(c5077MgZA00);
                }
                EnumC4250MHz enumC4250MHz = this.A03;
                if (enumC4250MHz == null) {
                    throw 001.A0Q("Required value was null.");
                }
                EnumC4248MHx enumC4248MHx = this.A02;
                if (enumC4248MHx == null) {
                    throw 001.A0Q("Required value was null.");
                }
                1PS r0 = super.A02;
                Drawable drawableA00 = A00(r0.A04(), c5077MgZA00, interfaceC6752NTz, enumC4248MHx, enumC4250MHz, c4439MPo, r10, this);
                2Ib r4 = 2IW.A00(r0);
                AbstractC1602L6v.A1B(drawableA00, ImageView.ScaleType.CENTER, r4, true);
                r4.A0R(0.0f);
                r4.A0Q(0.0f);
                EnumC4248MHx enumC4248MHx2 = this.A02;
                if (enumC4248MHx2 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                r4.A0f(enumC4248MHx2.mSizeDp + 0.0f);
                EnumC4248MHx enumC4248MHx3 = this.A02;
                if (enumC4248MHx3 == null) {
                    throw 001.A0Q("Required value was null.");
                }
                r4.A0S(enumC4248MHx3.mSizeDp + 0.0f);
                objG0H = r4;
            }
        } else {
            objG0H = ntl.G0H("render_fds_icon_build", new L8U(2, c4439MPo, r10, r10, this));
        }
        return (3DF) objG0H;
    }

    public final void A0V() {
        A0Z(EnumC4250MHz.FILLED);
    }

    public final void A0W(int i) {
        this.A00 = i;
    }

    public final void A0X(ady adyVar) {
        csz.A0n(adyVar);
        C5077MgZ c5077MgZA0A = A0A(adyVar);
        if (c5077MgZA0A == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            c5077MgZA0A = null;
        }
        this.A01 = c5077MgZA0A;
    }

    public final void A0Y(EnumC4248MHx enumC4248MHx) {
        csz.A0n(enumC4248MHx);
        this.A02 = enumC4248MHx;
    }

    public final void A0Z(EnumC4250MHz enumC4250MHz) {
        csz.A0n(enumC4250MHz);
        this.A03 = enumC4250MHz;
    }

    public final void A0a(1js r1) {
        csz.A0n(r1);
        this.A04 = r1;
    }
}
