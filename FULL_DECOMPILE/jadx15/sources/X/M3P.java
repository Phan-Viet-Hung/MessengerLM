package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3P extends AbstractC4252MIb {
    public float A00;
    public float A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M3P) {
                M3P m3p = (M3P) obj;
                if (Float.compare(this.A00, m3p.A00) != 0 || Float.compare(this.A01, m3p.A01) != 0 || this.A03 != m3p.A03 || this.A02 != m3p.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18o.A01(Dhg.A01(this.A00), this.A01) + this.A03) * 31) + this.A02;
    }

    public String toString() {
        float f = this.A00;
        float f2 = this.A01;
        int i = this.A03;
        int i2 = this.A02;
        StringBuilder sbA0v = 001.A0v("Card(cornerRadius=");
        sbA0v.append(f);
        sbA0v.append(18j.A00(1135));
        sbA0v.append(f2);
        sbA0v.append(18j.A00(1134));
        sbA0v.append(i);
        return AbstractC1604L6x.A0j(", backgroundColor=", sbA0v, i2);
    }
}
