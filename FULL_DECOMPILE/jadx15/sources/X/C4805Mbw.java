package X;

import android.net.Uri;

/* JADX INFO: renamed from: X.Mbw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4805Mbw {
    public final Uri A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;

    public C4805Mbw(Uri uri, Integer num, Integer num2, String str, String str2) {
        this.A00 = uri;
        this.A03 = str;
        this.A02 = num;
        this.A04 = str2;
        this.A01 = num2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4805Mbw) {
                C4805Mbw c4805Mbw = (C4805Mbw) obj;
                if (!this.A00.equals(c4805Mbw.A00) || !csz.areEqual(this.A03, c4805Mbw.A03) || this.A02 != c4805Mbw.A02 || !csz.areEqual(this.A04, c4805Mbw.A04) || this.A01 != c4805Mbw.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA07 = (18k.A07(this.A00) + 18o.A03(this.A03)) * 31;
        int iIntValue = this.A02.intValue();
        int iA0I = (Dhl.A0I(iIntValue != 0 ? "HIGH" : "LOW", iIntValue, iA07) + 4HW.A07(this.A04)) * 31;
        int iIntValue2 = this.A01.intValue();
        return 4HW.A09(iIntValue2 != 0 ? "ALL" : "NONE", iIntValue2, iA0I);
    }

    public String toString() {
        Uri uri = this.A00;
        String str = this.A03;
        Integer num = this.A02;
        String str2 = this.A04;
        Integer num2 = this.A01;
        StringBuilder sbA0t = 001.A0t(uri, "UnifiedResponseMediaItem(mediaURL=");
        sbA0t.append(", mimeType=");
        sbA0t.append(str);
        sbA0t.append(AbstractC1603L6w.A06(num, ", quality=", sbA0t) != 0 ? "HIGH" : "LOW");
        sbA0t.append(", sha256Hash=");
        sbA0t.append(str2);
        return AbstractC1602L6v.A16(AbstractC1603L6w.A06(num2, ", managementDisplayType=", sbA0t) != 0 ? "ALL" : "NONE", sbA0t);
    }
}
