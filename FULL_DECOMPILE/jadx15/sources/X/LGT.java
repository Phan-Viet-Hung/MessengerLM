package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGT extends LH3 {
    public LI9 A00;
    public 1Jx A01;
    public Integer A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) throws 0Up {
        boolean z;
        3DF r7;
        1js r0;
        CharSequence charSequence;
        csz.A0q(c4439MPo, 0);
        if (this.A01 == null) {
            throw 001.A0P();
        }
        LI9 li9 = this.A00;
        if (li9 != null) {
            z = li9.A00 == EnumC4059MAe.BOTTOM;
        }
        1PS r3 = super.A02;
        if (li9 == null || (charSequence = li9.A02) == null) {
            r7 = null;
        } else {
            C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r3);
            c1826LGsA0I.A06 = charSequence;
            C5174MiE c5174MiEA0K = AbstractC5347Mmr.A0K(c1826LGsA0I, MEL.META3);
            c5174MiEA0K.A02(1js.A2C);
            AbstractC5347Mmr.A0a(c1826LGsA0I, c5174MiEA0K, MDF.A02);
            c1826LGsA0I.A0X(z ? 2J8.A09 : 2J8.A03, AbstractC4861Mcs.A00(69D.A13, r3));
            r7 = c1826LGsA0I.ASx(c4439MPo);
            if (r7 != null) {
                r7.A1y(4nZ.A00(r3.A0B));
            } else {
                r7 = null;
            }
        }
        float fA00 = AbstractC4861Mcs.A00(69D.A0e, r3);
        float fA01 = AbstractC4861Mcs.A00(69D.A14, r3);
        2pS r6 = 2pQ.A00(r3, 0);
        ((2Ik) r6).A04 = 2JR.A03;
        ((2Ik) r6).A02 = 2JS.A04;
        int iIntValue = this.A02.intValue();
        if (iIntValue == 0) {
            r0 = 1js.A2N;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            r0 = 1js.A0K;
        }
        r6.A0v(c4439MPo.A00(r0));
        r6.A0p(fA00);
        r6.A0q(fA01);
        3DF r1 = r7;
        if (z) {
            r1 = null;
        }
        r6.A26(r1);
        r6.A27(this.A01);
        if (!z) {
            r7 = null;
        }
        r6.A26(r7);
        4MF r5 = c4439MPo.A04;
        C1661L9c c1661L9cA0A = r5.A0A(5LO.A03);
        9BM r2 = 1Oi.A01(r3);
        2J8 r4 = 2J8.A09;
        r2.A06(r4, c1661L9cA0A.A00);
        r2.A07(r4, c4439MPo.A00((1js) c1661L9cA0A.A01));
        r6.A1H(r2.A01());
        AbstractC5181MiQ.A02(5eT.A04, r6, r3, r5.A08(4MH.A0T));
        return r6;
    }
}
