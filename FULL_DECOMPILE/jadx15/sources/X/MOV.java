package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOV {
    public int A00;
    public int A01;
    public Integer A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOV) {
                MOV mov = (MOV) obj;
                if (this.A01 != mov.A01 || this.A00 != mov.A00 || !csz.areEqual(this.A02, mov.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A01 * 31) + this.A00) * 31) + 002.A04(this.A02);
    }

    public String toString() {
        int i = this.A01;
        int i2 = this.A00;
        Integer num = this.A02;
        StringBuilder sbA0s = 001.A0s(i, "SportsTeamRecord(wins=");
        sbA0s.append(", losses=");
        sbA0s.append(i2);
        return 18n.A0U(num, ", ties=", sbA0s);
    }
}
