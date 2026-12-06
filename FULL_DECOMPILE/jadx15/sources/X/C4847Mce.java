package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: renamed from: X.Mce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4847Mce {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public C4409MOk A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public List A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "LOCKING";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "TAKE";
            case 3:
                return "CONFIDENCE";
            default:
                return "AMOUNT";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4847Mce) {
                C4847Mce c4847Mce = (C4847Mce) obj;
                if (this.A08 != c4847Mce.A08 || this.A07 != c4847Mce.A07 || !csz.areEqual(this.A0E, c4847Mce.A0E) || !csz.areEqual(this.A06, c4847Mce.A06) || !csz.areEqual(this.A0C, c4847Mce.A0C) || this.A0J != c4847Mce.A0J || this.A04 != c4847Mce.A04 || !csz.areEqual(this.A0D, c4847Mce.A0D) || !csz.areEqual(this.A09, c4847Mce.A09) || this.A03 != c4847Mce.A03 || this.A02 != c4847Mce.A02 || this.A05 != c4847Mce.A05 || this.A01 != c4847Mce.A01 || this.A0I != c4847Mce.A0I || this.A0L != c4847Mce.A0L || this.A0K != c4847Mce.A0K || this.A0M != c4847Mce.A0M || this.A00 != c4847Mce.A00 || !csz.areEqual(this.A0G, c4847Mce.A0G) || !csz.areEqual(this.A0A, c4847Mce.A0A) || !csz.areEqual(this.A0B, c4847Mce.A0B) || !csz.areEqual(this.A0H, c4847Mce.A0H) || !csz.areEqual(this.A0F, c4847Mce.A0F)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        Integer num = this.A08;
        int iA06 = 4HX.A06(num, A00(num)) * 31;
        int iIntValue = this.A07.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "ERROR";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "LOADED";
                break;
            default:
                str = "LOADING";
                break;
        }
        return 002.A05(this.A0H, (002.A06(this.A0A, 002.A06(this.A0G, (2n6.A03(this.A0M, 2n6.A03(this.A0K, 2n6.A03(this.A0L, 2n6.A03(this.A0I, (((((((((((((2n6.A03(this.A0J, (((002.A06(this.A0E, Dhl.A0I(str, iIntValue, iA06)) + 002.A04(this.A06)) * 31) + 18o.A03(this.A0C)) * 31) + this.A04) * 31) + 18o.A03(this.A0D)) * 31) + 002.A04(this.A09)) * 31) + this.A03) * 31) + this.A02) * 31) + this.A05) * 31) + this.A01) * 31)))) + this.A00) * 31)) + 18o.A03(this.A0B)) * 31) + 4HW.A07(this.A0F);
    }

    public String toString() {
        String str;
        Integer num = this.A08;
        Integer num2 = this.A07;
        String str2 = this.A0E;
        C4409MOk c4409MOk = this.A06;
        String str3 = this.A0C;
        boolean z = this.A0J;
        int i = this.A04;
        String str4 = this.A0D;
        Integer num3 = this.A09;
        int i2 = this.A03;
        int i3 = this.A02;
        int i4 = this.A05;
        int i5 = this.A01;
        boolean z2 = this.A0I;
        boolean z3 = this.A0L;
        boolean z4 = this.A0K;
        boolean z5 = this.A0M;
        int i6 = this.A00;
        String str5 = this.A0G;
        String str6 = this.A0A;
        String str7 = this.A0B;
        List list = this.A0H;
        String str8 = this.A0F;
        StringBuilder sbA0v = 001.A0v("ArenaFoaPickState(screen=");
        sbA0v.append(num != null ? A00(num) : "null");
        sbA0v.append(", loadState=");
        if (num2 != null) {
            switch (num2.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "ERROR";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "LOADED";
                    break;
                default:
                    str = "LOADING";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0v.append(str);
        sbA0v.append(", marketTitle=");
        sbA0v.append(str2);
        sbA0v.append(", outcome=");
        sbA0v.append(c4409MOk);
        sbA0v.append(", categoryIconUrl=");
        sbA0v.append(str3);
        sbA0v.append(", isClosed=");
        sbA0v.append(z);
        sbA0v.append(", points=");
        sbA0v.append(i);
        sbA0v.append(", customAmount=");
        sbA0v.append(str4);
        sbA0v.append(", walletBalance=");
        sbA0v.append(num3);
        sbA0v.append(", minimumPoints=");
        sbA0v.append(i2);
        sbA0v.append(", maximumPoints=");
        sbA0v.append(i3);
        sbA0v.append(", pointsStep=");
        sbA0v.append(i4);
        sbA0v.append(", maxAmountDigits=");
        sbA0v.append(i5);
        sbA0v.append(", isAmountValid=");
        sbA0v.append(z2);
        sbA0v.append(", submitting=");
        sbA0v.append(z3);
        sbA0v.append(", submitError=");
        sbA0v.append(z4);
        sbA0v.append(", takeSubmitError=");
        sbA0v.append(z5);
        sbA0v.append(", countdownSeconds=");
        sbA0v.append(i6);
        sbA0v.append(", takeText=");
        sbA0v.append(str5);
        sbA0v.append(", authorId=");
        sbA0v.append(str6);
        sbA0v.append(", authorName=");
        sbA0v.append(str7);
        sbA0v.append(", confidences=");
        sbA0v.append(list);
        return 4HX.A0l(", selectedConfidenceId=", str8, sbA0v);
    }
}
