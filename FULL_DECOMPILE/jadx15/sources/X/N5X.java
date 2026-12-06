package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5X implements InterfaceC7007Nbc {
    public int A00;
    public List A01;
    public List A02;
    public boolean A03;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "fused_comparison_table";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        List list = this.A01;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((MQ4) it.next()).A03;
            if (str != null) {
                arrayListA0z.add(C5240MkM.A00(09E.A04(str), 0Rv.A00, 0Rv.A01, "image/jpeg", null));
            }
        }
        if (!(arrayListA0z instanceof Collection) || !arrayListA0z.isEmpty()) {
            Iterator it2 = arrayListA0z.iterator();
            while (it2.hasNext()) {
                if (C5240MkM.A01(it2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N5X) {
                N5X n5x = (N5X) obj;
                if (!csz.areEqual(this.A01, n5x.A01) || !csz.areEqual(this.A02, n5x.A02) || this.A00 != n5x.A00 || this.A03 != n5x.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, (002.A05(this.A02, 18k.A07(this.A01)) + this.A00) * 31);
    }

    public String toString() {
        List list = this.A01;
        List list2 = this.A02;
        int i = this.A00;
        boolean z = this.A03;
        StringBuilder sbA0t = 001.A0t(list, "FusedComparisonSectionContent(columns=");
        sbA0t.append(", rows=");
        sbA0t.append(list2);
        sbA0t.append(", labelColumnIndex=");
        sbA0t.append(i);
        return 7Bt.A0w(", pinLabelColumn=", sbA0t, z);
    }
}
