package X;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.LGw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1830LGw extends LH3 {
    public int A00;
    public MWK A01;
    public MJX A02;
    public MWL A03;
    public EnumC4130MCz A04;
    public MD0 A05;
    public C5224Mk3 A06;
    public EnumC4090MBk A07;
    public LI7 A08;
    public LI8 A09;
    public LI9 A0A;
    public 5nA A0B;
    public Integer A0C;
    public Integer A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;

    public static final C5174MiE A00(AbstractC1830LGw abstractC1830LGw, Integer num, boolean z) {
        1js r1;
        CharSequence charSequence;
        Integer num2 = abstractC1830LGw.A0D;
        Integer num3 = 0Rv.A01;
        if (!z) {
            r1 = num2 == num3 ? 1js.A0j : 1js.A0i;
        } else {
            if (num2 != num3) {
                return null;
            }
            int iIntValue = num.intValue();
            r1 = (iIntValue == 0 || !(iIntValue != 1 || (charSequence = abstractC1830LGw.A0A.A02) == null || charSequence.length() == 0)) ? 1js.A1i : 1js.A2D;
        }
        C5174MiE c5174MiEA00 = C5174MiE.A00();
        c5174MiEA00.A02(r1);
        return c5174MiEA00;
    }

    public static final 2pS A01(1Jx r4, 1PS r5, int i) {
        if (r4 == null) {
            return null;
        }
        float fA00 = AbstractC4861Mcs.A00(69D.A0w, r5);
        2pS r3 = 2pQ.A00(r5, 0);
        r3.A27(r4);
        r3.A0D();
        ((2Ik) r3).A04 = 2JR.A03;
        r3.A0Q(0.0f);
        r3.A0R(0.0f);
        r3.A0k(fA00);
        r3.A0Y(i - (2.0f * fA00));
        return r3;
    }

    public static final 3DF A02(C4439MPo c4439MPo, 1kA r5, C1829LGv c1829LGv, 1PS r7) {
        Object objG0G;
        float fA00 = AbstractC4861Mcs.A00(69D.A0y, r7);
        NTL ntl = r5.A00;
        if (ntl.E2A()) {
            c1829LGv.AAd(2JS.A04);
            c1829LGv.A0L(2J8.A09, fA00);
            c1829LGv.A0L(2J8.A03, fA00);
            c1829LGv.A0F();
            LH3.A08(c1829LGv).A0R(1.0f);
            ((2Ik) c1829LGv.A0G).A04 = 2JR.A03;
            c1829LGv.A0b(null);
            c1829LGv.A0b(null);
            objG0G = c1829LGv.ASx(c4439MPo);
        } else {
            objG0G = ntl.G0G("render_content_text_layout", new NLM(c4439MPo, r5, c1829LGv, fA00));
        }
        return (3DF) objG0G;
    }

    public static final 2Ik A03(MWK mwk, EnumC4130MCz enumC4130MCz, C4439MPo c4439MPo, 1PS r8, int i) {
        if (mwk != null) {
            boolean zA1T = 001.A1T(enumC4130MCz.alignment);
            float fA00 = AbstractC4861Mcs.A00(69D.A0x, r8);
            InterfaceC6740NTi interfaceC6740NTi = mwk.A00;
            if (interfaceC6740NTi != null) {
                if (!zA1T) {
                    interfaceC6740NTi.EFa(2J8.A04, fA00);
                }
                3DF r0 = interfaceC6740NTi.ASx(c4439MPo);
                1Jx r4 = r0 != null ? r0.A22() : null;
                if (!zA1T) {
                    return A01(r4, r8, i);
                }
                2pS r1 = 2pQ.A00(r8, 0);
                r1.A0m(fA00);
                ((2Ik) r1).A04 = enumC4130MCz.alignment;
                r1.A0Q(0.0f);
                r1.A0R(0.0f);
                r1.A27(r4);
                return r1;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    public static final 2Ik A04(MJX mjx, MWL mwl, MD0 md0, C4439MPo c4439MPo, 1PS r12, int i) {
        InterfaceC6740NTi interfaceC6740NTi;
        2J8 r2;
        5T1 r1;
        InterfaceC6740NTi interfaceC6740NTi2;
        1Jx r6 = null;
        if (mwl == null || (interfaceC6740NTi = mwl.A00) == null) {
            return null;
        }
        float fA00 = AbstractC4861Mcs.A00(69D.A0x, r12);
        float f = md0.alignment == null ? fA00 : 0.0f;
        if (mjx == null || (interfaceC6740NTi2 = mjx.A00) == null) {
            r2 = 2J8.A08;
            interfaceC6740NTi.EFa(r2, f);
            r1 = interfaceC6740NTi.ASx(c4439MPo);
            if (r1 != null) {
            }
            if (md0.alignment == null) {
                return A01(r6, r12, i);
            }
            2pS r3 = 2pQ.A00(r12, 0);
            r3.A1Y(r2, fA00);
            ((2Ik) r3).A04 = md0.alignment;
            r3.A0Q(0.0f);
            r3.A0R(0.0f);
            r3.A27(r6);
            return r3;
        }
        r1 = AbstractC4916Mdl.A00(r12);
        r2 = 2J8.A08;
        r1.A1Y(r2, f);
        r1.A26(interfaceC6740NTi.ASx(c4439MPo));
        interfaceC6740NTi2.EFa(r2, AbstractC4861Mcs.A00(69D.A0l, r12));
        r1.A26(interfaceC6740NTi2.ASx(c4439MPo));
        r6 = r1.A22();
        if (md0.alignment == null) {
            return A01(r6, r12, i);
        }
        2pS r4 = 2pQ.A00(r12, 0);
        r4.A1Y(r2, fA00);
        ((2Ik) r4).A04 = md0.alignment;
        r4.A0Q(0.0f);
        r4.A0R(0.0f);
        r4.A27(r6);
        return r4;
    }

    public static final 5T1 A05(AbstractC1830LGw abstractC1830LGw, C4439MPo c4439MPo, 1kA r24, C1829LGv c1829LGv) {
        2Km r7;
        Object objG0G;
        boolean z;
        Object objG0G2;
        3DF r21;
        String str;
        InterfaceC6740NTi interfaceC6740NTi;
        Object objG0G3;
        3DF r1;
        2JV r13;
        NTL ntl = r24.A00;
        boolean zE2A = ntl.E2A();
        3DF r6 = (3DF) (zE2A ? A02(c4439MPo, r24, c1829LGv, ((LH3) abstractC1830LGw).A02) : ntl.G0G("render_content", new L7M(abstractC1830LGw, c4439MPo, r24, c1829LGv, 1)));
        if (abstractC1830LGw.A0G) {
            1PS r2 = ((LH3) abstractC1830LGw).A02;
            MWK mwk = abstractC1830LGw.A01;
            float fA00 = AbstractC4861Mcs.A00(69D.A0f, r2);
            ColorDrawable colorDrawableA08 = Fv3.A08(c4439MPo.A00(1js.A0l));
            1Rt r8 = 2QL.A06(2QL.A08(2H1.A02(2H1.A09(1Rt.A02, 9221401712017801217L)), Fv8.A0o()));
            long jA03 = Fv3.A03(fA00);
            if (mwk != null) {
                fA00 = 0.0f;
            }
            r7 = Fv7.A0e(colorDrawableA08, Fv6.A0d(r8, Fv7.A0w(fA00), jA03));
        } else {
            r7 = null;
        }
        if (zE2A) {
            objG0G = A04(abstractC1830LGw.A02, abstractC1830LGw.A03, abstractC1830LGw.A05, c4439MPo, ((LH3) abstractC1830LGw).A02, abstractC1830LGw.A00);
        } else {
            objG0G = ntl.G0G("render_right_add_on", C6569NMr.A03(c4439MPo, abstractC1830LGw, 17));
        }
        3DF r9 = (3DF) objG0G;
        MWK mwk2 = abstractC1830LGw.A01;
        if ((mwk2 != null ? mwk2.A00 : null) == null) {
            z = false;
            r21 = null;
        } else {
            z = true;
            if (zE2A) {
                if (mwk2 == null || (interfaceC6740NTi = mwk2.A00) == null) {
                    str = "null_addon";
                } else if (interfaceC6740NTi instanceof LI1) {
                    str = "profile_photo";
                } else if (interfaceC6740NTi instanceof C1844LHx) {
                    str = "icon";
                } else {
                    str = interfaceC6740NTi instanceof C1841LHt ? "contained_icon" : null;
                }
                r24.A01("list_cell_left_add_on_type", String.valueOf(str));
                objG0G2 = A03(abstractC1830LGw.A01, abstractC1830LGw.A04, c4439MPo, ((LH3) abstractC1830LGw).A02, abstractC1830LGw.A00);
            } else {
                objG0G2 = ntl.G0G("render_left_add_on", new C6571NMt(abstractC1830LGw, c4439MPo, r24, 5));
            }
            r21 = (3DF) objG0G2;
        }
        1G5 r5 = 7Br.A1D();
        if (zE2A) {
            1PS r11 = ((LH3) abstractC1830LGw).A02;
            5T1 r3 = AbstractC4916Mdl.A01(r11, "FDSListCell");
            r3.A0p(AbstractC4861Mcs.A00(69D.A0f, r11));
            r3.A0g(100.0f);
            r3.A0Y(abstractC1830LGw.A00);
            r3.A1y(abstractC1830LGw.A0B != null);
            r3.A11(0);
            ((2Ik) r3).A02 = 2JS.A07;
            r3.A27(r21 != null ? r21.A22() : null);
            if (abstractC1830LGw.A0G && z) {
                1Rt r14 = 2H1.A08(1Rt.A02, 100.0f);
                ArrayList arrayListA0z = 001.A0z();
                if (r6 != null) {
                    AbstractC1602L6v.A1I(r6, arrayListA0z);
                }
                if (r9 != null) {
                    AbstractC1602L6v.A1I(r9, arrayListA0z);
                }
                if (r7 != null) {
                    arrayListA0z.add(r7);
                }
                r13 = new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } else {
                r13 = r6 != null ? r6.A22() : null;
            }
            r3.A27(r13);
            r3.A27(((abstractC1830LGw.A0G && z) || r9 == null) ? null : r9.A22());
            if (abstractC1830LGw.A0G && z) {
                r7 = null;
            }
            r3.A27(r7);
            r3.A1I(abstractC1830LGw.A0B);
            r3.A1q("fds_list_cell");
            objG0G3 = r3;
        } else {
            objG0G3 = ntl.G0G("render_left_main_row", new NMT(0, r6, r21, r9, abstractC1830LGw, r7, z));
        }
        r5.element = objG0G3;
        if (abstractC1830LGw.A0C == 0Rv.A01) {
            if (zE2A) {
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                C5224Mk3 c5224Mk3 = abstractC1830LGw.A06;
                if (c5224Mk3 == null) {
                    c5224Mk3 = c4439MPo.A01;
                }
                gradientDrawableA09.setColor(c4439MPo.A01(c5224Mk3));
                1PS r4 = ((LH3) abstractC1830LGw).A02;
                AbstractC1601L6u.A1F(gradientDrawableA09, 4MF.A01(r4), 4MH.A0Q, r4);
                r1 = (3DF) r5.element;
                r1.A1D(gradientDrawableA09);
            } else {
                ntl.G0G("render_inset_drawable", C6571NMt.A02(r5, c4439MPo, abstractC1830LGw, 6));
            }
            Object obj = r5.element;
            csz.A0Z(obj);
            return (5T1) obj;
        }
        r1 = (3DF) objG0G3;
        C5224Mk3 c5224Mk4 = abstractC1830LGw.A06;
        if (c5224Mk4 == null) {
            c5224Mk4 = c4439MPo.A01;
        }
        r1.A0v(c4439MPo.A01(c5224Mk4));
        r5.element = r1;
        Object obj2 = r5.element;
        csz.A0Z(obj2);
        return (5T1) obj2;
    }

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        CharSequence charSequence;
        Object objG0G;
        Object objG0G2;
        csz.A0q(c4439MPo, 0);
        1kA r4 = 1kA.A00();
        C4697Ma5 c4697Ma5A02 = c4439MPo.A02();
        c4697Ma5A02.A02 = this.A07;
        c4697Ma5A02.A01 = new C5224Mk3(1js.A2N);
        C4439MPo c4439MPoA00 = c4697Ma5A02.A00();
        NTL ntl = r4.A00;
        boolean zE2A = ntl.E2A();
        String str = null;
        0Li r0 = (0Li) (zE2A ? new 0Li((Object) null, (Object) null, (Object) null) : ntl.G0G("render_text_layout", new C6571NMt(this, c4439MPoA00, r4, 7)));
        3DF r10 = (3DF) r0.first;
        3DF r13 = (3DF) r0.second;
        3DF r14 = (3DF) r0.third;
        CharSequence charSequence2 = this.A09.A02;
        if ((charSequence2 == null || charSequence2.length() == 0) && ((charSequence = this.A08.A02) == null || charSequence.length() == 0)) {
            ((AbstractC5347Mmr) this).A00 = true;
        }
        if (zE2A) {
            1PS r1 = super.A02;
            csz.A0n(r1);
            C1829LGv c1829LGv = new C1829LGv(r1);
            EnumC4090MBk enumC4090MBk = c4439MPoA00.A02;
            if (enumC4090MBk == null) {
                enumC4090MBk = EnumC4090MBk.LEVEL_3;
            }
            Resources resourcesA0A = AbstractC5347Mmr.A0A(this, enumC4090MBk, c1829LGv, r1);
            MZs mZs = new MZs();
            mZs.A01 = r13 != null ? r13.A22() : null;
            mZs.A03 = 2JR.A08;
            c1829LGv.A02 = mZs;
            C5174MiE c5174MiEA0J = AbstractC5347Mmr.A0J(this, c1829LGv);
            if (c5174MiEA0J != null) {
                AbstractC5347Mmr.A0N(resourcesA0A, this, c5174MiEA0J);
            } else {
                c5174MiEA0J = C5174MiE.A00();
                AbstractC5347Mmr.A0N(resourcesA0A, this, c5174MiEA0J);
            }
            c1829LGv.A0Z(c5174MiEA0J);
            MZs mZsA0H = AbstractC5347Mmr.A0H(resourcesA0A, this, new MZs(), c1829LGv, r10 != null ? r10.A22() : null);
            mZsA0H.A00 = r14 != null ? r14.A22() : null;
            c1829LGv.A03 = mZsA0H;
            C5174MiE c5174MiEA00 = A00(this, 0Rv.A0C, this.A0F);
            objG0G = c1829LGv;
            if (c5174MiEA00 != null) {
                c1829LGv.A0F.A04(c5174MiEA00.A01());
                objG0G = c1829LGv;
            }
        } else {
            objG0G = ntl.G0G("render_text_pairing", new C6554NMc(0, r10, c4439MPoA00, this, r13, r14));
        }
        C1829LGv c1829LGv2 = (C1829LGv) objG0G;
        if (zE2A) {
            5T1 r6 = A05(this, c4439MPoA00, r4, c1829LGv2);
            r6.A1x(this.A0F);
            objG0G2 = r6;
        } else {
            objG0G2 = ntl.G0G("render_layout", new L7M(this, c4439MPoA00, r4, c1829LGv2, 2));
        }
        csz.A0c(objG0G2);
        3DF r7 = (3DF) objG0G2;
        1PS r5 = super.A02;
        if (4nZ.A01(r5.A0B, true)) {
            r7.A1v(false);
        }
        AbstractC1820LGm abstractC1820LGm = (AbstractC1820LGm) (zE2A ? AbstractC4471MQw.A00(r5) : ntl.G0G("render_pressed_state", C6557NMf.A02(this, 72)));
        abstractC1820LGm.A04 = r7;
        abstractC1820LGm.A06 = this.A0B;
        abstractC1820LGm.A0A = 2Jt.A03(new CharSequence[]{this.A09.A02, this.A08.A02, this.A0A.A02});
        if (this.A0B != null && (str = this.A0E) == null) {
            str = "android.widget.Button";
        }
        abstractC1820LGm.A0D = str;
        LGO lgoA0E = AbstractC5347Mmr.A0E(r5);
        lgoA0E.A01 = EnumC4056MAb.RECTANGLE;
        abstractC1820LGm.A0X(lgoA0E);
        abstractC1820LGm.A08 = null;
        return abstractC1820LGm.A0W();
    }

    public final void A0V(int i) {
        String strA0M = AbstractC5347Mmr.A0M(this, i);
        if (strA0M != null) {
            LI5 li5 = new LI5();
            li5.A02 = strA0M;
            li5.A03 = true;
            this.A09 = new LI8(li5);
        }
    }

    public final void A0W(LI4 li4) {
        if (li4 != null) {
            this.A08 = new LI7(li4);
        }
    }

    public final void A0X(CharSequence charSequence) {
        if (charSequence != null) {
            LI4 li4 = new LI4();
            li4.A02 = charSequence;
            this.A08 = new LI7(li4);
        }
    }

    public final void A0Y(CharSequence charSequence) {
        if (charSequence != null) {
            LI5 li5 = new LI5();
            li5.A02 = charSequence;
            this.A09 = new LI8(li5);
        }
    }

    public final void A0Z(CharSequence charSequence) {
        if (charSequence != null) {
            LI6 li6 = new LI6();
            li6.A02 = charSequence;
            this.A0A = new LI9(li6);
        }
    }
}
