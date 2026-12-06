package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M7C extends MJ4 {
    public 7HS A00;
    public MGY A01;
    public Integer A02;
    public Integer A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M7C) {
                M7C m7c = (M7C) obj;
                if (!csz.areEqual(this.A04, m7c.A04) || !csz.areEqual(this.A05, m7c.A05) || this.A02 != m7c.A02 || this.A00 != m7c.A00 || this.A01 != m7c.A01 || this.A03 != m7c.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = 002.A06(this.A05, 18k.A0A(this.A04));
        Integer num = this.A02;
        int iA05 = 002.A05(this.A01, 002.A05(this.A00, AbstractC1603L6w.A05(num, h7t.A00(num), iA06)));
        Integer num2 = this.A03;
        return iA05 + 4HX.A06(num2, iOQ.A00(num2));
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A05;
        Integer num = this.A02;
        7HS r4 = this.A00;
        MGY mgy = this.A01;
        Integer num2 = this.A03;
        StringBuilder sbA0w = 001.A0w("Prompt(label=", str);
        sbA0w.append(AbstractC1604L6x.A0h(num, str2, sbA0w));
        sbA0w.append(", icon=");
        sbA0w.append(r4);
        sbA0w.append(", iconColor=");
        sbA0w.append(mgy);
        sbA0w.append(", entrypoint=");
        return AbstractC1602L6v.A16(num2 != null ? iOQ.A00(num2) : "null", sbA0w);
    }
}
