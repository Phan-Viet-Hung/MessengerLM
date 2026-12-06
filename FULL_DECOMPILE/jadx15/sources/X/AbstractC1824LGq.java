package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.LGq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1824LGq extends LH3 {
    public C5077MgZ A00;
    public EnumC4250MHz A01;
    public EnumC4149MDs A02;
    public EnumC4150MDt A03;
    public C4564MUp A04;
    public MCB A05;
    public 5nA A06;
    public boolean A07;
    public boolean A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public CharSequence A0D;

    public AbstractC1824LGq(1PS r2) {
        super(r2);
        this.A02 = EnumC4149MDs.A07;
        this.A01 = EnumC4250MHz.FILLED;
        this.A03 = EnumC4150MDt.A04;
        this.A08 = true;
        this.A04 = C4564MUp.A00;
        this.A05 = MCB.ON_SURFACE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:17:0x00a4  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) throws 0Up {
        MDT mdt;
        LGO lgo;
        5nA r7;
        csz.A0q(c4439MPo, 0);
        EnumC4149MDs enumC4149MDs = this.A02;
        EnumC4248MHx enumC4248MHx = enumC4149MDs.iconSize;
        float f = enumC4149MDs.pressedStateSize;
        1PW r2 = super.A03;
        csz.A0q(enumC4248MHx, 0);
        int iA03 = r2.A03((f - enumC4248MHx.mSizeDp) / 2.0f);
        C5050Mg3 c5050Mg3 = C5050Mg3.A00;
        1js r1 = c5050Mg3.A00(this.A03, this.A05, true);
        1PS r8 = super.A02;
        C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r8);
        C5077MgZ c5077MgZ = this.A00;
        if (c5077MgZ == null) {
            throw 001.A0P();
        }
        csz.A0n(c5077MgZ);
        ((AbstractC1828LGu) c1843LHwA0F).A01 = c5077MgZ;
        EnumC4250MHz enumC4250MHz = this.A01;
        if (enumC4250MHz == null) {
            enumC4250MHz = EnumC4250MHz.FILLED;
        }
        c1843LHwA0F.A0Z(enumC4250MHz);
        c1843LHwA0F.A0Y(enumC4248MHx);
        if (!this.A08) {
            r1 = c5050Mg3.A00(this.A03, this.A05, false);
        }
        c1843LHwA0F.A0a(r1);
        MCB mcb = this.A05;
        csz.A0q(mcb, 0);
        c1843LHwA0F.A05 = mcb;
        c1843LHwA0F.A06 = this.A07;
        c1843LHwA0F.A0H(f);
        c1843LHwA0F.A0G(f);
        2J8 r12 = 2J8.A09;
        c1843LHwA0F.A0M(r12, this.A0C - iA03);
        2J8 r11 = 2J8.A03;
        c1843LHwA0F.A0M(r11, this.A09 - iA03);
        2J8 r10 = 2J8.A08;
        c1843LHwA0F.A0M(r10, this.A0B - iA03);
        2J8 r9 = 2J8.A04;
        c1843LHwA0F.A0M(r9, this.A0A - iA03);
        3DF r6 = c1843LHwA0F.ASx(c4439MPo);
        int iOrdinal = this.A05.ordinal();
        if (iOrdinal == 2) {
            mdt = MDT.A07;
            lgo = new LGO(mdt, r8);
        } else {
            if (iOrdinal != 1) {
                switch (this.A03.ordinal()) {
                    case 0:
                    case TonePalette.NEUTRAL /* 1 */:
                    case 6:
                    case 7:
                        lgo = AbstractC5347Mmr.A0E(r8);
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    case 3:
                        mdt = MDT.A07;
                        lgo = new LGO(mdt, r8);
                        break;
                    case 4:
                    case 5:
                        break;
                    default:
                        throw 18k.A1A();
                }
            }
            mdt = MDT.A04;
            lgo = new LGO(mdt, r8);
        }
        lgo.A01 = EnumC4056MAb.CIRCULAR;
        if (this.A02 == EnumC4149MDs.A06) {
            if (r6 != null) {
                int iA04 = r2.A03((44.0f - enumC4248MHx.mSizeDp) / 2.0f);
                2JS r3 = 2JS.A04;
                r6.A1X(r3);
                r6.A1x(this.A08);
                r6.A1c(2J8.A0A, 4.5f);
                r7 = this.A08 ? this.A06 : null;
                CharSequence charSequence = this.A0D;
                5T1 r4 = AbstractC4916Mdl.A00(r8);
                ((2Ik) r4).A04 = 2JR.A03;
                ((2Ik) r4).A02 = r3;
                r4.A0f(44.0f);
                r4.A0S(44.0f);
                C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r8);
                c1839LHrA00.A04 = r6;
                c1839LHrA00.A06 = r7;
                c1839LHrA00.A0A = charSequence;
                c1839LHrA00.A0X(lgo);
                ((AbstractC1820LGm) c1839LHrA00).A03 = r4;
                c1839LHrA00.A0D = "android.widget.Button";
                r4.A26(c1839LHrA00.A0W());
                r4.A1d(r12, this.A0C - iA04);
                r4.A1d(r11, this.A09 - iA04);
                r4.A1d(r10, this.A0B - iA04);
                r4.A1d(r9, this.A0A - iA04);
                return r4;
            }
        } else if (r6 != null) {
            r6.A1x(this.A08);
            EnumC4149MDs enumC4149MDs2 = this.A02;
            r7 = this.A08 ? this.A06 : null;
            CharSequence charSequence2 = this.A0D;
            if (enumC4149MDs2 != null) {
                float f2 = enumC4149MDs2.pressedStateSize;
                if (f2 < 44.0f) {
                    r6.A1c(2J8.A02, Math.max(0.0f, (44.0f - f2) / 2.0f));
                }
            }
            C1839LHr c1839LHrA01 = AbstractC4471MQw.A00(r8);
            c1839LHrA01.A04 = r6;
            c1839LHrA01.A06 = r7;
            c1839LHrA01.A0A = charSequence2;
            c1839LHrA01.A0X(lgo);
            c1839LHrA01.A0D = "android.widget.Button";
            return c1839LHrA01.A0W();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.LH3
    public void A0M(2J8 r2, int i) {
        switch (4HW.A03(r2)) {
            case TonePalette.NEUTRAL /* 1 */:
                this.A0C = i;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                super.A0M(r2, i);
                break;
            case 3:
                this.A09 = i;
                break;
            case 4:
                this.A0B = i;
                break;
            case 5:
                this.A0A = i;
                break;
            case 6:
                this.A0B = i;
                this.A0A = i;
                break;
            case 7:
                this.A0C = i;
                this.A09 = i;
                break;
            case 8:
                this.A0C = i;
                this.A09 = i;
                this.A0B = i;
                this.A0A = i;
                break;
        }
    }

    @Override // X.LH3
    public void A0P(CharSequence charSequence) {
        this.A0D = charSequence;
    }

    public final void A0V(ady adyVar) {
        csz.A0n(adyVar);
        C5077MgZ c5077MgZA0A = A0A(adyVar);
        if (c5077MgZA0A == null) {
            ((AbstractC5347Mmr) this).A00 = true;
            c5077MgZA0A = null;
        }
        this.A00 = c5077MgZA0A;
    }
}
