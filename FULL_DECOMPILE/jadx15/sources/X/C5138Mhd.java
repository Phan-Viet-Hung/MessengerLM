package X;

/* JADX INFO: renamed from: X.Mhd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5138Mhd {
    public final String A00;
    public final boolean A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public C5138Mhd(String str, String str2, boolean z, boolean z2, String str3, String str4) {
        this.A04 = str;
        this.A00 = str2;
        this.A02 = str3;
        this.A01 = z;
        this.A05 = z2;
        this.A03 = str4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5138Mhd) {
                C5138Mhd c5138Mhd = (C5138Mhd) obj;
                if (!csz.areEqual(this.A04, c5138Mhd.A04) || !csz.areEqual(this.A00, c5138Mhd.A00) || !csz.areEqual(this.A02, c5138Mhd.A02) || this.A01 != c5138Mhd.A01 || this.A05 != c5138Mhd.A05 || !csz.A11() || !csz.areEqual(this.A03, c5138Mhd.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (2n6.A03(this.A05, 2n6.A03(this.A01, ((((18o.A03(this.A04) * 31) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A02)) * 31)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A00;
        String str3 = this.A02;
        boolean z = this.A01;
        boolean z2 = this.A05;
        String str4 = this.A03;
        StringBuilder sbA0w = 001.A0w("PageInfo(startCursor=", str);
        sbA0w.append(", endCursor=");
        sbA0w.append(str2);
        sbA0w.append(", deltaCursor=");
        sbA0w.append(str3);
        sbA0w.append(", hasNextPage=");
        sbA0w.append(z);
        sbA0w.append(", hasPreviousPage=");
        sbA0w.append(z2);
        sbA0w.append(", nextPageSize=");
        sbA0w.append((Object) null);
        return 4HX.A0l(", paginationError=", str4, sbA0w);
    }

    public C5138Mhd() {
        this(null, null, false, false, null, null);
    }
}
