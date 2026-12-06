package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M1J extends MIS {
    public final String A00;
    public final String A01;
    public final String A02;

    public M1J(String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M1J) {
                M1J m1j = (M1J) obj;
                if (!csz.areEqual(this.A01, m1j.A01) || !csz.areEqual(this.A00, m1j.A00) || !csz.areEqual(this.A02, m1j.A02)) {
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
