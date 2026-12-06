package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3S extends AbstractC4254MId {
    public float A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M3S) {
                M3S m3s = (M3S) obj;
                if (this.A01 != m3s.A01 || Float.compare(this.A00, m3s.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(this.A01 * 31, this.A00);
    }

    public String toString() {
        int i = this.A01;
        float f = this.A00;
        StringBuilder sbA0s = 001.A0s(i, "WithBorder(color=");
        sbA0s.append(", widthDp=");
        sbA0s.append(f);
        return 002.A0P(sbA0s);
    }
}
