package X;

/* JADX INFO: renamed from: X.LGp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1823LGp extends LH3 {
    public C5077MgZ A00;
    public EnumC4250MHz A01;
    public NQI A02;
    public EnumC4151MDu A03;
    public 5nA A04;
    public CharSequence A05;
    public CharSequence A06;
    public boolean A07;

    public C1823LGp(1PS r2) {
        super(r2);
        this.A02 = MI0.A02;
        this.A01 = EnumC4250MHz.FILLED;
        this.A07 = true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x010d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:76:0x0140  */
    /* JADX WARN: Code duplicated, block: B:79:0x0163  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        C1661L9c c1661L9cA0A;
        float f;
        CharSequence charSequence;
        C1840LHs c1840LHs;
        1js r3;
        1js r4;
        3DF r9;
        1Jx r0;
        CharSequence charSequence2;
        MDT mdt;
        3DF r1;
        1js r2;
        csz.A0q(c4439MPo, 0);
        C5077MgZ c5077MgZ = this.A00;
        if (c5077MgZ == null) {
            throw 001.A0Q("Required value was null.");
        }
        EnumC4151MDu enumC4151MDu = this.A03;
        if (enumC4151MDu == null) {
            throw 001.A0Q("Required value was null.");
        }
        NQI nqi = this.A02;
        if (nqi == null) {
            throw 001.A0Q("Required value was null.");
        }
        1PS r5 = super.A02;
        4MF r6 = 4MF.A01(r5);
        float fA03 = r6.A03(enumC4151MDu.sizeToken);
        MI0 mi0 = (MI0) nqi;
        5LO r7 = mi0.outerBorder;
        if (r7 != null) {
            c1661L9cA0A = r6.A0A(r7);
            float f2 = c1661L9cA0A != null ? c1661L9cA0A.A00 : 0.0f;
            f = (f2 * 2.0f) + fA03;
            charSequence = this.A06;
            if (charSequence != null || (enumC4151MDu != EnumC4151MDu.A07 && enumC4151MDu != EnumC4151MDu.A06 && enumC4151MDu != EnumC4151MDu.A04)) {
                charSequence = null;
            }
            c1840LHs = new C1840LHs(r5);
            ((AbstractC1819LGl) c1840LHs).A02 = c5077MgZ;
            c1840LHs.A0W(this.A01);
            EnumC4248MHx enumC4248MHx = enumC4151MDu.iconSize;
            csz.A0q(enumC4248MHx, 0);
            ((AbstractC1819LGl) c1840LHs).A03 = enumC4248MHx;
            ((AbstractC1819LGl) c1840LHs).A01 = (int) fA03;
            if (this.A07) {
                r3 = mi0.iconColor;
            } else {
                r3 = mi0.disabledIconColor;
            }
            c1840LHs.A07 = new C5224Mk3(r3);
            if (this.A07) {
                r4 = mi0.containerColor;
            } else {
                r4 = mi0.disabledContainerColor;
            }
            c1840LHs.A05 = new C5224Mk3(r4);
            c1840LHs.A0S("FDSContainedIconButton");
            if (c1661L9cA0A != null) {
                float f3 = c1661L9cA0A.A00;
                1js r8 = (1js) c1661L9cA0A.A01;
                csz.A0f(r8);
                ((AbstractC1819LGl) c1840LHs).A00 = f3;
                c1840LHs.A04 = r8;
            }
            r9 = c1840LHs.ASx(c4439MPo);
            if (r9 != null && f < 44.0f) {
                r9.A1c(2J8.A02, (44.0f - f) / 2.0f);
            }
            C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r5);
            if (r9 != null) {
                r9.A1x(this.A07);
                r0 = r9.A22();
            } else {
                r0 = null;
            }
            AbstractC1820LGm abstractC1820LGmA0V = c1839LHrA00.A0V(r0);
            abstractC1820LGmA0V.A06 = this.A07 ? this.A04 : null;
            charSequence2 = this.A05;
            if (charSequence2 == null) {
                charSequence2 = this.A06;
            }
            abstractC1820LGmA0V.A0A = charSequence2;
            AbstractC5347Mmr.A0Z(abstractC1820LGmA0V);
            if (nqi != MI0.A0D || nqi == MI0.A0B || nqi == MI0.A0G || nqi == MI0.A07 || nqi == MI0.A04) {
                mdt = MDT.A07;
            } else if (nqi == MI0.A0C || nqi == MI0.A0A || nqi == MI0.A0F || nqi == MI0.A06) {
                mdt = MDT.A04;
            } else {
                csz.A0n(r5);
                mdt = MDT.A06;
            }
            LGO lgo = new LGO(mdt, r5);
            lgo.A01 = EnumC4056MAb.CIRCULAR;
            abstractC1820LGmA0V.A0X(lgo);
            abstractC1820LGmA0V.A0D = "android.widget.Button";
            r1 = abstractC1820LGmA0V.A0W();
            if (charSequence == null) {
                return r1;
            }
            2pS r10 = 2pQ.A00(r5, 0);
            ((2Ik) r10).A03 = 2JS.A04;
            r10.A26(r1);
            C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r5);
            c1826LGsA0I.A06 = charSequence;
            C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGsA0I, MEL.BODY4);
            c5174MiEA0K.A0C = 0Rv.A0C;
            c5174MiEA0K.A0B = 0Rv.A01;
            c5174MiEA0K.A03(MDF.A02);
            if (this.A07) {
                r2 = mi0.labelColor;
            } else {
                r2 = mi0.disabledLabelColor;
            }
            c5174MiEA0K.A02(r2);
            c5174MiEA0K.A01 = 2;
            c1826LGsA0I.A04 = c5174MiEA0K.A01();
            c1826LGsA0I.A0X(2J8.A09, AbstractC4861Mcs.A00(69D.A0z, r5));
            AbstractC5347Mmr.A0T(c1826LGsA0I, 2);
            r10.A26(c1826LGsA0I.ASx(c4439MPo));
            return r10;
        }
        c1661L9cA0A = null;
        f = (f2 * 2.0f) + fA03;
        charSequence = this.A06;
        if (charSequence != null) {
            charSequence = null;
        } else {
            charSequence = null;
        }
        c1840LHs = new C1840LHs(r5);
        ((AbstractC1819LGl) c1840LHs).A02 = c5077MgZ;
        c1840LHs.A0W(this.A01);
        EnumC4248MHx enumC4248MHx2 = enumC4151MDu.iconSize;
        csz.A0q(enumC4248MHx2, 0);
        ((AbstractC1819LGl) c1840LHs).A03 = enumC4248MHx2;
        ((AbstractC1819LGl) c1840LHs).A01 = (int) fA03;
        if (this.A07) {
            r3 = mi0.iconColor;
        } else {
            r3 = mi0.disabledIconColor;
        }
        c1840LHs.A07 = new C5224Mk3(r3);
        if (this.A07) {
            r4 = mi0.containerColor;
        } else {
            r4 = mi0.disabledContainerColor;
        }
        c1840LHs.A05 = new C5224Mk3(r4);
        c1840LHs.A0S("FDSContainedIconButton");
        if (c1661L9cA0A != null) {
            float f4 = c1661L9cA0A.A00;
            1js r11 = (1js) c1661L9cA0A.A01;
            csz.A0f(r11);
            ((AbstractC1819LGl) c1840LHs).A00 = f4;
            c1840LHs.A04 = r11;
        }
        r9 = c1840LHs.ASx(c4439MPo);
        if (r9 != null) {
            r9.A1c(2J8.A02, (44.0f - f) / 2.0f);
        }
        C1839LHr c1839LHrA01 = AbstractC4471MQw.A00(r5);
        if (r9 != null) {
            r9.A1x(this.A07);
            r0 = r9.A22();
        } else {
            r0 = null;
        }
        AbstractC1820LGm abstractC1820LGmA0V2 = c1839LHrA01.A0V(r0);
        abstractC1820LGmA0V2.A06 = this.A07 ? this.A04 : null;
        charSequence2 = this.A05;
        if (charSequence2 == null) {
            charSequence2 = this.A06;
        }
        abstractC1820LGmA0V2.A0A = charSequence2;
        AbstractC5347Mmr.A0Z(abstractC1820LGmA0V2);
        if (nqi != MI0.A0D) {
            mdt = MDT.A07;
        } else {
            mdt = MDT.A07;
        }
        LGO lgo2 = new LGO(mdt, r5);
        lgo2.A01 = EnumC4056MAb.CIRCULAR;
        abstractC1820LGmA0V2.A0X(lgo2);
        abstractC1820LGmA0V2.A0D = "android.widget.Button";
        r1 = abstractC1820LGmA0V2.A0W();
        if (charSequence == null) {
            return r1;
        }
        2pS r12 = 2pQ.A00(r5, 0);
        ((2Ik) r12).A03 = 2JS.A04;
        r12.A26(r1);
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r5);
        c1826LGsA0I2.A06 = charSequence;
        C5174MiE c5174MiEA0K2 = AbstractC5347Mmr.A0K(c1826LGsA0I2, MEL.BODY4);
        c5174MiEA0K2.A0C = 0Rv.A0C;
        c5174MiEA0K2.A0B = 0Rv.A01;
        c5174MiEA0K2.A03(MDF.A02);
        if (this.A07) {
            r2 = mi0.labelColor;
        } else {
            r2 = mi0.disabledLabelColor;
        }
        c5174MiEA0K2.A02(r2);
        c5174MiEA0K2.A01 = 2;
        c1826LGsA0I2.A04 = c5174MiEA0K2.A01();
        c1826LGsA0I2.A0X(2J8.A09, AbstractC4861Mcs.A00(69D.A0z, r5));
        AbstractC5347Mmr.A0T(c1826LGsA0I2, 2);
        r12.A26(c1826LGsA0I2.ASx(c4439MPo));
        return r12;
    }

    @Override // X.LH3
    public void A0P(CharSequence charSequence) {
        this.A05 = charSequence;
    }
}
