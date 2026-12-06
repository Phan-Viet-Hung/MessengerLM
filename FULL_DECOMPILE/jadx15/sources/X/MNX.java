package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNX {
    public long A00;
    public C4779MbW A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNX) {
                MNX mnx = (MNX) obj;
                if (this.A00 != mnx.A00 || !csz.areEqual(this.A01, mnx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 7Bt.A04(this.A00) + 002.A04(this.A01);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", result=", 18l.A0t("PendingAttachment(requestId=", this.A00));
    }
}
