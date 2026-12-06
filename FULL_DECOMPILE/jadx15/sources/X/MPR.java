package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPR {
    public EnumC4208MGa A00;
    public Integer A01;
    public String A02;
    public List A03;
    public java.util.Map A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPR) {
                MPR mpr = (MPR) obj;
                if (!csz.areEqual(this.A03, mpr.A03) || !csz.areEqual(this.A02, mpr.A02) || this.A00 != mpr.A00 || !csz.areEqual(this.A04, mpr.A04) || this.A01 != mpr.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = 002.A05(this.A04, 002.A05(this.A00, (18k.A07(this.A03) + 18o.A03(this.A02)) * 31));
        Integer num = this.A01;
        return iA05 + 4HX.A06(num, MTT.A00(num));
    }

    public String toString() {
        List list = this.A03;
        String str = this.A02;
        EnumC4208MGa enumC4208MGa = this.A00;
        java.util.Map map = this.A04;
        Integer num = this.A01;
        StringBuilder sbA0t = 001.A0t(list, "SuggestionCacheEntry(pills=");
        AbstractC1604L6x.A0z(enumC4208MGa, map, str, sbA0t);
        sbA0t.append(", state=");
        return AbstractC1602L6v.A16(num != null ? MTT.A00(num) : "null", sbA0t);
    }
}
