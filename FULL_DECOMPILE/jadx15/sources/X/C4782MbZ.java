package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4782MbZ {
    public String A02 = null;
    public Integer A00 = null;
    public String A01 = null;

    public C4782MbZ() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4782MbZ) {
                C4782MbZ c4782MbZ = (C4782MbZ) obj;
                if (!csz.areEqual(this.A02, c4782MbZ.A02) || this.A00 != c4782MbZ.A00 || !csz.areEqual(this.A01, c4782MbZ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 18o.A03(this.A02) * 31;
        Integer num = this.A00;
        return ((iA03 + (num == null ? 0 : (-1446246010) + num.intValue())) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A02;
        Integer num = this.A00;
        return 0SF.A1E("Photo3pData(photoLink=", str, ", provider=", num != null ? "TRIP_ADVISOR" : "null", ", attributionLink=", this.A01, ")");
    }
}
