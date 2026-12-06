package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6E implements InterfaceC7007Nbc {
    public final long A00;
    public final N6F A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final Long A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;

    public N6E(N6F n6f, Integer num, Integer num2, Integer num3, Integer num4, Long l, String str, String str2, String str3, long j) {
        this.A01 = n6f;
        this.A05 = num;
        this.A09 = str;
        this.A04 = num2;
        this.A07 = str2;
        this.A03 = num3;
        this.A08 = str3;
        this.A06 = l;
        this.A00 = j;
        this.A02 = num4;
        boolean z = false;
        if (n6f != null && n6f.BqX()) {
            z = true;
        }
        this.A0A = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "imagine_result";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A0A;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public boolean DzX() {
        return true;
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
            if (obj instanceof N6E) {
                N6E n6e = (N6E) obj;
                if (!csz.areEqual(this.A01, n6e.A01) || this.A05 != n6e.A05 || !csz.areEqual(this.A09, n6e.A09) || this.A04 != n6e.A04 || !csz.areEqual(this.A07, n6e.A07) || !csz.areEqual(this.A03, n6e.A03) || !csz.areEqual(this.A08, n6e.A08) || !csz.areEqual(this.A06, n6e.A06) || this.A00 != n6e.A00 || !csz.areEqual(this.A02, n6e.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iA04 = 002.A04(this.A01) * 31;
        int iIntValue = this.A05.intValue();
        switch (iIntValue) {
            case 0:
                str = "GENERATING";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "READY";
                break;
            default:
                str = "FAILED";
                break;
        }
        int iA0I = (Dhl.A0I(str, iIntValue, iA04) + 18o.A03(this.A09)) * 31;
        int iIntValue2 = this.A04.intValue();
        switch (iIntValue2) {
            case 0:
                str2 = "IMAGINE";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str2 = "ANIMATE";
                break;
            default:
                str2 = "UNKNOWN";
                break;
        }
        return Dhl.A03(this.A00, (((((((Dhl.A0I(str2, iIntValue2, iA0I) + 18o.A03(this.A07)) * 31) + 002.A04(this.A03)) * 31) + 18o.A03(this.A08)) * 31) + 002.A04(this.A06)) * 31) + 18l.A04(this.A02);
    }

    public String toString() {
        String str;
        String str2;
        N6F n6f = this.A01;
        Integer num = this.A05;
        String str3 = this.A09;
        Integer num2 = this.A04;
        String str4 = this.A07;
        Integer num3 = this.A03;
        String str5 = this.A08;
        Long l = this.A06;
        long j = this.A00;
        Integer num4 = this.A02;
        StringBuilder sbA0t = 001.A0t(n6f, "ImagineResultSectionContent(mediaContent=");
        switch (AbstractC1603L6w.A06(num, ", status=", sbA0t)) {
            case 0:
                str = "GENERATING";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str = "READY";
                break;
            default:
                str = "FAILED";
                break;
        }
        sbA0t.append(str);
        sbA0t.append(", updateText=");
        sbA0t.append(str3);
        switch (AbstractC1603L6w.A06(num2, ", imagineType=", sbA0t)) {
            case 0:
                str2 = "IMAGINE";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                str2 = "ANIMATE";
                break;
            default:
                str2 = "UNKNOWN";
                break;
        }
        sbA0t.append(str2);
        sbA0t.append(", mimeType=");
        sbA0t.append(str4);
        sbA0t.append(", fileLength=");
        sbA0t.append(num3);
        sbA0t.append(", thumbnailRaw=");
        sbA0t.append(str5);
        sbA0t.append(", estimatedCompletionTimeMs=");
        sbA0t.append(l);
        sbA0t.append(", messageSentTimeMs=");
        sbA0t.append(j);
        return 18n.A0U(num4, ", durationSeconds=", sbA0t);
    }
}
