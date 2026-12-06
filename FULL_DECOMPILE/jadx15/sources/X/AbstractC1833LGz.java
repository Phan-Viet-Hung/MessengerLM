package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.LGz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1833LGz extends LH3 implements NU0 {
    public static final C5237MkH A0C = new C4701MaC(0Rv.A00).A00();
    public C5077MgZ A00;
    public EnumC4250MHz A01;
    public C5033Mfk A02;
    public C5000Mf9 A03;
    public MDy A04;
    public MEC A05;
    public EnumC4139MDi A06;
    public 5nA A07;
    public CharSequence A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    public AbstractC1833LGz(1PS r2) {
        super(r2);
        this.A02 = C5033Mfk.A03;
        this.A0B = true;
        this.A06 = EnumC4139MDi.A03;
        this.A04 = MDy.A03;
        this.A05 = MEC.A02;
        this.A01 = EnumC4250MHz.FILLED;
    }

    public static final int A00(C5033Mfk c5033Mfk, MEC mec, C4439MPo c4439MPo, boolean z, boolean z2) {
        1js r0;
        C5224Mk3 c5224Mk3;
        if (!z) {
            r0 = z2 ? 1js.A0i : 1js.A0f;
        } else {
            if (c5033Mfk != null && (c5224Mk3 = c5033Mfk.A02) != null && mec == MEC.A06) {
                return c4439MPo.A01(c5224Mk3);
            }
            r0 = z2 ? mec.textColor : mec.iconColor;
        }
        return c4439MPo.A00(r0);
    }

    public static final Drawable A01(C5077MgZ c5077MgZ, EnumC4248MHx enumC4248MHx, EnumC4250MHz enumC4250MHz, AbstractC1833LGz abstractC1833LGz, 1PS r7) {
        InterfaceC6752NTz interfaceC6752NTz;
        if (c5077MgZ == null || (interfaceC6752NTz = (InterfaceC6752NTz) 19I.A0F(abstractC1833LGz.A0B().A02)) == null) {
            return null;
        }
        return interfaceC6752NTz.At6(r7.A0B, c5077MgZ, enumC4248MHx, enumC4250MHz);
    }

    public static final LGO A02(AbstractC1833LGz abstractC1833LGz, C4439MPo c4439MPo, 1PS r5) {
        MDT mdt;
        int iOrdinal = abstractC1833LGz.A05.ordinal();
        if (iOrdinal == 5) {
            csz.A0n(r5);
            mdt = MDT.A07;
        } else if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 6) {
            csz.A0n(r5);
            mdt = MDT.A04;
        } else {
            csz.A0n(r5);
            mdt = MDT.A06;
        }
        LGO lgo = new LGO(mdt, r5);
        lgo.A01 = EnumC4056MAb.RECTANGLE;
        lgo.A01(Math.round(c4439MPo.A04.A08(abstractC1833LGz.A04.cornerRadiusAttribute)));
        return lgo;
    }

    public static final 1Jx A03(CallerContext callerContext, AbstractC1833LGz abstractC1833LGz, MDy mDy, 1PS r6, CharSequence charSequence, int i) {
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r6);
        c1826LGsA0I.A06 = charSequence;
        MEL mel = mDy.textStyle;
        if (mel == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGsA0I, mel);
        c5174MiEA0K.A01 = 1;
        C5224Mk3.A00(c5174MiEA0K, i);
        c5174MiEA0K.A0F = abstractC1833LGz.A0A;
        c1826LGsA0I.A04 = c5174MiEA0K.A01();
        LH3.A08(c1826LGsA0I).A1s((String) null);
        return c1826LGsA0I.A0D(callerContext);
    }

    public static final 2Ib A04(Drawable drawable, 1PS r5, int i) {
        Drawable drawableA02;
        if (drawable == null || (drawableA02 = 2KU.A02(r5.A04(), drawable, i)) == null) {
            return null;
        }
        2Ib r3 = 2IW.A00(r5);
        AbstractC1602L6v.A1B(drawableA02, ImageView.ScaleType.FIT_CENTER, r3, true);
        r3.A0I();
        r3.A07();
        return r3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0297  */
    /* JADX WARN: Code duplicated, block: B:101:0x029a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01be  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x0264  */
    /* JADX WARN: Code duplicated, block: B:91:0x026e  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        Object objG0G;
        Object objG0G2;
        1js r1;
        C5224Mk3 c5224Mk3;
        int iA01;
        float fA03;
        Object objG0G3;
        Drawable drawable;
        Object objG0G4;
        3DF r4;
        Object objG0G5;
        CharSequence charSequence;
        CharSequence charSequence2;
        5T1 r5;
        69D r2;
        float fA00;
        Object objG0G6;
        csz.A0q(c4439MPo, 0);
        1kA r3 = 1kA.A00();
        CallerContext callerContext = c4439MPo.A00;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
        }
        boolean zA1Y = 18k.A1Y(AbstractC1603L6w.A0S(), 72339107685924940L);
        NTL ntl = r3.A00;
        boolean zE2A = ntl.E2A();
        int iA00 = 001.A00(zE2A ? Integer.valueOf(A00(this.A02, this.A05, c4439MPo, this.A0B, true)) : ntl.G0G("render_text_color_calculation", C6569NMr.A03(c4439MPo, this, 14)));
        int iA02 = 001.A00(zE2A ? Integer.valueOf(A00(this.A02, this.A05, c4439MPo, this.A0B, false)) : ntl.G0G("render_icon_color_calculation", C6569NMr.A03(c4439MPo, this, 15)));
        1G5 r11 = 7Br.A1D();
        3DF r6 = this.A02.A00.ASx(c4439MPo);
        r11.element = r6;
        1G5 r10 = 7Br.A1D();
        if (r6 == null) {
            if (zE2A) {
                1PS r8 = super.A02;
                objG0G6 = A04(A01(this.A00, this.A04.ordinal() == 0 ? EnumC4248MHx.SIZE_12 : EnumC4248MHx.SIZE_16, this.A01, this, r8), r8, iA02);
            } else {
                objG0G6 = ntl.G0G("render_left_add_on", new NMI(iA02, 4, r3, this));
            }
            r11.element = objG0G6;
        }
        if (zE2A) {
            1PS r9 = super.A02;
            objG0G = A04(this.A03 != null ? A01(A0A(C5000Mf9.A00), EnumC4248MHx.SIZE_16, EnumC4250MHz.FILLED, this, r9) : null, r9, iA02);
        } else {
            objG0G = ntl.G0G("render_secondary_image", L7X.A00(this, iA02, 4));
        }
        3DF r12 = (3DF) objG0G;
        if (zE2A) {
            objG0G2 = A03(callerContext, this, this.A04, super.A02, this.A09, iA00);
        } else {
            objG0G2 = ntl.G0G("render_button_text", new NMI(iA00, 5, callerContext, this));
        }
        1Jx r13 = (1Jx) objG0G2;
        1PS r7 = super.A02;
        float fA01 = AbstractC4861Mcs.A00(69D.A0F, r7);
        Object obj = r11.element;
        if (r13 != null) {
            if (obj != null) {
                ((3DF) obj).A0m(fA01);
            }
            if (r12 != null) {
                r12.A0h(fA01);
            }
            Object obj2 = r10.element;
            if (obj2 != null) {
                ((3DF) obj2).A0h(4.0f);
            }
        } else if (obj != null && r12 != null) {
            r12.A0h(fA01);
        }
        MEC mec = this.A05;
        C5033Mfk c5033Mfk = this.A02;
        if (this.A0B) {
            if (c5033Mfk == null || (c5224Mk3 = c5033Mfk.A01) == null || mec != MEC.A06) {
                r1 = mec.backgroundColor;
            } else {
                iA01 = c4439MPo.A01(c5224Mk3);
            }
            fA03 = c4439MPo.A04.A03(this.A04.sizeAttribute);
            if (zE2A) {
                float fA09 = c4439MPo.A04.A09(this.A04.cornerRadiusAttribute, r7);
                9A6 r14 = Fv3.A0Z();
                r14.setShape(0);
                r14.setCornerRadius(fA09);
                r14.setColor(iA01);
                objG0G3 = r14;
            } else {
                objG0G3 = ntl.G0G("render_button_background_drawable", new NMI(iA01, 6, c4439MPo, this));
            }
            drawable = (Drawable) objG0G3;
            if (zE2A) {
                r5 = AbstractC4916Mdl.A01(r7, "FDSButton");
                r5.A1X(this.A06.alignSelf);
                ((2Ik) r5).A02 = 2JS.A07;
                ((2Ik) r5).A03 = 2JS.A04;
                ((2Ik) r5).A04 = 2JR.A03;
                if (zA1Y) {
                    2Ib r15 = 2IW.A00(r7);
                    AbstractC1602L6v.A1B(drawable, ImageView.ScaleType.FIT_CENTER, r15, true);
                    r15.A0L();
                    r15.A1a(2J8.A02, 0.0f);
                    r5.A26(r15);
                } else {
                    r5.A1D(drawable);
                }
                r5.A26((3DF) r11.element);
                r5.A27(r13);
                r5.A26((3DF) r10.element);
                r5.A26(r12);
                if (this.A09 == null) {
                    fA00 = AbstractC4861Mcs.A00(69D.A0l, r7);
                } else {
                    if (this.A04 == MDy.A04) {
                        r2 = 69D.A0J;
                    } else {
                        r2 = 69D.A0H;
                    }
                    fA00 = AbstractC4861Mcs.A00(r2, r7);
                }
                r5.A0p(fA00);
                r5.A0U(fA03);
                r5.A0S(fA03);
                r5.A1c(2J8.A0A, Math.max(0.0f, AbstractC1600L6t.A00(44.0f, fA03)));
                r5.A0Q(this.A06.flexGrow);
                r5.A1x(this.A0B);
                r5.A0R(0.0f);
                objG0G4 = r5;
            } else {
                objG0G4 = ntl.G0G("render_button_builder", new C6529NLd(drawable, this, r3, r12, r13, r11, r10, fA03, zA1Y));
            }
            csz.A0c(objG0G4);
            r4 = (3DF) objG0G4;
            if (this.A0B && zA1Y) {
                CharSequence charSequence3 = this.A08;
                r4.A1m((charSequence3 == null || charSequence3.length() == 0) ? this.A09 : this.A08);
                r4.A1o("android.widget.Button");
                r4.A1z(4nZ.A00(r7.A0B));
                return r4;
            }
            if (zE2A) {
                C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r7);
                c1839LHrA00.A04 = r4;
                c1839LHrA00.A06 = this.A0B ? this.A07 : null;
                charSequence = this.A08;
                if (charSequence != null || charSequence.length() == 0) {
                    charSequence2 = this.A09;
                } else {
                    charSequence2 = this.A08;
                }
                c1839LHrA00.A0A = charSequence2;
                c1839LHrA00.A0X(A02(this, c4439MPo, r7));
                ((AbstractC1820LGm) c1839LHrA00).A02 = A0C;
                c1839LHrA00.A0D = "android.widget.Button";
                c1839LHrA00.A08 = null;
                objG0G5 = c1839LHrA00.A0W();
            } else {
                objG0G5 = ntl.G0G("render_pressed_state", C6571NMt.A02(c4439MPo, r4, this, 4));
            }
            return (3DF) objG0G5;
        }
        r1 = mec.disabledBackgroundColor;
        iA01 = c4439MPo.A00(r1);
        fA03 = c4439MPo.A04.A03(this.A04.sizeAttribute);
        if (zE2A) {
            float fA010 = c4439MPo.A04.A09(this.A04.cornerRadiusAttribute, r7);
            9A6 r16 = Fv3.A0Z();
            r16.setShape(0);
            r16.setCornerRadius(fA010);
            r16.setColor(iA01);
            objG0G3 = r16;
        } else {
            objG0G3 = ntl.G0G("render_button_background_drawable", new NMI(iA01, 6, c4439MPo, this));
        }
        drawable = (Drawable) objG0G3;
        if (zE2A) {
            r5 = AbstractC4916Mdl.A01(r7, "FDSButton");
            r5.A1X(this.A06.alignSelf);
            ((2Ik) r5).A02 = 2JS.A07;
            ((2Ik) r5).A03 = 2JS.A04;
            ((2Ik) r5).A04 = 2JR.A03;
            if (zA1Y) {
                2Ib r17 = 2IW.A00(r7);
                AbstractC1602L6v.A1B(drawable, ImageView.ScaleType.FIT_CENTER, r17, true);
                r17.A0L();
                r17.A1a(2J8.A02, 0.0f);
                r5.A26(r17);
            } else {
                r5.A1D(drawable);
            }
            r5.A26((3DF) r11.element);
            r5.A27(r13);
            r5.A26((3DF) r10.element);
            r5.A26(r12);
            if (this.A09 == null) {
                fA00 = AbstractC4861Mcs.A00(69D.A0l, r7);
            } else {
                if (this.A04 == MDy.A04) {
                    r2 = 69D.A0J;
                } else {
                    r2 = 69D.A0H;
                }
                fA00 = AbstractC4861Mcs.A00(r2, r7);
            }
            r5.A0p(fA00);
            r5.A0U(fA03);
            r5.A0S(fA03);
            r5.A1c(2J8.A0A, Math.max(0.0f, AbstractC1600L6t.A00(44.0f, fA03)));
            r5.A0Q(this.A06.flexGrow);
            r5.A1x(this.A0B);
            r5.A0R(0.0f);
            objG0G4 = r5;
        } else {
            objG0G4 = ntl.G0G("render_button_builder", new C6529NLd(drawable, this, r3, r12, r13, r11, r10, fA03, zA1Y));
        }
        csz.A0c(objG0G4);
        r4 = (3DF) objG0G4;
        if (this.A0B) {
        }
        if (zE2A) {
            C1839LHr c1839LHrA01 = AbstractC4471MQw.A00(r7);
            c1839LHrA01.A04 = r4;
            c1839LHrA01.A06 = this.A0B ? this.A07 : null;
            charSequence = this.A08;
            if (charSequence != null) {
                charSequence2 = this.A09;
            } else {
                charSequence2 = this.A09;
            }
            c1839LHrA01.A0A = charSequence2;
            c1839LHrA01.A0X(A02(this, c4439MPo, r7));
            ((AbstractC1820LGm) c1839LHrA01).A02 = A0C;
            c1839LHrA01.A0D = "android.widget.Button";
            c1839LHrA01.A08 = null;
            objG0G5 = c1839LHrA01.A0W();
        } else {
            objG0G5 = ntl.G0G("render_pressed_state", C6571NMt.A02(c4439MPo, r4, this, 4));
        }
        return (3DF) objG0G5;
    }

    @Override // X.LH3
    public void A0P(CharSequence charSequence) {
        this.A08 = charSequence;
    }

    public final void A0V(int i) {
        this.A09 = AbstractC5347Mmr.A0M(this, i);
        this.A0A = true;
    }

    public final void A0W(MDy mDy) {
        if (mDy != null) {
            this.A04 = mDy;
        }
    }

    public final void A0X(MEC mec) {
        if (mec != null) {
            this.A05 = mec;
        }
    }

    public final void A0Y(EnumC4139MDi enumC4139MDi) {
        if (enumC4139MDi != null) {
            this.A06 = enumC4139MDi;
        }
    }

    public final void A0Z(5nA r1) {
        this.A07 = r1;
    }

    public final void A0a(String str) {
        this.A09 = str;
        this.A0A = false;
    }

    public final void A0b(boolean z) {
        this.A0B = z;
    }

    @Override // X.NU0
    public MEC DAZ() {
        return this.A05;
    }

    @Override // X.NU0
    public EnumC4139MDi DYn() {
        return this.A06;
    }
}
