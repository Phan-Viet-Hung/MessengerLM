package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5H implements InterfaceC6685NRf {
    public final EnumC4083MBd A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final boolean A04;

    public N5H(EnumC4083MBd enumC4083MBd, String str, String str2, List list, boolean z) {
        this.A02 = str;
        this.A01 = str2;
        this.A03 = list;
        this.A00 = enumC4083MBd;
        this.A04 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N5H) {
                N5H n5h = (N5H) obj;
                if (!csz.areEqual(this.A02, n5h.A02) || !csz.areEqual(this.A01, n5h.A01) || !csz.areEqual(this.A03, n5h.A03) || this.A00 != n5h.A00 || this.A04 != n5h.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, (002.A05(this.A03, ((18o.A03(this.A02) * 31) + 18o.A03(this.A01)) * 31) + 18l.A04(this.A00)) * 31);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A01;
        List list = this.A03;
        EnumC4083MBd enumC4083MBd = this.A00;
        boolean z = this.A04;
        StringBuilder sbA0w = 001.A0w("MapWidgetParams(staticMapUrl=", str);
        sbA0w.append(", darkThemeStaticMapUrl=");
        sbA0w.append(str2);
        sbA0w.append(", places=");
        sbA0w.append(list);
        sbA0w.append(", mapQueryStatus=");
        sbA0w.append(enumC4083MBd);
        return 7Bt.A0w(", placeDetailsOnly=", sbA0w, z);
    }
}
