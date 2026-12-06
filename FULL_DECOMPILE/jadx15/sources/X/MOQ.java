package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOQ {
    public Double A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOQ) {
                MOQ moq = (MOQ) obj;
                if (!csz.areEqual(this.A01, moq.A01) || this.A02 != moq.A02 || !csz.areEqual(this.A00, moq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A02, 18k.A0A(this.A01)) + 002.A04(this.A00);
    }

    public String toString() {
        String str = this.A01;
        boolean z = this.A02;
        Double d = this.A00;
        StringBuilder sbA0w = 001.A0w("RichOfferingData(name=", str);
        sbA0w.append(", isKnownFor=");
        sbA0w.append(z);
        return 18n.A0U(d, ", confidence=", sbA0w);
    }
}
