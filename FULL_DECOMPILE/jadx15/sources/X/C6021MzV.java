package X;

/* JADX INFO: renamed from: X.MzV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6021MzV implements Hmu {
    public final /* synthetic */ C3906M3w A00;
    public final /* synthetic */ N4H A01;

    public C6021MzV(C3906M3w c3906M3w, N4H n4h) {
        this.A00 = c3906M3w;
        this.A01 = n4h;
    }

    public void EZZ(int i) {
        LDO ldo = (LDO) this.A00.A02.getValue();
        long j = this.A01.A01;
        MNX mnx = ldo.A03;
        if (mnx == null || mnx.A00 != j) {
            return;
        }
        ldo.A03 = null;
    }
}
