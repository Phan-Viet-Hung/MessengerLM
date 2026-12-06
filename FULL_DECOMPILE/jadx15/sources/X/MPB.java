package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPB {
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPB) {
                MPB mpb = (MPB) obj;
                if (!csz.areEqual(this.A00, mpb.A00) || !csz.areEqual(this.A02, mpb.A02) || !csz.areEqual(this.A01, mpb.A01) || this.A03 != mpb.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (((18k.A0A(this.A00) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A01)) * 31);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A02;
        String str3 = this.A01;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("ResolvedProfile(name=", str);
        AbstractC1604L6x.A1Q(sbA0w, str2);
        sbA0w.append(", pictureUrl=");
        sbA0w.append(str3);
        return 7Bt.A0w(", isVerified=", sbA0w, z);
    }
}
