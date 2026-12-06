package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPD {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPD) {
                MPD mpd = (MPD) obj;
                if (!csz.areEqual(this.A02, mpd.A02) || !csz.areEqual(this.A03, mpd.A03) || !csz.areEqual(this.A01, mpd.A01) || !csz.areEqual(this.A00, mpd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A0A(this.A02) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A00);
    }

    public String toString() {
        return 0SF.A1H("TopicPrompt(label=", this.A02, ", subtext=", this.A03, ", emoji=", this.A01, ", cadence=", this.A00, ")");
    }
}
