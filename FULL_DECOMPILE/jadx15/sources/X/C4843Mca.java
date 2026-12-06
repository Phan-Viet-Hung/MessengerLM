package X;

import java.util.List;

/* JADX INFO: renamed from: X.Mca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4843Mca {
    public final int A00;
    public final C5144Mhj A01;
    public final Double A02;
    public final Float A03;
    public final Float A04;
    public final Integer A05;
    public final Integer A06;
    public final Integer A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final List A0I;
    public final boolean A0J;

    public C4843Mca(C5144Mhj c5144Mhj, Double d, Float f, Float f2, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i, boolean z) {
        this.A0B = str;
        this.A0E = str2;
        this.A0A = str3;
        this.A01 = c5144Mhj;
        this.A03 = f;
        this.A04 = f2;
        this.A00 = i;
        this.A0D = str4;
        this.A08 = str5;
        this.A09 = str6;
        this.A07 = num;
        this.A06 = num2;
        this.A0I = list;
        this.A0H = str7;
        this.A02 = d;
        this.A0C = str8;
        this.A05 = num3;
        this.A0F = str9;
        this.A0G = str10;
        this.A0J = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4843Mca) {
                C4843Mca c4843Mca = (C4843Mca) obj;
                if (!csz.areEqual(this.A0B, c4843Mca.A0B) || !csz.areEqual(this.A0E, c4843Mca.A0E) || !csz.areEqual(this.A0A, c4843Mca.A0A) || !csz.areEqual(this.A01, c4843Mca.A01) || !csz.areEqual(this.A03, c4843Mca.A03) || !csz.areEqual(this.A04, c4843Mca.A04) || this.A00 != c4843Mca.A00 || !csz.areEqual(this.A0D, c4843Mca.A0D) || !csz.areEqual(this.A08, c4843Mca.A08) || !csz.areEqual(this.A09, c4843Mca.A09) || this.A07 != c4843Mca.A07 || this.A06 != c4843Mca.A06 || !csz.areEqual(this.A0I, c4843Mca.A0I) || !csz.areEqual(this.A0H, c4843Mca.A0H) || !csz.areEqual(this.A02, c4843Mca.A02) || !csz.areEqual(this.A0C, c4843Mca.A0C) || this.A05 != c4843Mca.A05 || !csz.areEqual(this.A0F, c4843Mca.A0F) || !csz.areEqual(this.A0G, c4843Mca.A0G) || this.A0J != c4843Mca.A0J) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08;
        int iA03 = ((((((((((((((((((18o.A03(this.A0B) * 31) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A0A)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A04)) * 31) + this.A00) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A09)) * 31;
        Integer num = this.A07;
        int iA06 = (iA03 + (num == null ? 0 : 4HX.A06(num, AbstractC4536MTn.A00(num)))) * 31;
        Integer num2 = this.A06;
        int iA07 = (((((((((iA06 + (num2 == null ? 0 : 4HX.A06(num2, AbstractC4535MTm.A00(num2)))) * 31) + 002.A04(this.A0I)) * 31) + 18o.A03(this.A0H)) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A0C)) * 31;
        Integer num3 = this.A05;
        if (num3 == null) {
            iA08 = 0;
        } else {
            int iIntValue = num3.intValue();
            iA08 = Dhj.A08(1 != iIntValue ? "PLACE" : "MARKETPLACE_LISTING", iIntValue);
        }
        return 2n6.A02(this.A0J, (((((iA07 + iA08) * 31) + 18o.A03(this.A0F)) * 31) + 4HW.A07(this.A0G)) * 31);
    }

    public String toString() {
        String str;
        String str2 = this.A0B;
        String str3 = this.A0E;
        String str4 = this.A0A;
        C5144Mhj c5144Mhj = this.A01;
        Float f = this.A03;
        Float f2 = this.A04;
        int i = this.A00;
        String str5 = this.A0D;
        String str6 = this.A08;
        String str7 = this.A09;
        Integer num = this.A07;
        Integer num2 = this.A06;
        List list = this.A0I;
        String str8 = this.A0H;
        Double d = this.A02;
        String str9 = this.A0C;
        Integer num3 = this.A05;
        String str10 = this.A0F;
        String str11 = this.A0G;
        boolean z = this.A0J;
        StringBuilder sbA0v = 001.A0v("PlaceData(id=");
        AbstractC1604L6x.A1C(str2, str3, sbA0v);
        sbA0v.append(", description=");
        sbA0v.append(str4);
        sbA0v.append(", address=");
        sbA0v.append(c5144Mhj);
        sbA0v.append(", latitude=");
        sbA0v.append(f);
        sbA0v.append(", longitude=");
        sbA0v.append(f2);
        sbA0v.append(", locationNumericIndex=");
        sbA0v.append(i);
        sbA0v.append(", motivation=");
        sbA0v.append(str5);
        sbA0v.append(", category=");
        sbA0v.append(str6);
        sbA0v.append(", categoryId=");
        sbA0v.append(str7);
        sbA0v.append(", priceLevel=");
        sbA0v.append(num != null ? AbstractC4536MTn.A00(num) : "null");
        sbA0v.append(", openingStatus=");
        sbA0v.append(num2 != null ? AbstractC4535MTm.A00(num2) : "null");
        sbA0v.append(", openingHours=");
        sbA0v.append(list);
        sbA0v.append(", timezone=");
        sbA0v.append(str8);
        sbA0v.append(", rating=");
        sbA0v.append(d);
        AbstractC1604L6x.A1O(sbA0v, str9);
        sbA0v.append(ANQ.A00(50));
        if (num3 != null) {
            str = 1 - num3.intValue() != 0 ? "PLACE" : "MARKETPLACE_LISTING";
        } else {
            str = "null";
        }
        sbA0v.append(str);
        sbA0v.append(", price=");
        sbA0v.append(str10);
        sbA0v.append(", salePrice=");
        sbA0v.append(str11);
        return 7Bt.A0w(", isUnavailable=", sbA0v, z);
    }
}
