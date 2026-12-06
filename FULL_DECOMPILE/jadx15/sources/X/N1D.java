package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1D implements NRA {
    public float A00;
    public float A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N1D) {
                N1D n1d = (N1D) obj;
                if (Float.compare(this.A00, n1d.A00) != 0 || Float.compare(this.A01, n1d.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(Dhg.A01(this.A00), this.A01);
    }

    public String toString() {
        return 0SF.A0p("AudioLevel(botAudioLevel=", ", userAudioLevel=", ")", this.A00, this.A01);
    }
}
