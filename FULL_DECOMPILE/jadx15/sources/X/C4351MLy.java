package X;

/* JADX INFO: renamed from: X.MLy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4351MLy {
    public 5nA A00;
    public 5nA A01;

    public final void A00(MYO myo) {
        Object obj = myo.A00;
        5nA r4 = this.A01;
        if (r4 == null || obj == null) {
            return;
        }
        boolean z = myo.A03;
        String str = myo.A02;
        String str2 = myo.A01;
        MYO myo2 = new MYO();
        myo2.A00 = obj;
        myo2.A03 = z;
        myo2.A02 = str;
        myo2.A01 = str2;
        r4.A00(myo2);
    }
}
