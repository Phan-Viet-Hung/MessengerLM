package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOF {
    public String A00;
    public List A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOF) {
                MOF mof = (MOF) obj;
                if (!csz.areEqual(this.A01, mof.A01) || !csz.areEqual(this.A00, mof.A00) || this.A02 != mof.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, (18k.A07(this.A01) + 18o.A03(this.A00)) * 31);
    }

    public String toString() {
        List list = this.A01;
        String str = this.A00;
        boolean z = this.A02;
        StringBuilder sbA0t = 001.A0t(list, "ImaginePresetsIntentsPage(presets=");
        sbA0t.append(", endCursor=");
        sbA0t.append(str);
        return 7Bt.A0w(", hasNextPage=", sbA0t, z);
    }
}
