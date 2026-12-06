package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mhz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5160Mhz {
    public final Uri A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;

    public C5160Mhz(Uri uri, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        csz.A0n(str);
        csz.A0o(str2);
        this.A02 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A03 = str4;
        this.A05 = str5;
        this.A04 = str6;
        this.A08 = str7;
        this.A00 = uri;
        this.A01 = num;
        this.A09 = str8;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "SERVER";
            case TonePalette.NEUTRAL /* 1 */:
                return "CLIENT_GALLERY_IMAGE";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "CLIENT_GALLERY_ICON";
            default:
                return "CLIENT_GALLERY_PERMISSIONS";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5160Mhz) {
                C5160Mhz c5160Mhz = (C5160Mhz) obj;
                if (!this.A02.equals(c5160Mhz.A02) || !this.A06.equals(c5160Mhz.A06) || !csz.areEqual(this.A07, c5160Mhz.A07) || !csz.areEqual(this.A03, c5160Mhz.A03) || !csz.areEqual(this.A05, c5160Mhz.A05) || !csz.areEqual(this.A04, c5160Mhz.A04) || !csz.areEqual(this.A08, c5160Mhz.A08) || !csz.areEqual(this.A00, c5160Mhz.A00) || this.A01 != c5160Mhz.A01 || !csz.areEqual(this.A09, c5160Mhz.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (((((((((((002.A06(this.A06, 18k.A0A(this.A02)) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A08)) * 31) + 002.A04(this.A00)) * 31;
        Integer num = this.A01;
        return AbstractC1603L6w.A05(num, A00(num), iA06) + 4HW.A07(this.A09);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A06;
        String str3 = this.A07;
        String str4 = this.A03;
        String str5 = this.A05;
        String str6 = this.A04;
        String str7 = this.A08;
        Uri uri = this.A00;
        Integer num = this.A01;
        String str8 = this.A09;
        StringBuilder sbA0w = 001.A0w("ImagineCanvasBottomsheetItem(displayPrompt=", str);
        AbstractC1604L6x.A1N(sbA0w, str2);
        AbstractC1604L6x.A14(", promptFbt=", str3, str4, sbA0w);
        sbA0w.append(", mediaType=");
        sbA0w.append(str5);
        AbstractC1604L6x.A16(", imagineType=", str6, str7, sbA0w);
        sbA0w.append(", localImageUri=");
        sbA0w.append(uri);
        sbA0w.append(ANQ.A00(50));
        sbA0w.append(A00(num));
        return 4HX.A0l(", effectType=", str8, sbA0w);
    }
}
