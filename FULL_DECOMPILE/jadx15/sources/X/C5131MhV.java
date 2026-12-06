package X;

import java.util.List;

/* JADX INFO: renamed from: X.MhV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5131MhV {
    public final C4795Mbm A00;
    public final C4795Mbm A01;
    public final List A02;
    public final boolean A03;

    public C5131MhV(C4795Mbm c4795Mbm, C4795Mbm c4795Mbm2, List list, boolean z) {
        this.A02 = list;
        this.A03 = z;
        this.A01 = c4795Mbm;
        this.A00 = c4795Mbm2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5131MhV) {
                C5131MhV c5131MhV = (C5131MhV) obj;
                if (!csz.areEqual(this.A02, c5131MhV.A02) || this.A03 != c5131MhV.A03 || !csz.areEqual(this.A01, c5131MhV.A01) || !csz.areEqual(this.A00, c5131MhV.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A03, 002.A04(this.A02) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        List list = this.A02;
        boolean z = this.A03;
        C4795Mbm c4795Mbm = this.A01;
        C4795Mbm c4795Mbm2 = this.A00;
        StringBuilder sbA0t = 001.A0t(list, "NuxBody(sections=");
        sbA0t.append(", notNowButtonEnabled=");
        sbA0t.append(z);
        sbA0t.append(", mainBody=");
        sbA0t.append(c4795Mbm);
        return 18n.A0U(c4795Mbm2, ", additionalSetting=", sbA0t);
    }

    public C5131MhV() {
        this(null, null, null, false);
    }
}
