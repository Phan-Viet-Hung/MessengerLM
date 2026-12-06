package X;

import com.facebook.litho.annotations.Comparable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8Q extends 2vS implements 4uf {

    @Comparable(type = 3)
    public boolean A00;

    public void A01(2of r2) {
        if (ACQ(r2) != null) {
            throw new UnsupportedOperationException();
        }
    }

    public 1QY ACQ(2of r6) {
        1Qc r2;
        Object[] objArr = r6.A01;
        if (r6.A00 != 0) {
            return null;
        }
        Boolean bool = (Boolean) objArr[0];
        boolean zA0i = 18o.A0i(objArr, 1);
        2mH r1 = 2mH.A03;
        if (zA0i) {
            2mN r3 = 1QY.A05(r1, "press-scale");
            r3.A04(2ae.A05);
            Fv3.A1F(AbstractC4590MVp.A01, r3, 100);
            2mN r4 = 1QY.A05(r1, "press-alpha");
            r4.A04(2ae.A00);
            Fv3.A1F(AbstractC4590MVp.A00, r4, 100);
            r2 = AbstractC1601L6u.A0Q(r3, r4);
        } else {
            r2 = 1QY.A05(r1, "press");
            r2.A04(2ae.A00);
            Fv3.A1F(7Ic.A00, r2, 150);
        }
        this.A00 = bool.booleanValue();
        return r2;
    }
}
