package X;

/* JADX INFO: renamed from: X.Lmn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3049Lmn extends 1NX {
    public int A00;
    public int A01;
    public int A02;
    public 1Jx A03;
    public Integer A04;
    public Integer A05;
    public boolean A06;

    public 1Jx render(2Gk r7) {
        csz.A0q(r7, 0);
        int iA08 = ((SlB) 195.A02(99193)).A08();
        Integer num = this.A04;
        int iA03 = Fv5.A03(r7, num != null ? num.intValue() : 2132410412);
        Integer num2 = this.A05;
        Integer numValueOf = null;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            int iFzs = (iA08 - iA03) - r7.Fzs(2J6.A0M());
            if (iIntValue <= iFzs) {
                iFzs = iIntValue;
            }
            numValueOf = Integer.valueOf(iFzs);
        }
        r7.A09(-296228159, 0);
        try {
            2mN r2 = Fv3.A0X(Fv2.A00(72));
            r2.A04(2ae.A00);
            Fv3.A1F(new 1ja(), r2, 150);
            r2.A01(0.0f);
            r2.A02(0.0f);
            2mc.A00(r7, r2);
            return AbstractC1600L6t.A0T(L81.A0K(numValueOf, this, 38));
        } finally {
            r7.A07();
        }
    }
}
