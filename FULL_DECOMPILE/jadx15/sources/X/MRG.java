package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRG {
    public static final 1oH A00(0YG r2) {
        1oH r0;
        for (1oH r1 : new SRY(HqC.A1B(r2))) {
            if ((r1 instanceof 1oH) && r1.isAdded() && !r1.isHidden()) {
                return r1;
            }
            if (r1.isAdded() && !r1.isHidden() && (r0 = A00(18l.A0E(r1))) != null) {
                return r0;
            }
        }
        return null;
    }
}
