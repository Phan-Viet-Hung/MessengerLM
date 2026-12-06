package X;

/* JADX INFO: renamed from: X.MZh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4680MZh {
    public final Yoq A00;
    public final Fuk A01;

    public C4680MZh() {
        3Bf r1 = 3Bd.A00(4NS.A0N());
        this.A00 = r1;
        this.A01 = Dhg.A10((5Jf) null, r1);
    }

    public final synchronized void A00(C2371Lau c2371Lau) {
        Object value;
        java.util.Map mapA0K;
        int i = c2371Lau.A00;
        if (i >= 0) {
            Yoq yoq = this.A00;
            do {
                value = yoq.getValue();
                mapA0K = (java.util.Map) value;
                Taw taw = c2371Lau.A01;
                Integer num = (Integer) mapA0K.get(taw);
                if (num == null || num.intValue() != i) {
                    mapA0K = 4NS.A0K(mapA0K, 4HX.A0v(taw, i));
                }
            } while (!yoq.AYl(value, mapA0K));
        }
    }
}
