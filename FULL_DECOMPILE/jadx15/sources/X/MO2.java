package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO2 {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO2) {
                MO2 mo2 = (MO2) obj;
                if (!csz.areEqual(this.A00, mo2.A00) || !csz.areEqual(this.A01, mo2.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A00) + 18o.A03(this.A01);
    }

    public String toString() {
        return AbstractC1600L6t.A12("FBCommentsCreationInput(feedbackIdEncoded=", this.A00, ", promptId=", this.A01);
    }
}
