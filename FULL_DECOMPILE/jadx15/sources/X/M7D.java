package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7D extends MJ4 {
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7D) {
                M7D m7d = (M7D) obj;
                if (!csz.areEqual(this.A05, m7d.A05) || !csz.areEqual(this.A03, m7d.A03) || !csz.areEqual(this.A02, m7d.A02) || !csz.areEqual(this.A04, m7d.A04) || !csz.areEqual(this.A01, m7d.A01) || !csz.areEqual(this.A00, m7d.A00) || this.A06 != m7d.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A06, (((((((002.A06(this.A03, 18k.A0A(this.A05)) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A04)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00)) * 31);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A03;
        String str3 = this.A02;
        String str4 = this.A04;
        Integer num = this.A01;
        Integer num2 = this.A00;
        boolean z = this.A06;
        StringBuilder sbA0w = 001.A0w("Image(uri=", str);
        sbA0w.append(", taskName=");
        sbA0w.append(str2);
        sbA0w.append(", memeName=");
        sbA0w.append(str3);
        sbA0w.append(", templateId=");
        sbA0w.append(str4);
        sbA0w.append(", width=");
        sbA0w.append(num);
        sbA0w.append(", height=");
        sbA0w.append(num2);
        return 7Bt.A0w(", isVideo=", sbA0w, z);
    }
}
