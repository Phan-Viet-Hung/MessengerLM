package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0Z implements NR7 {
    public final 7HZ A00;
    public final InterfaceC6707NSb A01;
    public final MDR A02;
    public final Integer A03;
    public final Long A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;

    public N0Z(7HZ r1, InterfaceC6707NSb interfaceC6707NSb, MDR mdr, Integer num, Long l, Long l2, String str, String str2, String str3, String str4, boolean z) {
        18m.A1B(interfaceC6707NSb, str, r1);
        this.A01 = interfaceC6707NSb;
        this.A06 = str;
        this.A0A = z;
        this.A00 = r1;
        this.A03 = num;
        this.A08 = str2;
        this.A09 = str3;
        this.A07 = str4;
        this.A02 = mdr;
        this.A04 = l;
        this.A05 = l2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N0Z) {
                N0Z n0z = (N0Z) obj;
                if (!this.A01.equals(n0z.A01) || !this.A06.equals(n0z.A06) || this.A0A != n0z.A0A || this.A00 != n0z.A00 || this.A03 != n0z.A03 || !csz.areEqual(this.A08, n0z.A08) || !csz.areEqual(this.A09, n0z.A09) || !csz.areEqual(this.A07, n0z.A07) || this.A02 != n0z.A02 || !csz.areEqual(this.A04, n0z.A04) || !csz.areEqual(this.A05, n0z.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA05 = 002.A05(this.A00, 2n6.A03(this.A0A, 002.A06(this.A06, 18k.A07(this.A01))));
        int iIntValue = this.A03.intValue();
        switch (iIntValue) {
            case 0:
                str = "CREATE_CUSTOM";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "EDIT_SCHEDULE";
                break;
            default:
                str = "EDIT_SUBSCRIPTION";
                break;
        }
        return ((((((((((Dhl.A0I(str, iIntValue, iA05) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A04)) * 31) + 18l.A04(this.A05);
    }

    public String toString() {
        String str;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        String str2 = this.A06;
        boolean z = this.A0A;
        7HZ r9 = this.A00;
        Integer num = this.A03;
        String str3 = this.A08;
        String str4 = this.A09;
        String str5 = this.A07;
        MDR mdr = this.A02;
        Long l = this.A04;
        Long l2 = this.A05;
        StringBuilder sbA05 = AbstractC1605L6y.A05(interfaceC6707NSb, "EditTopicFragmentArgs(foaUserSession=", str2, z);
        sbA05.append(", entryPoint=");
        sbA05.append(r9);
        switch (AbstractC1603L6w.A06(num, ", mode=", sbA05)) {
            case 0:
                str = "CREATE_CUSTOM";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "EDIT_SCHEDULE";
                break;
            default:
                str = "EDIT_SUBSCRIPTION";
                break;
        }
        sbA05.append(str);
        sbA05.append(", topicId=");
        sbA05.append(str3);
        sbA05.append(", topicName=");
        sbA05.append(str4);
        sbA05.append(", topicEmoji=");
        sbA05.append(str5);
        sbA05.append(", initialCadence=");
        sbA05.append(mdr);
        sbA05.append(", initialDeliveryTime=");
        sbA05.append(l);
        return 18n.A0U(l2, ", initialStartDateTime=", sbA05);
    }
}
