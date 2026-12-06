package X;

/* JADX INFO: renamed from: X.LGh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1815LGh extends LH3 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C4562MUn A04;
    public NU0 A05;
    public NU0 A06;
    public Integer A07;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        3DF r0;
        csz.A0n(c4439MPo);
        NU0 nu0 = this.A06;
        NU0 nu1 = this.A05;
        3DF r6 = null;
        if (nu0 == null) {
            if (nu1 == null) {
                return null;
            }
            nu1.EFd(2J8.A09, this.A03);
            nu1.EFd(2J8.A03, this.A00);
            nu1.EFd(2J8.A08, this.A02);
            nu1.EFd(2J8.A04, this.A01);
            return nu1.ASx(c4439MPo);
        }
        if (nu1 == null) {
            throw 001.A0P();
        }
        1PW r2 = super.A03;
        1PS r3 = super.A02;
        int iA03 = r2.A03(AbstractC4861Mcs.A00(69D.A0G, r3) / 2.0f);
        NU0 nu2 = this.A05;
        EnumC4139MDi enumC4139MDiDYn = nu2 != null ? nu2.DYn() : null;
        EnumC4139MDi enumC4139MDi = EnumC4139MDi.A03;
        boolean zA1W = 001.A1W(enumC4139MDiDYn, enumC4139MDi);
        NU0 nu3 = this.A06;
        int i = (nu3 == null || nu3.DYn() != enumC4139MDi) ? 0 : 1;
        5T1 r4 = this.A07 == 0Rv.A00 ? AbstractC4916Mdl.A01(r3, "FDSButtonGroup") : 2pQ.A01(r3, "FDSButtonGroup");
        r4.A1d(2J8.A09, this.A03 - iA03);
        r4.A1d(2J8.A03, this.A00 - iA03);
        r4.A1d(2J8.A08, this.A02 - iA03);
        r4.A1d(2J8.A04, this.A01 - iA03);
        r4.A0H();
        r4.A0R(0.0f);
        NU0 nu4 = this.A05;
        if (nu4 != null) {
            nu4.EFd(2J8.A02, iA03);
            nu4.EIr(zA1W ? 45.0f : 0.0f);
            nu4.Aqo(i ^ 1);
            r0 = nu4.ASx(c4439MPo);
        } else {
            r0 = null;
        }
        r4.A23(r0);
        NU0 nu5 = this.A06;
        if (nu5 != null) {
            nu5.EFd(2J8.A02, iA03);
            nu5.EIr(i != 0 ? 45 : 0);
            nu5.Aqo(!zA1W ? 1 : 0);
            r6 = nu5.ASx(c4439MPo);
        }
        r4.A23(r6);
        ((2Ik) r4).A05 = (!zA1W || i == 0) ? 5tT.A02 : 5tT.A03;
        return r4;
    }

    @Override // X.LH3
    public void A0M(2J8 r3, int i) {
        csz.A0n(r3);
        2J8 r1 = 2J8.A02;
        if (r3 == r1 || r3 == 2J8.A05 || r3 == 2J8.A06 || r3 == 2J8.A08) {
            this.A02 = i;
        }
        if (r3 == r1 || r3 == 2J8.A05 || r3 == 2J8.A07 || r3 == 2J8.A04) {
            this.A01 = i;
        }
        if (r3 == r1 || r3 == 2J8.A0A || r3 == 2J8.A09) {
            this.A03 = i;
        }
        if (r3 == r1 || r3 == 2J8.A0A || r3 == 2J8.A03) {
            this.A00 = i;
        }
    }
}
