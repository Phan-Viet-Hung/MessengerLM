package X;

/* JADX INFO: renamed from: X.MOg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4405MOg {
    public int A00;
    public int A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4405MOg) {
                C4405MOg c4405MOg = (C4405MOg) obj;
                if (this.A01 != c4405MOg.A01 || this.A00 != c4405MOg.A00 || !csz.areEqual(this.A02, c4405MOg.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, ((this.A01 * 31) + this.A00) * 31);
    }

    public String toString() {
        return 0SF.A18("Mention(startIndex=", ", endIndex=", ", name=", this.A02, ")", this.A01, this.A00);
    }
}
