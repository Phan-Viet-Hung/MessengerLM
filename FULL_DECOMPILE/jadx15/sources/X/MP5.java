package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP5 {
    public double A00;
    public Integer A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP5) {
                MP5 mp5 = (MP5) obj;
                if (!csz.areEqual(this.A02, mp5.A02) || !csz.areEqual(this.A03, mp5.A03) || Double.compare(this.A00, mp5.A00) != 0 || this.A01 != mp5.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = 7cm.A01(this.A00, 002.A06(this.A03, 18k.A0A(this.A02)));
        Integer num = this.A01;
        return iA01 + 4HX.A06(num, au5.A00(num));
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A03;
        double d = this.A00;
        Integer num = this.A01;
        StringBuilder sbA0w = 001.A0w("ForecastItem(id=", str);
        AbstractC1604L6x.A1M(sbA0w, str2);
        sbA0w.append(", temperature=");
        sbA0w.append(d);
        sbA0w.append(", icon=");
        return AbstractC1602L6v.A16(num != null ? au5.A00(num) : "null", sbA0w);
    }
}
