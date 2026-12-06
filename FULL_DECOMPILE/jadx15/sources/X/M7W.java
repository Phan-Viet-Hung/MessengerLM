package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7W extends AbstractC4347MLs {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7W) {
                M7W m7w = (M7W) obj;
                if (!csz.areEqual(this.A00, m7w.A00) || !csz.areEqual(this.A01, m7w.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return AbstractC1600L6t.A12("DeepLinkEntity(deepLink=", this.A00, ", key=", this.A01);
    }
}
