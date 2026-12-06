package X;

/* JADX INFO: renamed from: X.Mb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4751Mb3 {
    public final Integer A00;
    public final String A01;

    public C4751Mb3(String str, Integer num) {
        this.A01 = str;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4751Mb3) {
                C4751Mb3 c4751Mb3 = (C4751Mb3) obj;
                if (!csz.areEqual(this.A01, c4751Mb3.A01) || this.A00 != c4751Mb3.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A01);
        int iIntValue = this.A00.intValue();
        return Dhl.A0I(iIntValue != 0 ? "VIDEO" : "IMAGE", iIntValue, iA0A) + 2n6.A00();
    }

    public String toString() {
        return 0SF.A1I("EmbodimentMedia(url=", this.A01, ", mediaType=", this.A00.intValue() != 0 ? "VIDEO" : "IMAGE", ", shouldBlur=", ")", false);
    }
}
