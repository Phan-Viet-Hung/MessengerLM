package X;

/* JADX INFO: renamed from: X.MNy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4397MNy {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4397MNy) {
                C4397MNy c4397MNy = (C4397MNy) obj;
                if (!csz.areEqual(this.A00, c4397MNy.A00) || !csz.areEqual(this.A01, c4397MNy.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 18o.A03(this.A00) * 31);
    }

    public String toString() {
        return AbstractC1600L6t.A12("SocialEntityFacepileFollower(profilePictureUrl=", this.A00, ", username=", this.A01);
    }
}
