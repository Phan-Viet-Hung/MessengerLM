package X;

/* JADX INFO: renamed from: X.MOa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4399MOa {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4399MOa) {
                C4399MOa c4399MOa = (C4399MOa) obj;
                if (!csz.areEqual(this.A02, c4399MOa.A02) || !csz.areEqual(this.A01, c4399MOa.A01) || !csz.areEqual(this.A00, c4399MOa.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A01, 18k.A0A(this.A02)) + 18o.A03(this.A00);
    }

    public String toString() {
        return 0SF.A1E("CacheKey(userId=", this.A02, ", placeId=", this.A01, ", motivation=", this.A00, ")");
    }
}
