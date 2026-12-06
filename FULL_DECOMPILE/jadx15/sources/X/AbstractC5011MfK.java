package X;

/* JADX INFO: renamed from: X.MfK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5011MfK {
    public static final 0MK A01 = 18v.A00(131084);
    public static final 0V3 A02 = C6566NMo.A06(84);
    public static final 0V3 A04 = C6566NMo.A06(86);
    public static final 0V3 A03 = C6566NMo.A06(85);
    public static final 0V3 A05 = C6566NMo.A06(87);
    public static final 0oh A00 = new 0oh(A00());

    public static final int A00() {
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / 1048576;
        long j = 200 * jFreeMemory;
        if (!18m.A1a(A02)) {
            return Math.min(Math.max((int) j, 1), 2000);
        }
        int iA0A = (int) 1Zw.A0A(18m.A0A(A04), 200L, 2000L);
        float fA0A = 1Zw.A0A(18m.A0A(A03), 25L, 200L) / 100.0f;
        float f = jFreeMemory / (runtime.totalMemory() / 1048576);
        if (f < 0.1f) {
            iA0A = Math.max(iA0A / 2, 200);
        } else if (f < 0.2f) {
            iA0A = Math.max((int) (((double) iA0A) * 0.75d), 400);
        }
        int i = (int) (iA0A * fA0A);
        if (i < 200) {
            return 200;
        }
        if (i > 2000) {
            return 2000;
        }
        return i;
    }
}
