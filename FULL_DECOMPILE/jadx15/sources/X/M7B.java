package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7B extends MJ4 {
    public C4375MNc A00;
    public Integer A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7B) {
                M7B m7b = (M7B) obj;
                if (!csz.areEqual(this.A00, m7b.A00) || !csz.areEqual(this.A02, m7b.A02) || !csz.areEqual(this.A03, m7b.A03) || this.A01 != m7b.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = 002.A06(this.A03, 002.A06(this.A02, 18k.A07(this.A00)));
        Integer num = this.A01;
        return iA06 + 4HX.A06(num, h7t.A00(num));
    }

    public String toString() {
        C4375MNc c4375MNc = this.A00;
        String str = this.A02;
        String str2 = this.A03;
        Integer num = this.A01;
        StringBuilder sbA0t = 001.A0t(c4375MNc, "Poll(pollMetadata=");
        AbstractC1604L6x.A1M(sbA0t, str);
        return AbstractC1602L6v.A16(AbstractC1604L6x.A0h(num, str2, sbA0t), sbA0t);
    }
}
