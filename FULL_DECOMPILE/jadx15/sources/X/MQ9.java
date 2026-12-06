package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ9 {
    public long A00;
    public long A01;
    public 5MI A02;
    public MI5 A03;
    public C6223N7b A04;
    public EnumC4088MBi A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ9) {
                MQ9 mq9 = (MQ9) obj;
                if (!csz.areEqual(this.A07, mq9.A07) || !csz.areEqual(this.A0A, mq9.A0A) || !csz.areEqual(this.A08, mq9.A08) || this.A05 != mq9.A05 || this.A02 != mq9.A02 || !csz.areEqual(this.A04, mq9.A04) || this.A03 != mq9.A03 || !csz.areEqual(this.A09, mq9.A09) || this.A00 != mq9.A00 || this.A01 != mq9.A01 || this.A06 != mq9.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = 002.A02(this.A01, 002.A02(this.A00, (((((((002.A05(this.A05, 002.A06(this.A08, 002.A06(this.A0A, 18k.A0A(this.A07)))) + 002.A04(this.A02)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A03)) * 31) + 4HW.A07(this.A09)) * 31));
        int iIntValue = this.A06.intValue();
        return 4HW.A09(1 != iIntValue ? "GRID" : "LIST", iIntValue, iA02);
    }

    public String toString() {
        String str;
        String str2 = this.A07;
        String str3 = this.A0A;
        String str4 = this.A08;
        EnumC4088MBi enumC4088MBi = this.A05;
        5MI r10 = this.A02;
        C6223N7b c6223N7b = this.A04;
        MI5 mi5 = this.A03;
        String str5 = this.A09;
        long j = this.A00;
        long j2 = this.A01;
        Integer num = this.A06;
        StringBuilder sbA0w = 001.A0w("MetaAiSuggestion(id=", str2);
        AbstractC1604L6x.A13(", text=", str3, str4, sbA0w);
        sbA0w.append(", promptMode=");
        sbA0w.append(enumC4088MBi);
        sbA0w.append(", promptAction=");
        sbA0w.append(r10);
        sbA0w.append(", promptIconUri=");
        sbA0w.append(c6223N7b);
        sbA0w.append(", promptIconType=");
        sbA0w.append(mi5);
        sbA0w.append(", promptImageUri=");
        sbA0w.append(str5);
        sbA0w.append(", absolutePosition=");
        sbA0w.append(j);
        sbA0w.append(", relativePosition=");
        sbA0w.append(j2);
        sbA0w.append(", promptLayout=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "GRID" : "LIST";
        } else {
            str = "null";
        }
        return AbstractC1602L6v.A16(str, sbA0w);
    }
}
