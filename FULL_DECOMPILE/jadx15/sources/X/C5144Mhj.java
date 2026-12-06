package X;

/* JADX INFO: renamed from: X.Mhj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5144Mhj {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public C5144Mhj(String str, String str2, String str3, String str4, String str5, String str6) {
        this.A04 = str;
        this.A03 = str2;
        this.A00 = str3;
        this.A02 = str4;
        this.A01 = str5;
        this.A05 = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5144Mhj) {
                C5144Mhj c5144Mhj = (C5144Mhj) obj;
                if (!csz.areEqual(this.A04, c5144Mhj.A04) || !csz.areEqual(this.A03, c5144Mhj.A03) || !csz.areEqual(this.A00, c5144Mhj.A00) || !csz.areEqual(this.A02, c5144Mhj.A02) || !csz.areEqual(this.A01, c5144Mhj.A01) || !csz.areEqual(this.A05, c5144Mhj.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((18o.A03(this.A04) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A05);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A03;
        String str3 = this.A00;
        String str4 = this.A02;
        String str5 = this.A01;
        String str6 = this.A05;
        StringBuilder sbA0w = 001.A0w("AddressData(streetAddress=", str);
        sbA0w.append(", region=");
        sbA0w.append(str2);
        sbA0w.append(", country=");
        sbA0w.append(str3);
        sbA0w.append(", postalCode=");
        sbA0w.append(str4);
        sbA0w.append(", locality=");
        sbA0w.append(str5);
        return 4HX.A0l(", street=", str6, sbA0w);
    }

    public C5144Mhj() {
        this(null, null, null, null, null, null);
    }
}
