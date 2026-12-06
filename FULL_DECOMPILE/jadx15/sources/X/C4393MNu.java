package X;

/* JADX INFO: renamed from: X.MNu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4393MNu {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4393MNu) {
                C4393MNu c4393MNu = (C4393MNu) obj;
                if (!csz.areEqual(this.A00, c4393MNu.A00) || !csz.areEqual(this.A01, c4393MNu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (18o.A03(this.A00) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return AbstractC1600L6t.A12("SportsTeamIcon(countryCode=", this.A00, ", imageUrl=", this.A01);
    }
}
