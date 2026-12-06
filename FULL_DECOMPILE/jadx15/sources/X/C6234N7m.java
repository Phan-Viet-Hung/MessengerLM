package X;

import java.util.List;

/* JADX INFO: renamed from: X.N7m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6234N7m implements InterfaceC6703NRx {
    public final int A00;
    public final int A01;
    public final String A02;
    public final List A03;
    public final boolean A04;

    public C6234N7m(String str, List list, int i, int i2, boolean z) {
        csz.A0n(str);
        this.A02 = str;
        this.A03 = list;
        this.A01 = i;
        this.A00 = i2;
        this.A04 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6234N7m) {
                C6234N7m c6234N7m = (C6234N7m) obj;
                if (!this.A02.equals(c6234N7m.A02) || !csz.areEqual(this.A03, c6234N7m.A03) || this.A01 != c6234N7m.A01 || this.A00 != c6234N7m.A00 || this.A04 != c6234N7m.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, (((((18k.A0A(this.A02) + 002.A04(this.A03)) * 31) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A02;
        List list = this.A03;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A04;
        StringBuilder sbA0w = 001.A0w("TableCellData(data=", str);
        sbA0w.append(", inlineEntities=");
        sbA0w.append(list);
        sbA0w.append(", rowIndex=");
        sbA0w.append(i);
        sbA0w.append(", columnIndex=");
        sbA0w.append(i2);
        return 7Bt.A0w(", isHeader=", sbA0w, z);
    }
}
