package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3O extends AbstractC4252MIb {
    public float A00;
    public float A01;
    public int A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M3O) {
                M3O m3o = (M3O) obj;
                if (Float.compare(this.A01, m3o.A01) != 0 || this.A02 != m3o.A02 || Float.compare(this.A00, m3o.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03((Dhg.A01(this.A01) + this.A02) * 31, this.A00);
    }

    public String toString() {
        float f = this.A01;
        int i = this.A02;
        float f2 = this.A00;
        StringBuilder sbA0v = 001.A0v("CardWithBorders(cornerRadius=");
        sbA0v.append(f);
        sbA0v.append(", borderColor=");
        sbA0v.append(i);
        sbA0v.append(", borderWidth=");
        sbA0v.append(f2);
        return 002.A0P(sbA0v);
    }
}
