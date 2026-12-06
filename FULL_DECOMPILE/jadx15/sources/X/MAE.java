package X;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MAE extends AbstractC4348MLt {
    public final String A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final boolean A05;

    public MAE(String str, String str2, String str3, List list, boolean z) {
        this.A04 = list;
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A05 = z;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (obj instanceof C6225N7d) {
                arrayListA0z.add(obj);
            }
        }
        this.A03 = arrayListA0z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MAE) {
                MAE mae = (MAE) obj;
                if (!csz.areEqual(this.A04, mae.A04) || !csz.areEqual(this.A00, mae.A00) || !csz.areEqual(this.A01, mae.A01) || !csz.areEqual(this.A02, mae.A02) || this.A05 != mae.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, (((((18k.A07(this.A04) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02)) * 31);
    }

    public String toString() {
        List list = this.A04;
        String str = this.A00;
        String str2 = this.A01;
        String str3 = this.A02;
        boolean z = this.A05;
        StringBuilder sbA0t = 001.A0t(list, "Active(rows=");
        AbstractC1604L6x.A1B(str, str2, sbA0t);
        AbstractC1604L6x.A1T(sbA0t, str3);
        return 7Bt.A0w(", lockHeightWhileLoading=", sbA0t, z);
    }
}
