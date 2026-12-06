package X;

/* JADX INFO: renamed from: X.MOw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4421MOw {
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4421MOw) {
                C4421MOw c4421MOw = (C4421MOw) obj;
                if (Float.compare(this.A01, c4421MOw.A01) != 0 || Float.compare(this.A03, c4421MOw.A03) != 0 || Float.compare(this.A02, c4421MOw.A02) != 0 || Float.compare(this.A00, c4421MOw.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(18o.A01(Dhg.A01(this.A01), this.A03), this.A02), this.A00);
    }

    public String toString() {
        return 0SF.A16("FaceBox(left=", ", top=", ", right=", ", bottom=", ")", this.A01, this.A03, this.A02, this.A00);
    }
}
