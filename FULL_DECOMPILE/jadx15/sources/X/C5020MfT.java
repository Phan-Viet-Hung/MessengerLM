package X;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.MfT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5020MfT {
    public final java.util.Map A00 = 18k.A13();

    public static final void A00(C5020MfT c5020MfT, 02y r5) {
        MKM mkm;
        while (true) {
            java.util.Map map = c5020MfT.A00;
            synchronized (map) {
                MYF myf = (MYF) map.get(r5);
                if (myf == null) {
                    break;
                }
                if (myf.A01) {
                    myf.A00 = false;
                    break;
                }
                mkm = (MKM) myf.A02.peekFirst();
                if (mkm == null) {
                    myf.A00 = false;
                    map.remove(r5);
                    break;
                }
                myf.A01 = true;
            }
            L8U l8uA00 = L8U.A00(new AtomicBoolean(), r5, c5020MfT, mkm, 40);
            try {
                mkm.A01.invoke(l8uA00);
            } catch (Exception e) {
                MSY.A00(e);
                l8uA00.invoke(MC2.FAILED);
            }
        }
    }
}
