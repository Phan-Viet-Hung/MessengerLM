package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOP {
    public double A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOP) {
                MOP mop = (MOP) obj;
                if (!csz.areEqual(this.A02, mop.A02) || Double.compare(this.A00, mop.A00) != 0 || !csz.areEqual(this.A01, mop.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 7cm.A01(this.A00, 18k.A0A(this.A02)) + 18o.A03(this.A01);
    }

    public String toString() {
        String str = this.A02;
        double d = this.A00;
        String str2 = this.A01;
        StringBuilder sbA0w = 001.A0w("RichAttributeData(name=", str);
        sbA0w.append(", confidence=");
        sbA0w.append(d);
        return 4HX.A0l(", displayName=", str2, sbA0w);
    }
}
