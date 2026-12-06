package X;

/* JADX INFO: renamed from: X.MaP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4713MaP {
    public Integer A00;
    public java.util.Map A01;
    public java.util.Map A02;

    public final void A00(C4713MaP c4713MaP) {
        if (c4713MaP != null) {
            java.util.Map map = c4713MaP.A02;
            if (map != null) {
                java.util.Map mapA13 = this.A02;
                if (mapA13 == null) {
                    mapA13 = 18k.A13();
                    this.A02 = mapA13;
                }
                mapA13.putAll(map);
            }
            java.util.Map map2 = c4713MaP.A01;
            if (map2 != null) {
                java.util.Map mapA14 = this.A01;
                if (mapA14 == null) {
                    mapA14 = 18k.A13();
                    this.A01 = mapA14;
                }
                mapA14.putAll(map2);
            }
        }
    }

    public final void A01(String str) {
        MGM mgm = MGM.Target;
        java.util.Map mapA13 = this.A02;
        if (mapA13 == null) {
            mapA13 = 18k.A13();
            this.A02 = mapA13;
        }
        mapA13.put(mgm, str);
    }
}
