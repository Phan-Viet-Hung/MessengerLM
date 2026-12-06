package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHA extends AbstractC3495Ltz {
    public EnumC4110MCf A00;
    public C1836LHj A01;
    public Integer A02;
    public Integer A03;
    public boolean A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r15, MM5 mm5) throws 0Up {
        float fA03;
        1js r0;
        1js r1;
        boolean zA1Q = 18m.A1Q(r15, mm5);
        4MF r2 = mm5.A00();
        float fA04 = r2.A03(this.A00.themeSize);
        boolean z = this.A04;
        if (z) {
            fA03 = this.A03 == 0Rv.A01 ? 0.5f : r2.A03(5vf.A08);
        } else {
            fA03 = 0.0f;
        }
        r15.A09(-1018751525, 0);
        try {
            Integer num = this.A02;
            int iIntValue = this.A03.intValue();
            if (iIntValue == 0) {
                int iIntValue2 = num.intValue();
                if (iIntValue2 == 0) {
                    r0 = 1js.A1C;
                } else {
                    if (iIntValue2 != zA1Q) {
                        throw 18k.A1A();
                    }
                    r0 = 1js.A0o;
                }
            } else if (iIntValue == zA1Q) {
                int iIntValue3 = num.intValue();
                if (iIntValue3 != 0 && iIntValue3 != zA1Q) {
                    throw 18k.A1A();
                }
                r0 = 1js.A1g;
            } else {
                if (iIntValue != 2) {
                    throw 18k.A1A();
                }
                int iIntValue4 = num.intValue();
                if (iIntValue4 != 0 && iIntValue4 != zA1Q) {
                    throw 18k.A1A();
                }
                r0 = 1js.A1f;
            }
            int iA00 = AbstractC5343Mmn.A00(r0, mm5, r15);
            r15.A07();
            r15.A09(-1018751524, 0);
            int iIntValue5 = this.A03.intValue();
            if (iIntValue5 == 0) {
                r1 = 1js.A2N;
            } else if (iIntValue5 == zA1Q) {
                r1 = 1js.A2I;
            } else {
                if (iIntValue5 != 2) {
                    throw 18k.A1A();
                }
                r1 = 1js.A06;
            }
            int iA01 = AbstractC5343Mmn.A00(r1, mm5, r15);
            r15.A07();
            1PS r4 = r15.A0D;
            int iA03 = r4.A0E.A03(fA03);
            r15.A09(-1018751523, 0);
            9A6 r8 = AbstractC1602L6v.A0g(r15, new NML(iA00, this, iA01, iA03, 0), new Object[]{Integer.valueOf(iA00), Integer.valueOf(iA01), Integer.valueOf(iA03)});
            long jA03 = Fv3.A03((fA03 * 2.0f) + fA04);
            20X r7 = 1Rt.A02;
            1Rt r3 = Fv5.A0W(r7, jA03);
            if (this.A03 == 0Rv.A01 && z) {
                r3 = r3.A00(AbstractC5181MiQ.A01(5eT.A06, r4, r7, fA04 / 2.0f));
            }
            C1836LHj c1836LHj = this.A01;
            return 2ZU.A01(r8, r3.A00(c1836LHj != null ? c1836LHj.A01 : null));
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
