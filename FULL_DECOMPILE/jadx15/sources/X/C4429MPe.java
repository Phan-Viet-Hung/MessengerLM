package X;

import java.util.List;

/* JADX INFO: renamed from: X.MPe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4429MPe {
    public int A00;
    public EnumC4208MGa A01;
    public Integer A02;
    public String A03;
    public String A04;
    public List A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4429MPe) {
                C4429MPe c4429MPe = (C4429MPe) obj;
                if (this.A01 != c4429MPe.A01 || !csz.areEqual(this.A04, c4429MPe.A04) || this.A00 != c4429MPe.A00 || this.A02 != c4429MPe.A02 || !csz.areEqual(this.A05, c4429MPe.A05) || !csz.areEqual(this.A03, c4429MPe.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08;
        int iA06 = (002.A06(this.A04, 18k.A07(this.A01)) + this.A00) * 31;
        Integer num = this.A02;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            iA08 = Dhj.A08(1 != iIntValue ? "TEXT_WITH_SUPERSCRIPT" : "IMAGE_WITH_TEXT", iIntValue);
        }
        return 4HW.A08(this.A03, 002.A05(this.A05, (iA06 + iA08) * 31));
    }

    public String toString() {
        String str;
        EnumC4208MGa enumC4208MGa = this.A01;
        String str2 = this.A04;
        int i = this.A00;
        Integer num = this.A02;
        List list = this.A05;
        String str3 = this.A03;
        StringBuilder sbA0t = 001.A0t(enumC4208MGa, "ImagineEditCanvasPill(type=");
        sbA0t.append(", name=");
        sbA0t.append(str2);
        sbA0t.append(", maxSelections=");
        sbA0t.append(i);
        sbA0t.append(", layout=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "TEXT_WITH_SUPERSCRIPT" : "IMAGE_WITH_TEXT";
        } else {
            str = "null";
        }
        sbA0t.append(str);
        sbA0t.append(", suggestionItems=");
        sbA0t.append(list);
        return 4HX.A0l(", id=", str3, sbA0t);
    }
}
