package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7X extends AbstractC4347MLs {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7X) {
                M7X m7x = (M7X) obj;
                if (!csz.areEqual(this.A01, m7x.A01) || !csz.areEqual(this.A00, m7x.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return AbstractC1600L6t.A12("EndlessReelsWidget(widgetData=", this.A01, ", key=", this.A00);
    }
}
