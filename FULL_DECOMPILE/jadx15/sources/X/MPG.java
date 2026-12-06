package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPG {
    public String A00;
    public String A01;
    public List A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPG) {
                MPG mpg = (MPG) obj;
                if (!csz.areEqual(this.A00, mpg.A00) || !csz.areEqual(this.A01, mpg.A01) || !csz.areEqual(this.A02, mpg.A02) || this.A03 != mpg.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A05(this.A02, ((18o.A03(this.A00) * 31) + 4HW.A07(this.A01)) * 31));
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        List list = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("EmbeddedScreensTabDataModel(id=", str);
        sbA0w.append(", tabHeader=");
        sbA0w.append(str2);
        sbA0w.append(", sections=");
        sbA0w.append(list);
        return 7Bt.A0w(", isInlineCancellable=", sbA0w, z);
    }
}
