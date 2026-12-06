package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class KRM implements AMd {
    public AMd A00;

    public abstract boolean A00(KRM krm);

    public boolean E4P(ACm aCm) {
        csz.A0q(aCm, 0);
        if (!(aCm instanceof KRM)) {
            return false;
        }
        KRM krm = (KRM) aCm;
        return this.A00.E4P(krm.A00) && A00(krm);
    }
}
