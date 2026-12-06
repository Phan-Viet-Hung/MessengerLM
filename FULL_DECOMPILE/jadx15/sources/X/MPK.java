package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPK {
    public Integer A00;
    public String A01;
    public String A02;
    public List A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPK) {
                MPK mpk = (MPK) obj;
                if (!csz.areEqual(this.A01, mpk.A01) || this.A00 != mpk.A00 || !csz.areEqual(this.A02, mpk.A02) || !csz.areEqual(this.A03, mpk.A03) || !csz.areEqual(this.A04, mpk.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA0A = 18k.A0A(this.A01);
        int iIntValue = this.A00.intValue();
        return 18k.A08(this.A04, 002.A05(this.A03, 002.A06(this.A02, Dhl.A0I(1 != iIntValue ? "USER" : "ASSISTANT", iIntValue, iA0A))));
    }

    public String toString() {
        String str;
        String str2 = this.A01;
        Integer num = this.A00;
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "USER" : "ASSISTANT";
        } else {
            str = "null";
        }
        return AbstractC1600L6t.A12("CaptionBubbleData(stableKey=", str2, ", speaker=", str);
    }
}
