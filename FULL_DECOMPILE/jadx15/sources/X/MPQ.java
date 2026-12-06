package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPQ {
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPQ) {
                MPQ mpq = (MPQ) obj;
                if (!csz.areEqual(this.A04, mpq.A04) || !csz.areEqual(this.A02, mpq.A02) || !csz.areEqual(this.A03, mpq.A03) || !csz.areEqual(this.A01, mpq.A01) || !csz.areEqual(this.A00, mpq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((002.A06(this.A02, 18k.A0A(this.A04)) + 18o.A03(this.A03)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A02;
        String str3 = this.A03;
        Integer num = this.A01;
        Integer num2 = this.A00;
        StringBuilder sbA0w = 001.A0w("ImaginePresetsIntentsSelectedAttachment(uri=", str);
        AbstractC1604L6x.A15(", mediaId=", str2, str3, sbA0w);
        sbA0w.append(", width=");
        sbA0w.append(num);
        return 18n.A0U(num2, ", height=", sbA0w);
    }
}
