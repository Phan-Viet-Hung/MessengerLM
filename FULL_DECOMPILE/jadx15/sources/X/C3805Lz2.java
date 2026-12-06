package X;

import com.facebook.litho.annotations.Comparable;

/* JADX INFO: renamed from: X.Lz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3805Lz2 extends 2vS {

    @Comparable(type = 13)
    public 1Pz A00;

    @Comparable(type = 13)
    public 2o2 A01;

    @Comparable(type = 13)
    public 5kd A02;

    @Comparable(type = 13)
    public Boolean A03;

    @Comparable(type = 13)
    public Boolean A04;

    @Comparable(type = 13)
    public Runnable A05;

    @Comparable(type = 13)
    public String A06;

    @Comparable(type = 3)
    public boolean A07;

    @Comparable(type = 3)
    public boolean A08;

    public void A01(2of r5) {
        Object[] objArr = r5.A01;
        int i = r5.A00;
        if (i == Integer.MIN_VALUE) {
            this.A07 = 18o.A0i(objArr, 0);
            return;
        }
        if (i == -2147483647) {
            this.A08 = 18o.A0i(objArr, 0);
        } else if (i == 0) {
            this.A03 = (Boolean) objArr[0];
        } else if (i == 1) {
            this.A04 = (Boolean) objArr[0];
        }
    }
}
