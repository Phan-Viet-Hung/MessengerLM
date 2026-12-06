package X;

/* JADX INFO: renamed from: X.MNz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4398MNz {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4398MNz) {
                C4398MNz c4398MNz = (C4398MNz) obj;
                if (!csz.areEqual(this.A00, c4398MNz.A00) || !csz.areEqual(this.A01, c4398MNz.A01)) {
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
        return AbstractC1600L6t.A12("SummarizeResponse(promptContent=", this.A00, ", responseId=", this.A01);
    }
}
