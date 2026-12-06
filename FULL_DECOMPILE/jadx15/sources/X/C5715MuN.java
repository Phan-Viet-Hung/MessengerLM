package X;

/* JADX INFO: renamed from: X.MuN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5715MuN implements 5dU {
    public static final Float[] A01;
    public final 1PX A00 = new 1PX(18r.A05(A01));

    static {
        Float[] fArr = new Float[256];
        int i = 0;
        do {
            fArr[i] = Float.valueOf(i / 255.0f);
            i++;
        } while (i < 256);
        A01 = fArr;
    }

    public void FF7(1PX r5) {
        csz.A0n(r5);
        this.A00.A00(A01[Dhg.A02(1Zw.A02(1.0f - AbstractC1602L6v.A05(r5)), 255.0f)]);
    }
}
