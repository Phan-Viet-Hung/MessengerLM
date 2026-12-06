package X;

import com.facebook.litho.annotations.Comparable;

/* JADX INFO: renamed from: X.LyY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3775LyY extends 2vS {

    @Comparable(type = 13)
    public Boolean A00;

    public void A01(2of r5) {
        Object obj;
        Object[] objArr = r5.A01;
        int i = r5.A00;
        if (i == Integer.MIN_VALUE) {
            obj = objArr[0];
        } else if (i != 0) {
            return;
        } else {
            obj = (Boolean) objArr[0];
        }
        this.A00 = (Boolean) obj;
    }
}
