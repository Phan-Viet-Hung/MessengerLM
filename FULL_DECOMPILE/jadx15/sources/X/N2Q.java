package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2Q implements NRK {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2Q) {
                N2Q n2q = (N2Q) obj;
                if (!csz.areEqual(this.A00, n2q.A00) || !csz.areEqual(this.A01, n2q.A01)) {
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
        return AbstractC1600L6t.A12("SubmitPositiveFeedback(requestId=", this.A00, ", responseId=", this.A01);
    }
}
