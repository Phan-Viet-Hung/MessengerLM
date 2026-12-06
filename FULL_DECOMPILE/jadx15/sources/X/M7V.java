package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7V extends AbstractC4347MLs {
    public Integer A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7V) {
                M7V m7v = (M7V) obj;
                if (this.A00 != m7v.A00 || !csz.areEqual(this.A01, m7v.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, ((-988282728) + this.A00.intValue()) * 31);
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC1600L6t.A12("ClientResolvedValueEntity(valueType=", num != null ? "VIEWER_NAME" : "null", ", key=", this.A01);
    }
}
