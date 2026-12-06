package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3L extends MIZ {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M3L) {
                M3L m3l = (M3L) obj;
                if (this.A01 != m3l.A01 || this.A00 != m3l.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A0q("ThemedColor(lightColor=", ", darkColor=", ")", this.A01, this.A00);
    }
}
