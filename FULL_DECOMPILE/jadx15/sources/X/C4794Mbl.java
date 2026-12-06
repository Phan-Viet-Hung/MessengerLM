package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mbl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4794Mbl {
    public Double A00 = null;
    public Integer A01 = null;
    public String A02 = null;
    public String A03 = null;

    public C4794Mbl() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4794Mbl) {
                C4794Mbl c4794Mbl = (C4794Mbl) obj;
                if (!csz.areEqual(this.A00, c4794Mbl.A00) || this.A01 != c4794Mbl.A01 || !csz.areEqual(this.A02, c4794Mbl.A02) || !csz.areEqual(this.A03, c4794Mbl.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = 002.A04(this.A00) * 31;
        Integer num = this.A01;
        return ((((iA04 + (num == null ? 0 : (-1446246010) + num.intValue())) * 31) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        Double d = this.A00;
        Integer num = this.A01;
        String str = this.A02;
        String str2 = this.A03;
        StringBuilder sbA0t = 001.A0t(d, "Rating3pData(overallRating=");
        sbA0t.append(", provider=");
        sbA0t.append(num != null ? "TRIP_ADVISOR" : "null");
        sbA0t.append(", attributionLink=");
        sbA0t.append(str);
        return 4HX.A0l(", imageLink=", str2, sbA0t);
    }
}
