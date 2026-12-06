package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6G implements InterfaceC7007Nbc {
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;

    public N6G(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, boolean z) {
        18m.A1A(str, str2, str3);
        this.A04 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A02 = str4;
        this.A08 = list;
        this.A03 = str5;
        this.A06 = str6;
        this.A01 = str7;
        this.A00 = num;
        this.A09 = z;
        this.A0A = str8;
        this.A0B = str9;
        this.A0C = str10;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return Fv2.A00(382);
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        String str = this.A02;
        List listA0E = 3Bc.A0E(str != null ? C5240MkM.A00(09E.A04(str), 0Rv.A00, 0Rv.A01, "image/jpeg", null) : null);
        List list = this.A08;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA02.add(C5240MkM.A00(09E.A04(001.A0n(it)), 0Rv.A00, 0Rv.A01, "image/jpeg", null));
        }
        ArrayList arrayListA1D = QJb.A1D(arrayListA02, listA0E);
        if (!(arrayListA1D instanceof Collection) || !arrayListA1D.isEmpty()) {
            Iterator it2 = arrayListA1D.iterator();
            while (it2.hasNext()) {
                if (C5240MkM.A01(it2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N6G) {
                N6G n6g = (N6G) obj;
                if (!this.A04.equals(n6g.A04) || !this.A07.equals(n6g.A07) || !this.A05.equals(n6g.A05) || !csz.areEqual(this.A02, n6g.A02) || !this.A08.equals(n6g.A08) || !csz.areEqual(this.A03, n6g.A03) || !csz.areEqual(this.A06, n6g.A06) || !csz.areEqual(this.A01, n6g.A01) || this.A00 != n6g.A00 || this.A09 != n6g.A09 || !csz.areEqual(this.A0A, n6g.A0A) || !csz.areEqual(this.A0B, n6g.A0B) || !csz.areEqual(this.A0C, n6g.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08;
        int iA05 = (((((002.A05(this.A08, (002.A06(this.A05, 002.A06(this.A07, 18k.A0A(this.A04))) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A01)) * 31;
        Integer num = this.A00;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            iA08 = Dhj.A08(1 != iIntValue ? "CATALOG" : "MARKETPLACE", iIntValue);
        }
        return ((((2n6.A03(this.A09, (iA05 + iA08) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A0B)) * 31) + 4HW.A07(this.A0C);
    }

    public String toString() {
        String str;
        String str2 = this.A04;
        String str3 = this.A07;
        String str4 = this.A05;
        String str5 = this.A02;
        List list = this.A08;
        String str6 = this.A03;
        String str7 = this.A06;
        String str8 = this.A01;
        Integer num = this.A00;
        boolean z = this.A09;
        String str9 = this.A0A;
        String str10 = this.A0B;
        String str11 = this.A0C;
        StringBuilder sbA0v = 001.A0v("ProductItemCardSectionContent(productId=");
        AbstractC1604L6x.A1D(str2, str3, sbA0v);
        AbstractC1604L6x.A14(", productUrl=", str4, str5, sbA0v);
        sbA0v.append(", additionalImageUrls=");
        sbA0v.append(list);
        sbA0v.append(", price=");
        sbA0v.append(str6);
        sbA0v.append(", salePrice=");
        sbA0v.append(str7);
        sbA0v.append(", brand=");
        sbA0v.append(str8);
        sbA0v.append(", sourceType=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "CATALOG" : "MARKETPLACE";
        } else {
            str = "null";
        }
        sbA0v.append(str);
        sbA0v.append(", isUnavailable=");
        sbA0v.append(z);
        sbA0v.append(", adTrackingCode=");
        sbA0v.append(str9);
        sbA0v.append(", catalogId=");
        sbA0v.append(str10);
        return 4HX.A0l(", checkoutEligibilityType=", str11, sbA0v);
    }
}
