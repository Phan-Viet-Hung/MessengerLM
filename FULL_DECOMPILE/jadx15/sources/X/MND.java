package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MND {
    public AbstractC4513MSq A00;
    public HAu A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MND) {
                MND mnd = (MND) obj;
                if (!this.A00.equals(mnd.A00) || !csz.areEqual(this.A01, mnd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A00) + 002.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", headerData=", 001.A0t(this.A00, "MdsBottomSheetConfig(expandBehavior="));
    }
}
