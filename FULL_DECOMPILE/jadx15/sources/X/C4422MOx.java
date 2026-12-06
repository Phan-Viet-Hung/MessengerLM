package X;

/* JADX INFO: renamed from: X.MOx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4422MOx {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4422MOx) {
                C4422MOx c4422MOx = (C4422MOx) obj;
                if (!csz.areEqual(this.A03, c4422MOx.A03) || !csz.areEqual(this.A02, c4422MOx.A02) || !csz.areEqual(this.A01, c4422MOx.A01) || !csz.areEqual(this.A00, c4422MOx.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A0A(this.A03) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A00);
    }

    public String toString() {
        return 0SF.A1H("FaceSwapGenerationResult(resultImageUri=", this.A03, ", resultImageId=", this.A02, ", responseId=", this.A01, ", requestId=", this.A00, ")");
    }
}
