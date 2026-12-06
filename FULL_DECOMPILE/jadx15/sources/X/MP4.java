package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP4 {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP4) {
                MP4 mp4 = (MP4) obj;
                if (!csz.areEqual(this.A02, mp4.A02) || !csz.areEqual(this.A00, mp4.A00) || !csz.areEqual(this.A03, mp4.A03) || !csz.areEqual(this.A01, mp4.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((18o.A03(this.A02) * 31) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 0SF.A1H("SportsVenue(name=", this.A02, ", city=", this.A00, ", state=", this.A03, ", country=", this.A01, ")");
    }
}
