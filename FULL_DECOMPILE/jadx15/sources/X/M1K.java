package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M1K extends MIS {
    public final String A00;
    public final String A01;
    public final String A02;

    public M1K(String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M1K) {
                M1K m1k = (M1K) obj;
                if (!csz.areEqual(this.A01, m1k.A01) || !csz.areEqual(this.A00, m1k.A00) || !csz.areEqual(this.A02, m1k.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A00, 18k.A0A(this.A01)) + 18o.A03(this.A02);
    }
}
