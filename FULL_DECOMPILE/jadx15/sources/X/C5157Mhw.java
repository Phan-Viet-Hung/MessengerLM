package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mhw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5157Mhw {
    public final EnumC4102MBw A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final MOS A06;
    public final String A07;
    public final String A08;

    public C5157Mhw(MOS mos, EnumC4102MBw enumC4102MBw, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        this.A03 = str;
        this.A00 = enumC4102MBw;
        this.A02 = num;
        this.A05 = str2;
        this.A07 = str3;
        this.A01 = num2;
        this.A04 = str4;
        this.A08 = str5;
        this.A06 = mos;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "TAP_TO_CONFIRM_CREATE_EVENT";
            case TonePalette.NEUTRAL /* 1 */:
                return "TAP_TO_CONFIRM_CANCEL_EVENT";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "TAP_TO_CONFIRM_UPDATE_EVENT";
            default:
                return "OTHER";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5157Mhw) {
                C5157Mhw c5157Mhw = (C5157Mhw) obj;
                if (!this.A03.equals(c5157Mhw.A03) || this.A00 != c5157Mhw.A00 || this.A02 != c5157Mhw.A02 || !this.A05.equals(c5157Mhw.A05) || !csz.areEqual(this.A07, c5157Mhw.A07) || this.A01 != c5157Mhw.A01 || !csz.areEqual(this.A04, c5157Mhw.A04) || !csz.areEqual(this.A08, c5157Mhw.A08) || !csz.areEqual(this.A06, c5157Mhw.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = 002.A05(this.A00, 18k.A0A(this.A03));
        Integer num = this.A02;
        int iA06 = (002.A06(this.A05, AbstractC1603L6w.A05(num, AbstractC4538MTp.A00(num), iA05)) + 18o.A03(this.A07)) * 31;
        Integer num2 = this.A01;
        return ((((AbstractC1603L6w.A05(num2, A00(num2), iA06) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A08)) * 31) + 18l.A04(this.A06);
    }

    public String toString() {
        String str = this.A03;
        EnumC4102MBw enumC4102MBw = this.A00;
        Integer num = this.A02;
        String str2 = this.A05;
        String str3 = this.A07;
        Integer num2 = this.A01;
        String str4 = this.A04;
        String str5 = this.A08;
        MOS mos = this.A06;
        StringBuilder sbA0w = 001.A0w("CalendarCta(label=", str);
        sbA0w.append(", state=");
        sbA0w.append(enumC4102MBw);
        sbA0w.append(", kind=");
        sbA0w.append(AbstractC4538MTp.A00(num));
        sbA0w.append(", toolCallId=");
        sbA0w.append(str2);
        sbA0w.append(", toastLabel=");
        sbA0w.append(str3);
        sbA0w.append(", analyticsAction=");
        sbA0w.append(A00(num2));
        AbstractC1604L6x.A1N(sbA0w, str4);
        sbA0w.append(", toolName=");
        sbA0w.append(str5);
        return 18n.A0U(mos, ", loggingContext=", sbA0w);
    }
}
