package X;

import java.util.List;

/* JADX INFO: renamed from: X.MPw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4447MPw {
    public int A00;
    public MBZ A01;
    public EnumC4208MGa A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4447MPw) {
                C4447MPw c4447MPw = (C4447MPw) obj;
                if (this.A02 != c4447MPw.A02 || !this.A04.equals(c4447MPw.A04) || !this.A06.equals(c4447MPw.A06) || !csz.areEqual(this.A05, c4447MPw.A05) || this.A00 != c4447MPw.A00 || this.A01 != c4447MPw.A01 || this.A03 != c4447MPw.A03 || !this.A07.equals(c4447MPw.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08 = 0;
        int iA05 = 002.A05(this.A01, (((002.A06(this.A06, 002.A06(this.A04, 18k.A07(this.A02))) + 18o.A03(this.A05)) * 31) + this.A00) * 31);
        Integer num = this.A03;
        if (num != null) {
            int iIntValue = num.intValue();
            iA08 = Dhj.A08(1 != iIntValue ? "H_SCROLL" : "V_SCROLL", iIntValue);
        }
        return 18k.A08(this.A07, (iA05 + iA08) * 31);
    }

    public String toString() {
        String str;
        EnumC4208MGa enumC4208MGa = this.A02;
        String str2 = this.A04;
        String str3 = this.A06;
        String str4 = this.A05;
        int i = this.A00;
        MBZ mbz = this.A01;
        Integer num = this.A03;
        List list = this.A07;
        StringBuilder sbA0t = 001.A0t(enumC4208MGa, "ImagineCanvasHeader(type=");
        sbA0t.append(", imageId=");
        sbA0t.append(str2);
        AbstractC1604L6x.A14(", name=", str3, str4, sbA0t);
        sbA0t.append(", maxSelections=");
        sbA0t.append(i);
        sbA0t.append(", suggestionLayout=");
        sbA0t.append(mbz);
        sbA0t.append(", sectionLayout=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "H_SCROLL" : "V_SCROLL";
        } else {
            str = "null";
        }
        sbA0t.append(str);
        return 18n.A0U(list, ", bottomsheetItems=", sbA0t);
    }
}
