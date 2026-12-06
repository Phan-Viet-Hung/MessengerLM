package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mbz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4807Mbz {
    public final Uri A00;
    public final Integer A01;
    public final Integer A02;
    public final Integer A03;
    public final String A04;
    public final String A05;

    public C4807Mbz(Uri uri, Integer num, Integer num2, Integer num3, String str, String str2) {
        csz.A0f(uri);
        this.A04 = str;
        this.A05 = str2;
        this.A00 = uri;
        this.A02 = num;
        this.A03 = num2;
        this.A01 = num3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4807Mbz) {
                C4807Mbz c4807Mbz = (C4807Mbz) obj;
                if (!csz.areEqual(this.A04, c4807Mbz.A04) || !csz.areEqual(this.A05, c4807Mbz.A05) || !this.A00.equals(c4807Mbz.A00) || this.A02 != c4807Mbz.A02 || !csz.areEqual(this.A03, c4807Mbz.A03) || !csz.areEqual(this.A01, c4807Mbz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA08;
        int iA05 = 002.A05(this.A00, (18k.A0A(this.A04) + 18o.A03(this.A05)) * 31);
        Integer num = this.A02;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "VIDEO";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "OTHER";
                    break;
                default:
                    str = "PHOTO";
                    break;
            }
            iA08 = Dhj.A08(str, iIntValue);
        }
        return ((((iA05 + iA08) * 31) + 002.A04(this.A03)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str;
        String str2 = this.A04;
        String str3 = this.A05;
        Uri uri = this.A00;
        Integer num = this.A02;
        Integer num2 = this.A03;
        Integer num3 = this.A01;
        StringBuilder sbA0w = 001.A0w("PickedMedia(mediaId=", str2);
        sbA0w.append(", thumbnailPath=");
        sbA0w.append(str3);
        sbA0w.append(", originalUri=");
        sbA0w.append(uri);
        sbA0w.append(", mediaType=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "VIDEO";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "OTHER";
                    break;
                default:
                    str = "PHOTO";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0w.append(str);
        sbA0w.append(", width=");
        sbA0w.append(num2);
        return 18n.A0U(num3, ", height=", sbA0w);
    }
}
