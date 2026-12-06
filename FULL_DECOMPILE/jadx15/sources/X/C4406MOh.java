package X;

import java.util.List;

/* JADX INFO: renamed from: X.MOh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4406MOh {
    public int A00;
    public int A01;
    public List A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4406MOh) {
                C4406MOh c4406MOh = (C4406MOh) obj;
                if (!csz.areEqual(this.A02, c4406MOh.A02) || this.A01 != c4406MOh.A01 || this.A00 != c4406MOh.A00) {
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
        StringBuilder sbA0t = 001.A0t(list, "FoaTableParams(data=");
        sbA0t.append(", rowSize=");
        sbA0t.append(i);
        return AbstractC1604L6x.A0j(", columnSize=", sbA0t, i2);
    }
}
