package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPM {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPM) {
                MPM mpm = (MPM) obj;
                if (!csz.areEqual(this.A03, mpm.A03) || !csz.areEqual(this.A00, mpm.A00) || !csz.areEqual(this.A02, mpm.A02) || !csz.areEqual(this.A01, mpm.A01) || this.A04 != mpm.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, (((002.A06(this.A00, 18k.A0A(this.A03)) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A01)) * 31);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A00;
        String str3 = this.A02;
        String str4 = this.A01;
        boolean z = this.A04;
        StringBuilder sbA0v = 001.A0v("PersonaCreator(userId=");
        AbstractC1604L6x.A1C(str, str2, sbA0v);
        AbstractC1604L6x.A19(", profileUrl=", str3, str4, sbA0v);
        return 7Bt.A0w(", isVerified=", sbA0v, z);
    }
}
