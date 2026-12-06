package X;

import android.net.Uri;

/* JADX INFO: renamed from: X.McN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4831McN {
    public final Uri A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final C5152Mhr A06;
    public final C5152Mhr A07;
    public final Long A08;
    public final C5152Mhr A09;

    public C4831McN(Uri uri, Integer num, Long l, String str, String str2, String str3, String str4, C5152Mhr c5152Mhr, C5152Mhr c5152Mhr2, C5152Mhr c5152Mhr3) {
        this.A02 = str;
        this.A05 = str2;
        this.A00 = uri;
        this.A06 = c5152Mhr;
        this.A01 = num;
        this.A08 = l;
        this.A07 = c5152Mhr2;
        this.A09 = c5152Mhr3;
        this.A03 = str3;
        this.A04 = str4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4831McN) {
                C4831McN c4831McN = (C4831McN) obj;
                if (!csz.areEqual(this.A02, c4831McN.A02) || !csz.areEqual(this.A05, c4831McN.A05) || !csz.areEqual(this.A00, c4831McN.A00) || !csz.areEqual(this.A06, c4831McN.A06) || this.A01 != c4831McN.A01 || !csz.areEqual(this.A08, c4831McN.A08) || !csz.areEqual(this.A07, c4831McN.A07) || !csz.areEqual(this.A09, c4831McN.A09) || !csz.areEqual(this.A03, c4831McN.A03) || !csz.areEqual(this.A04, c4831McN.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = ((((((18o.A03(this.A02) * 31) + 18o.A03(this.A05)) * 31) + 002.A04(this.A00)) * 31) + 002.A04(this.A06)) * 31;
        Integer num = this.A01;
        return ((((((((AbstractC1603L6w.A05(num, AbstractC4551MUc.A00(num), iA03) + 002.A04(this.A08)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A09)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A04);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A05;
        Uri uri = this.A00;
        C5152Mhr c5152Mhr = this.A06;
        Integer num = this.A01;
        Long l = this.A08;
        C5152Mhr c5152Mhr2 = this.A07;
        C5152Mhr c5152Mhr3 = this.A09;
        String str3 = this.A03;
        String str4 = this.A04;
        StringBuilder sbA0w = 001.A0w("UnifiedResponseMediaSource(displayName=", str);
        AbstractC1604L6x.A1Q(sbA0w, str2);
        sbA0w.append(", uri=");
        sbA0w.append(uri);
        sbA0w.append(", favicon=");
        sbA0w.append(c5152Mhr);
        sbA0w.append(", sourceType=");
        sbA0w.append(AbstractC4551MUc.A00(num));
        sbA0w.append(", sourceTimestampMs=");
        sbA0w.append(l);
        sbA0w.append(", sourceAuthorMedia=");
        sbA0w.append(c5152Mhr2);
        sbA0w.append(", sourceMediaPreview=");
        sbA0w.append(c5152Mhr3);
        sbA0w.append(", sourceDateText=");
        sbA0w.append(str3);
        return 4HX.A0l(", sourceEntityId=", str4, sbA0w);
    }
}
