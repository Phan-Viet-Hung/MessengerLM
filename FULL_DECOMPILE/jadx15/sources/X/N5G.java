package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5G implements InterfaceC6685NRf {
    public final int A00;
    public final int A01;
    public final List A02;

    public N5G(List list, int i, int i2) {
        csz.A0n(list);
        this.A02 = list;
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N5G) {
                N5G n5g = (N5G) obj;
                if (!this.A02.equals(n5g.A02) || this.A01 != n5g.A01 || this.A00 != n5g.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A07(this.A02) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        List list = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        StringBuilder sbA0t = 001.A0t(list, "TableWidgetParams(data=");
        sbA0t.append(", rowSize=");
        sbA0t.append(i);
        return AbstractC1604L6x.A0j(", columnSize=", sbA0t, i2);
    }
}
