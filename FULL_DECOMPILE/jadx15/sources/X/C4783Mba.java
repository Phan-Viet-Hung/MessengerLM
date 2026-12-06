package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4783Mba {
    public String A00 = null;
    public String A01 = null;
    public String A02 = null;

    public C4783Mba() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4783Mba) {
                C4783Mba c4783Mba = (C4783Mba) obj;
                if (!csz.areEqual(this.A00, c4783Mba.A00) || !csz.areEqual(this.A01, c4783Mba.A01) || !csz.areEqual(this.A02, c4783Mba.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((18o.A03(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        return 0SF.A1E("PlaceCategoryData(categoryId=", this.A00, ", displayName=", this.A01, ", topLevelCategoryName=", this.A02, ")");
    }
}
