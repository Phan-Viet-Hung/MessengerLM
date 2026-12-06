package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPE {
    public int A00;
    public int A01;
    public int A02;
    public MBB A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPE) {
                MPE mpe = (MPE) obj;
                if (this.A03 != mpe.A03 || this.A01 != mpe.A01 || this.A00 != mpe.A00 || this.A02 != mpe.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A07(this.A03) + this.A01) * 31) + this.A00) * 31) + this.A02;
    }

    public String toString() {
        MBB mbb = this.A03;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A02;
        StringBuilder sbA0t = 001.A0t(mbb, "ItemConfig(iconShape=");
        sbA0t.append(", iconSizeDp=");
        sbA0t.append(i);
        sbA0t.append(", iconMarginDp=");
        sbA0t.append(i2);
        return AbstractC1604L6x.A0j(", itemMinHeightDp=", sbA0t, i3);
    }
}
