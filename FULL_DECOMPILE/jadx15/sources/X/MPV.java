package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPV {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPV) {
                MPV mpv = (MPV) obj;
                if (this.A04 != mpv.A04 || this.A00 != mpv.A00 || this.A01 != mpv.A01 || this.A02 != mpv.A02 || this.A03 != mpv.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A03, (((((4HW.A0A(this.A04) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31);
    }

    public String toString() {
        boolean z = this.A04;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        long j = this.A03;
        StringBuilder sbA0u = 18l.A0u("QuotaMetadata(hasSufficientQuota=", z);
        sbA0u.append(7Bq.A00(297));
        sbA0u.append(i);
        sbA0u.append(", total=");
        sbA0u.append(i2);
        sbA0u.append(", used=");
        sbA0u.append(i3);
        sbA0u.append(", nextRefillAt=");
        sbA0u.append(j);
        return 002.A0P(sbA0u);
    }
}
