package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1L implements NRC {
    public C4855Mcm A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N1L) {
                N1L n1l = (N1L) obj;
                if (!csz.areEqual(this.A00, n1l.A00) || this.A01 != n1l.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        C4855Mcm c4855Mcm = this.A00;
        return 7Bt.A0w(", isCarousel=", 001.A0t(c4855Mcm, "MetaAIUnifiedResponseUIState(dataModel="), this.A01);
    }
}
