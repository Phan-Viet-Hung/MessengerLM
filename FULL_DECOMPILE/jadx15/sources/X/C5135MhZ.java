package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MhZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5135MhZ {
    public Float A02 = null;
    public Float A04 = null;
    public Float A03 = null;
    public Float A01 = null;
    public Float A00 = null;

    public C5135MhZ() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C5135MhZ A00() {
        Float fValueOf = Float.valueOf(19.0f);
        Float fValueOf2 = Float.valueOf(3.0f);
        Float fValueOf3 = Float.valueOf(4.0f);
        Float fValueOf4 = Float.valueOf(6.0f);
        Float fValueOf5 = Float.valueOf(48.0f);
        C5135MhZ c5135MhZ = new C5135MhZ();
        c5135MhZ.A02 = fValueOf;
        c5135MhZ.A04 = fValueOf2;
        c5135MhZ.A03 = fValueOf3;
        c5135MhZ.A01 = fValueOf4;
        c5135MhZ.A00 = fValueOf5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5135MhZ;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5135MhZ) {
                C5135MhZ c5135MhZ = (C5135MhZ) obj;
                if (!csz.areEqual(this.A02, c5135MhZ.A02) || !csz.areEqual(this.A04, c5135MhZ.A04) || !csz.areEqual(this.A03, c5135MhZ.A03) || !csz.areEqual(this.A01, c5135MhZ.A01) || !csz.areEqual(this.A00, c5135MhZ.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((002.A04(this.A02) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A01)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        Float f = this.A02;
        Float f2 = this.A04;
        Float f3 = this.A03;
        Float f4 = this.A01;
        Float f5 = this.A00;
        StringBuilder sbA0t = 001.A0t(f, "MetaAIPlannerBadgeMetrics(minHeightDp=");
        sbA0t.append(", verticalPaddingDp=");
        sbA0t.append(f2);
        sbA0t.append(", startPaddingDp=");
        sbA0t.append(f3);
        sbA0t.append(", endPaddingDp=");
        sbA0t.append(f4);
        return 18n.A0U(f5, ", cornerRadiusDp=", sbA0t);
    }
}
