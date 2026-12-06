package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOS {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOS) {
                MOS mos = (MOS) obj;
                if (!csz.areEqual(this.A01, mos.A01) || !csz.areEqual(this.A02, mos.A02) || !csz.areEqual(this.A00, mos.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((18o.A03(this.A01) * 31) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A00);
    }

    public String toString() {
        return 0SF.A1E("CTALoggingContext(originRequestId=", this.A01, ", toolCallId=", this.A02, ", clientExchangeId=", this.A00, ")");
    }
}
