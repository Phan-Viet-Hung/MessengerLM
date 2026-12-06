package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPT {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPT) {
                MPT mpt = (MPT) obj;
                if (!csz.areEqual(this.A04, mpt.A04) || !csz.areEqual(this.A03, mpt.A03) || !csz.areEqual(this.A01, mpt.A01) || !csz.areEqual(this.A02, mpt.A02) || this.A00 != mpt.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (002.A06(this.A01, (18k.A0A(this.A04) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A02)) * 31;
        int iIntValue = this.A00.intValue();
        return 4HW.A09(1 != iIntValue ? "ACTION" : "NAVIGATION", iIntValue, iA06);
    }

    public String toString() {
        String str;
        String str2 = this.A04;
        String str3 = this.A03;
        String str4 = this.A01;
        String str5 = this.A02;
        Integer num = this.A00;
        StringBuilder sbA0w = 001.A0w("ActionListRow(title=", str2);
        AbstractC1604L6x.A1Q(sbA0w, str3);
        sbA0w.append(", action=");
        sbA0w.append(str4);
        sbA0w.append(", iconUri=");
        sbA0w.append(str5);
        sbA0w.append(", rowType=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "ACTION" : "NAVIGATION";
        } else {
            str = "null";
        }
        return AbstractC1602L6v.A16(str, sbA0w);
    }
}
