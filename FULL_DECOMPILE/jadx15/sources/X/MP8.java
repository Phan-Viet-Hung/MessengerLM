package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP8 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP8) {
                MP8 mp8 = (MP8) obj;
                if (this.A00 != mp8.A00 || this.A01 != mp8.A01 || this.A02 != mp8.A02 || this.A03 != mp8.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A00 * 31) + this.A01) * 31) + this.A02) * 31) + this.A03;
    }

    public String toString() {
        return 0SF.A1A("MarkerColorConfig(normalBackground=", ", normalText=", ", selectedBackground=", ", selectedText=", ")", this.A00, this.A01, this.A02, this.A03);
    }
}
