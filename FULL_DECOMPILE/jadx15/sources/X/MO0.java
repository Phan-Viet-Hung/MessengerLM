package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO0 {
    public C4821McD A00;
    public C5132MhW A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO0) {
                MO0 mo0 = (MO0) obj;
                if (!csz.areEqual(this.A00, mo0.A00) || !csz.areEqual(this.A01, mo0.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", schedule=", 001.A0t(this.A00, "ReviewTopicItem(topic="));
    }
}
