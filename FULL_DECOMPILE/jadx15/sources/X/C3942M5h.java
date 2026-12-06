package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M5h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3942M5h extends AbstractC4346MLr {
    public String A00;
    public String A01;
    public List A02;
    public boolean A03;

    public static C3942M5h A00(String str, String str2, List list, boolean z) {
        C3942M5h c3942M5h = new C3942M5h();
        c3942M5h.A01 = str;
        c3942M5h.A00 = str2;
        c3942M5h.A02 = list;
        c3942M5h.A03 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3942M5h;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3942M5h) {
                C3942M5h c3942M5h = (C3942M5h) obj;
                if (!csz.areEqual(this.A01, c3942M5h.A01) || !csz.areEqual(this.A00, c3942M5h.A00) || !csz.areEqual(this.A02, c3942M5h.A02) || this.A03 != c3942M5h.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A03, 002.A05(this.A02, 002.A06(this.A00, 18k.A0A(this.A01))));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        List list = this.A02;
        boolean z = this.A03;
        StringBuilder sbA0w = 001.A0w("TopicalResultsScreen(title=", str);
        AbstractC1604L6x.A1Q(sbA0w, str2);
        sbA0w.append(", images=");
        sbA0w.append(list);
        return 7Bt.A0w(", showLongPressTooltip=", sbA0w, z);
    }
}
