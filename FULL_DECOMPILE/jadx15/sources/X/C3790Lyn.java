package X;

import com.facebook.litho.annotations.Comparable;

/* JADX INFO: renamed from: X.Lyn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3790Lyn extends 2vS {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public int A01;

    public void A01(2of r5) {
        Object obj;
        Object[] objArr = r5.A01;
        int i = r5.A00;
        if (i == Integer.MIN_VALUE) {
            this.A00 = 001.A00(objArr[0]);
            return;
        }
        if (i == -2147483647) {
            obj = objArr[0];
        } else if (i != 0) {
            return;
        } else {
            obj = (Integer) objArr[0];
        }
        this.A01 = 001.A00(obj);
    }
}
