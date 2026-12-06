package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRC implements Hm0 {
    public final int $t;
    public final Object A00;

    public KRC(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final void ESy(boolean z) {
        if (this.$t != 0) {
            4HW.A1R(this.A00);
        } else {
            Iuz iuz = (Iuz) this.A00;
            iuz.A04.invoke(iuz.A02, Boolean.valueOf(z));
        }
    }
}
