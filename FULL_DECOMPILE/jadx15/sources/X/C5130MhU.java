package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5130MhU {
    public List A01 = QJa.A00;
    public boolean A03 = false;
    public boolean A02 = false;
    public C5165Mi4 A00 = null;

    public C5130MhU() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C5130MhU A00(C5165Mi4 c5165Mi4, List list, boolean z, boolean z2) {
        csz.A0n(list);
        C5130MhU c5130MhU = new C5130MhU();
        c5130MhU.A01 = list;
        c5130MhU.A03 = z;
        c5130MhU.A02 = z2;
        c5130MhU.A00 = c5165Mi4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5130MhU;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5130MhU) {
                C5130MhU c5130MhU = (C5130MhU) obj;
                if (!csz.areEqual(this.A01, c5130MhU.A01) || this.A03 != c5130MhU.A03 || this.A02 != c5130MhU.A02 || !csz.areEqual(this.A00, c5130MhU.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A02, 2n6.A03(this.A03, 18k.A07(this.A01))) + 002.A04(this.A00);
    }

    public String toString() {
        List list = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        C5165Mi4 c5165Mi4 = this.A00;
        StringBuilder sbA0t = 001.A0t(list, "NotableEventsState(events=");
        sbA0t.append(", isLoading=");
        sbA0t.append(z);
        sbA0t.append(", isExpanded=");
        sbA0t.append(z2);
        return 18n.A0U(c5165Mi4, ", selectedEvent=", sbA0t);
    }
}
