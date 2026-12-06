package X;

import android.net.Uri;

/* JADX INFO: renamed from: X.McQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4834McQ {
    public Uri A00;
    public Float A01;
    public Float A02;
    public Float A03;
    public Integer A04;
    public Integer A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public C4834McQ(Uri uri, Float f, Float f2, Float f3, Integer num, Integer num2, Long l, String str, String str2, String str3, String str4) {
        this.A07 = str;
        this.A09 = str2;
        this.A00 = uri;
        this.A0A = str3;
        this.A04 = num;
        this.A05 = num2;
        this.A06 = l;
        this.A02 = f;
        this.A03 = f2;
        this.A08 = str4;
        this.A01 = f3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4834McQ) {
                C4834McQ c4834McQ = (C4834McQ) obj;
                if (!this.A07.equals(c4834McQ.A07) || !this.A09.equals(c4834McQ.A09) || !csz.areEqual(this.A00, c4834McQ.A00) || !csz.areEqual(this.A0A, c4834McQ.A0A) || !csz.areEqual(this.A04, c4834McQ.A04) || !csz.areEqual(this.A05, c4834McQ.A05) || !csz.areEqual(this.A06, c4834McQ.A06) || !csz.areEqual(this.A02, c4834McQ.A02) || !csz.areEqual(this.A03, c4834McQ.A03) || !csz.areEqual(this.A08, c4834McQ.A08) || !csz.areEqual(this.A01, c4834McQ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((002.A06(this.A09, 18k.A0A(this.A07)) + 002.A04(this.A00)) * 31) + 18o.A03(this.A0A)) * 31) + 002.A04(this.A04)) * 31) + 002.A04(this.A05)) * 31) + 002.A04(this.A06)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A03)) * 31) + 18o.A03(this.A08)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str = this.A07;
        String str2 = this.A09;
        Uri uri = this.A00;
        String str3 = this.A0A;
        Integer num = this.A04;
        Integer num2 = this.A05;
        Long l = this.A06;
        Float f = this.A02;
        Float f2 = this.A03;
        String str4 = this.A08;
        Float f3 = this.A01;
        StringBuilder sbA0w = 001.A0w("Latex(callerContext=", str);
        sbA0w.append(", latexPlainTextExpression=");
        sbA0w.append(str2);
        sbA0w.append(", latexImageUri=");
        sbA0w.append(uri);
        sbA0w.append(", mimeType=");
        sbA0w.append(str3);
        sbA0w.append(", latexImageHeight=");
        sbA0w.append(num);
        sbA0w.append(", latexImageWidth=");
        sbA0w.append(num2);
        sbA0w.append(", imageId=");
        sbA0w.append(l);
        sbA0w.append(", fontHeight=");
        sbA0w.append(f);
        sbA0w.append(", padding=");
        sbA0w.append(f2);
        sbA0w.append(", contentHash=");
        sbA0w.append(str4);
        return 18n.A0U(f3, ", baselineFromBottom=", sbA0w);
    }
}
