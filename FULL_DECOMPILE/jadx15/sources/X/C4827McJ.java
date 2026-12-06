package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4827McJ {
    public int A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public boolean A07;
    public boolean A08;

    public static final C4827McJ A00(Integer num, Integer num2, String str, String str2, String str3, List list, int i, boolean z, boolean z2) {
        csz.A0o(str);
        csz.A0i(list);
        C4827McJ c4827McJ = new C4827McJ();
        c4827McJ.A08 = z;
        c4827McJ.A03 = str;
        c4827McJ.A04 = str2;
        c4827McJ.A05 = str3;
        c4827McJ.A07 = z2;
        c4827McJ.A06 = list;
        c4827McJ.A00 = i;
        c4827McJ.A02 = num;
        c4827McJ.A01 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4827McJ;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4827McJ) {
                C4827McJ c4827McJ = (C4827McJ) obj;
                if (this.A08 != c4827McJ.A08 || !csz.areEqual(this.A03, c4827McJ.A03) || !csz.areEqual(this.A04, c4827McJ.A04) || !csz.areEqual(this.A05, c4827McJ.A05) || this.A07 != c4827McJ.A07 || !csz.areEqual(this.A06, c4827McJ.A06) || this.A00 != c4827McJ.A00 || !csz.areEqual(this.A02, c4827McJ.A02) || !csz.areEqual(this.A01, c4827McJ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((002.A05(this.A06, 2n6.A03(this.A07, (((002.A06(this.A03, 4HW.A0A(this.A08)) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A05)) * 31)) + this.A00) * 31) + 002.A04(this.A02)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        boolean z = this.A08;
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A05;
        boolean z2 = this.A07;
        List list = this.A06;
        int i = this.A00;
        Integer num = this.A02;
        Integer num2 = this.A01;
        StringBuilder sbA0u = 18l.A0u("UIState(regeneratingImage=", z);
        AbstractC1604L6x.A1O(sbA0u, str);
        sbA0u.append(", memeName=");
        sbA0u.append(str2);
        sbA0u.append(", templateId=");
        sbA0u.append(str3);
        sbA0u.append(", isVideo=");
        sbA0u.append(z2);
        sbA0u.append(", allImages=");
        sbA0u.append(list);
        sbA0u.append(", selectedImageIndex=");
        sbA0u.append(i);
        sbA0u.append(", selectedImageWidth=");
        sbA0u.append(num);
        return 18n.A0U(num2, ", selectedImageHeight=", sbA0u);
    }
}
