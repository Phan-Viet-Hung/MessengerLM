package X;

/* JADX INFO: renamed from: X.M5o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3949M5o extends AbstractC4272MIv {
    public int A00;
    public int A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3949M5o) {
                C3949M5o c3949M5o = (C3949M5o) obj;
                if (!csz.areEqual(this.A02, c3949M5o.A02) || this.A01 != c3949M5o.A01 || this.A00 != c3949M5o.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A02) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A19("EditVideo(mediaUrl=", this.A02, ", mediaWidth=", ", mediaHeight=", ")", this.A01, this.A00);
    }
}
