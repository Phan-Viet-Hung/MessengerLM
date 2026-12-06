package X;

/* JADX INFO: renamed from: X.MOv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4420MOv {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4420MOv) {
                C4420MOv c4420MOv = (C4420MOv) obj;
                if (!csz.areEqual(this.A01, c4420MOv.A01) || !csz.areEqual(this.A02, c4420MOv.A02) || !csz.areEqual(this.A03, c4420MOv.A03) || !csz.areEqual(this.A00, c4420MOv.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((18o.A03(this.A01) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A00);
    }

    public String toString() {
        return 0SF.A1H("SheetIdentity(messageId=", this.A01, ", responseId=", this.A02, ", responseOwnerId=", this.A03, ", legacyKey=", this.A00, ")");
    }
}
