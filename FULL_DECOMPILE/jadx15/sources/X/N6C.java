package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6C implements InterfaceC7007Nbc {
    public final Integer A00;
    public final String A01;
    public final C4740Mas A02;
    public final boolean A03;
    public final boolean A04;
    public final Double A05;
    public final Long A06;
    public final String A07;
    public final List A08 = QJa.A00;
    public final List A09;

    public N6C(Double d, Integer num, Long l, String str, String str2, List list, C4740Mas c4740Mas, boolean z, boolean z2) {
        this.A01 = str;
        this.A07 = str2;
        this.A03 = z;
        this.A05 = d;
        this.A09 = list;
        this.A00 = num;
        this.A02 = c4740Mas;
        this.A04 = z2;
        this.A06 = l;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "progress_status";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N6C) {
                N6C n6c = (N6C) obj;
                if (!this.A01.equals(n6c.A01) || !csz.areEqual(this.A07, n6c.A07) || this.A03 != n6c.A03 || !csz.areEqual(this.A05, n6c.A05) || !csz.areEqual(this.A09, n6c.A09) || this.A00 != n6c.A00 || !csz.areEqual(this.A02, n6c.A02) || this.A04 != n6c.A04 || !csz.areEqual(this.A06, n6c.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA08;
        int iA03 = (((2n6.A03(this.A03, (18k.A0A(this.A01) + 18o.A03(this.A07)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A09)) * 31;
        Integer num = this.A00;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "WEB_SEARCH";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "META_SEARCH";
                    break;
                default:
                    str = "THINKING";
                    break;
            }
            iA08 = Dhj.A08(str, iIntValue);
        }
        return 2n6.A03(this.A04, (((iA03 + iA08) * 31) + 002.A04(this.A02)) * 31) + 18l.A04(this.A06);
    }

    public String toString() {
        String str;
        String str2 = this.A01;
        String str3 = this.A07;
        boolean z = this.A03;
        Double d = this.A05;
        List list = this.A09;
        Integer num = this.A00;
        C4740Mas c4740Mas = this.A02;
        boolean z2 = this.A04;
        Long l = this.A06;
        StringBuilder sbA0w = 001.A0w("ProgressStatusSectionContent(title=", str2);
        AbstractC1604L6x.A1S(sbA0w, str3);
        sbA0w.append(", isInProgress=");
        sbA0w.append(z);
        sbA0w.append(", thoughtDurationSec=");
        sbA0w.append(d);
        sbA0w.append(", metaSearchApps=");
        sbA0w.append(list);
        sbA0w.append(", icon=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "WEB_SEARCH";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "META_SEARCH";
                    break;
                default:
                    str = "THINKING";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0w.append(str);
        sbA0w.append(", embeddedScreens=");
        sbA0w.append(c4740Mas);
        sbA0w.append(", isThinkingStatus=");
        sbA0w.append(z2);
        return 18n.A0U(l, ", minDisplayDurationMs=", sbA0w);
    }
}
