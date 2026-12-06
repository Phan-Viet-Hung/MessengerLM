package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNS {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNS) {
                MNS mns = (MNS) obj;
                if (!csz.areEqual(this.A01, mns.A01) || !csz.areEqual(this.A00, mns.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A01) + 18o.A03(this.A00);
    }

    public String toString() {
        return AbstractC1600L6t.A12("DropInGenerationResult(resultImageUri=", this.A01, ", resultImageId=", this.A00);
    }
}
