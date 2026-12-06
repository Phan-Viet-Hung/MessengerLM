package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Max, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4745Max {
    public MIZ A01 = null;
    public 3IL A00 = null;

    public C4745Max() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4745Max) {
                C4745Max c4745Max = (C4745Max) obj;
                if (!csz.areEqual(this.A01, c4745Max.A01) || this.A00 != c4745Max.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1600L6t.A06(002.A04(this.A01) * 31, 002.A04(this.A00));
    }

    public String toString() {
        MIZ miz = this.A01;
        3IL r3 = this.A00;
        StringBuilder sbA0t = 001.A0t(miz, "CdsButtonOverrides(borderColor=");
        sbA0t.append(", textColor=");
        sbA0t.append(r3);
        AbstractC1604L6x.A1L(sbA0t, null);
        sbA0t.append(", cornerRadiusDp=");
        return AbstractC1602L6v.A16("null", sbA0t);
    }
}
