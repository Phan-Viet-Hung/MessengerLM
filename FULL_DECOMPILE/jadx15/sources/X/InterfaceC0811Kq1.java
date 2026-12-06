package X;

/* JADX INFO: renamed from: X.Kq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC0811Kq1 {
    static long A00(InterfaceC0811Kq1 interfaceC0811Kq1, 5v9[] r2, int i) {
        return ((Number) interfaceC0811Kq1.DRF(r2[i])).longValue();
    }

    static String A01(InterfaceC0811Kq1 interfaceC0811Kq1, 5v9[] r2, int i) {
        return String.valueOf(((Number) interfaceC0811Kq1.DRF(r2[i])).longValue());
    }

    static void A02(InterfaceC0811Kq1 interfaceC0811Kq1, 5v9[] r3, int i, long j) {
        interfaceC0811Kq1.Fpb(Long.valueOf(j), r3[i]);
    }

    Object DRF(5v9 r1);

    void Fpb(Object obj, 5v9 r2);
}
