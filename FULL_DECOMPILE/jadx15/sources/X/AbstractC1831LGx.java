package X;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* JADX INFO: renamed from: X.LGx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1831LGx extends LH3 {
    public int A00;
    public int A01;
    public int A02;
    public Drawable A03;
    public Uri A04;
    public CallerContext A05;
    public C5224Mk3 A06;
    public C4967Meb A07;
    public MDL A08;
    public EnumC4154MDx A09;
    public MK2 A0A;
    public 5Tr A0B;
    public 1Jx A0C;
    public 5nA A0D;
    public Boolean A0E;
    public CharSequence A0F;
    public boolean A0G;

    public AbstractC1831LGx(1PS r2) {
        super(r2);
        this.A09 = EnumC4154MDx.A03;
        this.A01 = -1;
        this.A02 = EnumC4133MDc.SIZE_24.sizeDip;
        this.A07 = C4967Meb.A00;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final float A00(C4439MPo c4439MPo, EnumC4154MDx enumC4154MDx, int i) throws 0Up {
        4MF r1;
        4MH r0;
        int iOrdinal = enumC4154MDx.ordinal();
        if (iOrdinal == 0) {
            r1 = c4439MPo.A04;
            r0 = 4MH.A0Z;
        } else {
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            if (i <= 16) {
                r1 = c4439MPo.A04;
                r0 = 4MH.A0h;
            } else if (i <= 20) {
                r1 = c4439MPo.A04;
                r0 = 4MH.A0f;
            } else if (i <= 96) {
                r1 = c4439MPo.A04;
                r0 = 4MH.A0e;
            } else {
                r1 = c4439MPo.A04;
                r0 = i <= 132 ? 4MH.A0d : 4MH.A0g;
            }
        }
        return r1.A08(r0);
    }

    public static final int A01(MDL mdl, 1PS r2) {
        1js r0;
        if (mdl == MDL.A03) {
            r0 = 1js.A2L;
        } else {
            r0 = mdl == MDL.A05 ? 1js.A0S : mdl.color;
        }
        return Fv5.A01(r0, r2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    public static final 2Qp A02(Drawable drawable, C4439MPo c4439MPo, EnumC4154MDx enumC4154MDx, 5Tr r10, 1PS r11, float f, boolean z, boolean z2) throws 0Up {
        2Qr r2;
        boolean z3;
        8f6 r0;
        float fA00;
        if (drawable == null) {
            int iOrdinal = enumC4154MDx.ordinal();
            if (iOrdinal == 0) {
                9A6 r1 = A05(c4439MPo, EnumC4154MDx.A02, 0.0f);
                r2 = new 2Qr(2Qp.A0i);
                r2.A0M = z ? 8f6.A06 : 8f6.A05;
                r2.A06(r1);
                r2.A0R = r10;
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                fA00 = 0AL.A00(r11.A0B, f);
                9A6 r3 = A05(c4439MPo, EnumC4154MDx.A03, fA00);
                r2 = new 2Qr(2Qp.A0i);
                r2.A06(r3);
            }
            if (r10 != null) {
                r2.A0R = r10;
            }
            return Fv3.A0I(r2);
        }
        r2 = new 2Qr(2Qp.A0i);
        r2.A01 = z2 ? 200 : 0;
        r2.A06(drawable);
        boolean z4 = drawable instanceof BitmapDrawable;
        if (!z4 && !(drawable instanceof NinePatchDrawable)) {
            z3 = drawable instanceof ColorDrawable;
        }
        r2.A0a = z3;
        r2.A04(drawable);
        r2.A0Y = z4 || (drawable instanceof NinePatchDrawable) || (drawable instanceof ColorDrawable);
        2Qt r4 = 2Qt.A01;
        r2.A0F = r4;
        r2.A0E = r4;
        int iOrdinal2 = enumC4154MDx.ordinal();
        if (iOrdinal2 == 0) {
            r0 = z ? 8f6.A06 : 8f6.A05;
        } else {
            if (iOrdinal2 != 1) {
                throw 18k.A1A();
            }
            fA00 = 0AL.A00(r11.A0B, f);
        }
        r2.A0M = r0;
        if (r10 != null) {
            r2.A0R = r10;
        }
        return Fv3.A0I(r2);
        r0 = 8f6.A00(fA00);
        r2.A0M = r0;
        if (r10 != null) {
            r2.A0R = r10;
        }
        return Fv3.A0I(r2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 3DF A03(C4439MPo c4439MPo, 1kA r11, AbstractC1831LGx abstractC1831LGx, float f, float f2) throws 0Up {
        Object objG0G;
        NTL ntl = r11.A00;
        if (!ntl.E2A()) {
            objG0G = ntl.G0G("profile_photo_vito2_creation", new NLG(c4439MPo, r11, abstractC1831LGx, f, f2, 2));
        } else {
            if (abstractC1831LGx.A09 == null) {
                throw 001.A0Q("Required value was null.");
            }
            1js r3 = abstractC1831LGx.A0B != null ? 1js.A08 : 1js.A15;
            1PS r12 = ((LH3) abstractC1831LGx).A02;
            9BM r2 = 1Oi.A01(r12);
            AbstractC5347Mmr.A0V(c4439MPo, r3, abstractC1831LGx, r2, 2J8.A02);
            r2.A02(f);
            1Oi r5 = r2.A01();
            Fqo fqoA01 = 8f3.A01(abstractC1831LGx.A04);
            EnumC4154MDx enumC4154MDx = abstractC1831LGx.A09;
            boolean zA07 = A07(abstractC1831LGx);
            boolean z = abstractC1831LGx.A0G;
            Drawable drawable = abstractC1831LGx.A03;
            if (abstractC1831LGx.A07 == null) {
                throw 001.A0Q("Required value was null.");
            }
            2Qp r4 = A02(drawable, c4439MPo, enumC4154MDx, abstractC1831LGx.A0B, r12, f, zA07, z);
            8f2 r1 = 8f0.A05(r12);
            r1.A0f(f2);
            r1.A0S(f2);
            CallerContext callerContext = abstractC1831LGx.A05;
            if (callerContext == null && (callerContext = c4439MPo.A00) == null) {
                callerContext = CallerContext.A08;
            }
            r1.A28(callerContext);
            r1.A25((InterfaceC6733NTb) null);
            r1.A1H(r5);
            r1.A27(fqoA01);
            r1.A26(r4);
            objG0G = r1;
        }
        return (3DF) objG0G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.3DF] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static final 3DF A04(1kA r9, MDL mdl, EnumC4154MDx enumC4154MDx, 3DF r12, 1PS r13, float f, int i, int i2, int i3) {
        LAP lap;
        ?? G0G = r12;
        boolean zA1T = 18m.A1T(r13, r12);
        csz.A0h(enumC4154MDx);
        csz.A0k(r9);
        NTL ntl = r9.A00;
        if (!ntl.E2A()) {
            G0G = ntl.G0G("profile_photo_maybe_add_ring", new C6530NLe(r9, mdl, enumC4154MDx, G0G, r13, f, i3, i, i2));
        } else if (enumC4154MDx != EnumC4154MDx.A03) {
            int i4 = EnumC4133MDc.SIZE_96.sizeDip;
            int i5 = i3 >= i4 ? i : 0;
            if (mdl != null) {
                lap = new LAP(A01(mdl, r13), r13.A0E.A03(f), i5);
            } else if (i2 >= i4) {
                lap = new LAP(zA1T ? 1 : 0, r13.A0E.A03(f), i5);
            }
            2pS r1 = new 2pS(r13, (String) null, zA1T ? 1 : 0);
            ((2Ik) r1).A04 = 2JR.A03;
            ((2Ik) r1).A03 = 2JS.A04;
            r1.A26((3DF) G0G);
            r1.A1D(lap);
            float f2 = i2;
            r1.A0f(f2);
            r1.A0S(f2);
            G0G = r1;
        }
        return (3DF) G0G;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 9A6 A05(C4439MPo c4439MPo, EnumC4154MDx enumC4154MDx, float f) throws 0Up {
        9A6 r3 = Fv6.A0j();
        int iOrdinal = enumC4154MDx.ordinal();
        if (iOrdinal == 0) {
            r3.setShape(1);
        } else {
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            r3.setShape(0);
            r3.setCornerRadius(f);
        }
        r3.setColor(c4439MPo.A00(1js.A0v));
        return r3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final CharSequence A06(AbstractC1831LGx abstractC1831LGx) throws 0Up {
        String string;
        CharSequence charSequence;
        InterfaceC6722NSq interfaceC6722NSq;
        int i;
        CharSequence charSequence2 = abstractC1831LGx.A0F;
        if (charSequence2 != null && charSequence2.equals("FDS_PROFILE_PHOTO_AX_LABEL_FIX_ME")) {
            return null;
        }
        if (!18k.A1Y(1B2.A06(), 72339137735622962L)) {
            return abstractC1831LGx.A0F;
        }
        if (abstractC1831LGx.A08 != null) {
            Resources resources = ((LH3) abstractC1831LGx).A02.A0B.getResources();
            MDL mdl = abstractC1831LGx.A08;
            if (mdl == null) {
                throw 001.A0P();
            }
            int iOrdinal = mdl.ordinal();
            if (iOrdinal == 0) {
                i = 2132023777;
            } else if (iOrdinal == 1) {
                i = 2132023778;
            } else if (iOrdinal == 3) {
                i = 2132023776;
            } else {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                i = 2132023775;
            }
            string = resources.getString(i);
        } else {
            string = null;
        }
        MK2 mk2 = abstractC1831LGx.A0A;
        if (mk2 == null || abstractC1831LGx.A02 < EnumC4133MDc.SIZE_24.sizeDip || (interfaceC6722NSq = mk2.A00) == null) {
            charSequence = null;
        } else {
            charSequence = ((LH2) interfaceC6722NSq).A00;
            if (charSequence == null) {
                throw 001.A0P();
            }
            if (charSequence.equals("FDS_BADGE_BUILDABLE_AX_LABEL_FIX_ME") || charSequence.equals("FDS_ACTIVITY_BADGE_AX_LABEL_FIX_ME")) {
                charSequence = null;
            }
        }
        return 2Jt.A03(new CharSequence[]{abstractC1831LGx.A0F, string, charSequence, null}).toString();
    }

    public static final boolean A07(AbstractC1831LGx abstractC1831LGx) {
        Boolean bool = abstractC1831LGx.A0E;
        return bool != null ? bool.booleanValue() : 18k.A1Y(AbstractC1603L6w.A0S(), 72343333917505246L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) throws 0Up {
        Object objG0H;
        boolean z;
        int iA00;
        int iA01;
        3DF r10;
        3DF r11;
        2Ib r8;
        csz.A0n(c4439MPo);
        1kA r6 = 1kA.A00();
        NTL ntl = r6.A00;
        if (ntl.E2A()) {
            1G5 r9 = 7Br.A1D();
            r9.element = c4439MPo;
            if (this.A09 == null) {
                throw 001.A0Q("Required value was null.");
            }
            C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
            C5224Mk3 c5224Mk3 = this.A06;
            if (c5224Mk3 != null) {
                c4697Ma5A02.A01 = c5224Mk3;
            }
            C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
            r9.element = c4439MPoA00;
            float fA01 = C5216Mju.A00.A01(c4439MPoA00, this.A08, this.A02);
            if (this.A08 == null || this.A09 == EnumC4154MDx.A03) {
                z = this.A02 < EnumC4133MDc.SIZE_96.sizeDip;
            }
            int i = this.A02;
            boolean zA1R = ANS.A1R(i, EnumC4133MDc.SIZE_24.sizeDip);
            MK2 mk2 = this.A0A;
            if (mk2 == null) {
                mk2 = null;
            } else if (!zA1R) {
                ((AbstractC5347Mmr) this).A00 = true;
                mk2 = null;
            }
            float fA00 = A00((C4439MPo) r9.element, this.A09, i);
            3DF r19 = A03((C4439MPo) r9.element, r6, this, fA00, C5216Mju.A00((C4439MPo) r9.element, this.A08, this.A09, this.A02));
            C5224Mk3 c5224Mk4 = this.A06;
            if (c5224Mk4 != null) {
                iA00 = ((C4439MPo) r9.element).A01(c5224Mk4);
            } else {
                iA00 = this.A02 < EnumC4133MDc.SIZE_96.sizeDip ? 0 : ((C4439MPo) r9.element).A00(1js.A2N);
            }
            1PS r5 = super.A02;
            MDL mdl = this.A08;
            EnumC4154MDx enumC4154MDx = this.A09;
            int i2 = this.A02;
            3DF r1 = A04(r6, mdl, enumC4154MDx, r19, r5, fA01, iA00, i2, i2);
            3DF r12 = r1;
            InterfaceC6722NSq interfaceC6722NSq = mk2 != null ? mk2.A00 : null;
            if (interfaceC6722NSq != null) {
                int i3 = this.A01;
                if (i3 == -1) {
                    i3 = this.A02;
                }
                3DF r13 = AbstractC4916Mdl.A01(r5, "FDSProfilePhotoWithBadge");
                r13.A26(r1);
                r13.A27(this.A0C);
                if (interfaceC6722NSq.DYl(i3) == null) {
                    r8 = interfaceC6722NSq.ASp((C4439MPo) r9.element, i3);
                } else {
                    2ZX r2 = 2ZX.A03;
                    r8 = interfaceC6722NSq.ASp((C4439MPo) r9.element, i3);
                    Float fDYl = interfaceC6722NSq.DYl(i3);
                    if (fDYl == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    float fFloatValue = fDYl.floatValue();
                    int i4 = this.A02;
                    if (mk2 == null) {
                        throw 001.A0Q("Required value was null.");
                    }
                    Integer num = mk2.A01;
                    csz.A0n(num);
                    if (num == 0Rv.A0C) {
                        r8.A0L();
                        float f = i4 - fFloatValue;
                        r8.A0s(f);
                        r8.A0r(f);
                    } else {
                        float f2 = fFloatValue / 2.0f;
                        float f3 = i4;
                        float fA02 = AbstractC4460MQl.A00(f3, f2, 0.0f + f2);
                        r8.A1k(r2);
                        r8.A0h((-1.0f) * (fFloatValue + fA02));
                        r8.A0m(fA02 > 0.0f ? fA02 : 0.0f);
                        r8.A0i(num == 0Rv.A00 ? 0.0f : f3 - (fFloatValue + 0.0f));
                    }
                }
                r13.A26(r8);
                iA01 = 0AL.A00(r5.A0B, 1.0f);
                r10 = r13;
            } else {
                if (this.A0C != null) {
                    3DF r14 = AbstractC4916Mdl.A01(r5, "FDSProfilePhotoWithOverlay");
                    r14.A26(r1);
                    r14.A27(this.A0C);
                    r12 = r14;
                }
                iA01 = 0;
                r10 = r12;
            }
            r10.A1o("android.widget.ImageView");
            if (this.A0D == null) {
                r10.A1m(A06(this));
                r11 = r10;
            } else {
                C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r5);
                2J8 r3 = 2J8.A02;
                int i5 = 44 - this.A02;
                r10.A1c(r3, i5 > 0 ? i5 / 2 : 0);
                c1839LHrA00.A04 = r10;
                c1839LHrA00.A06 = this.A0D;
                c1839LHrA00.A0A = A06(this);
                LGO lgo = new LGO(MDT.A05, r5);
                lgo.A01 = EnumC4056MAb.RECTANGLE;
                lgo.A01(fA00);
                c1839LHrA00.A0X(lgo);
                3DF r15 = r10;
                if (!z) {
                    r15 = r19;
                }
                ((AbstractC1820LGm) c1839LHrA00).A03 = r15;
                c1839LHrA00.A08 = null;
                3DF r16 = c1839LHrA00.A0W();
                r11 = r16;
                if (r16 == null) {
                    objG0H = null;
                }
            }
            r11.A1d(2J8.A04, this.A00 - iA01);
            r11.A0Q(0.0f);
            r11.A0R(0.0f);
            objG0H = r11;
        } else {
            objG0H = ntl.G0H("render_profile_photo_on_build", new L8U(3, c4439MPo, r6, r6, this));
        }
        return (3DF) objG0H;
    }

    @Override // X.LH3
    public void A0M(2J8 r4, int i) {
        int iA07 = 7Br.A07(r4, 0);
        if (iA07 == 5 || iA07 == 0) {
            this.A00 = i;
            return;
        }
        if (iA07 == 6) {
            this.A00 = i;
            super.A0M(2J8.A08, i);
        } else {
            if (iA07 != 8) {
                super.A0M(r4, i);
                return;
            }
            this.A00 = i;
            super.A0M(2J8.A03, i);
            super.A0M(2J8.A09, i);
            super.A0M(2J8.A08, i);
        }
    }

    @Override // X.LH3
    public void A0P(CharSequence charSequence) {
        this.A0F = charSequence;
    }

    public void A0V(String str) {
        if (str != null) {
            try {
                this.A04 = 09E.A04(str);
            } catch (SecurityException unused) {
                throw 0SF.A06("Invalid uri: ", str);
            }
        }
    }
}
