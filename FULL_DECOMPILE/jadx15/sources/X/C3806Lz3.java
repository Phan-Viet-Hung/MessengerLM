package X;

import com.facebook.litho.annotations.Comparable;

/* JADX INFO: renamed from: X.Lz3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3806Lz3 extends 2vS implements 4uf {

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
        if (18o.A0i(objArr, 1)) {
            2mN r3 = 1QY.A07("press-scale");
            r3.A04(2ae.A05);
            Fv3.A1F(AbstractC4590MVp.A01, r3, 100);
            2mN r1 = 1QY.A07("press-alpha");
            r1.A04(2ae.A00);
            Fv3.A1F(AbstractC4590MVp.A00, r1, 100);
            r2 = AbstractC1601L6u.A0Q(r3, r1);
        } else {
            r2 = 1QY.A07("press");
            r2.A04(2ae.A00);
            Fv3.A1F(7Ic.A00, r2, 150);
        }
        this.A00 = bool.booleanValue();
        return r2;
    }
}
