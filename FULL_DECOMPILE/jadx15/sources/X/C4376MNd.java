package X;

/* JADX INFO: renamed from: X.MNd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4376MNd {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4376MNd) {
                C4376MNd c4376MNd = (C4376MNd) obj;
                if (!csz.areEqual(this.A00, c4376MNd.A00) || this.A01 != c4376MNd.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return 0SF.A1K("MetaAISummarizeSection(content=", this.A00, ", isFinal=", ")", this.A01);
    }
}
