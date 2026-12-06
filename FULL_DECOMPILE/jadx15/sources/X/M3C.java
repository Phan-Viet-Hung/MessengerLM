package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3C extends MIY {
    public float A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M3C) {
                M3C m3c = (M3C) obj;
                if (Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.A00, m3c.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(Dhg.A01(0.0f), this.A00);
    }

    public String toString() {
        return 0SF.A0p("Fixed(min=", ANQ.A00(89), ")", 0.0f, this.A00);
    }
}
