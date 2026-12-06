package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4K extends MYH {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4K) {
                M4K m4k = (M4K) obj;
                if (!this.A00.equals(m4k.A00) || !this.A01.equals(m4k.A01)) {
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
        return AbstractC1600L6t.A12("AiHomeLoadingItem(loadingId=", this.A00, ", sectionId=", this.A01);
    }
}
