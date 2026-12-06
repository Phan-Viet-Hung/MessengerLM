package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: renamed from: X.Mi4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5165Mi4 {
    public final long A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final List A0B;
    public final List A0C;

    public C5165Mi4(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, List list2, long j) {
        18m.A1C(str, str2, str3);
        csz.A0d(list);
        csz.A0q(list2, 12);
        this.A01 = num;
        this.A03 = str;
        this.A05 = str2;
        this.A02 = str3;
        this.A09 = str4;
        this.A08 = str5;
        this.A00 = j;
        this.A04 = str6;
        this.A06 = str7;
        this.A0A = str8;
        this.A0C = list;
        this.A07 = str9;
        this.A0B = list2;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return 4HV.A00(967);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "CONTEXTUAL";
            case 3:
                return "EVENT";
            default:
                return "BIRTHDAY";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5165Mi4) {
                C5165Mi4 c5165Mi4 = (C5165Mi4) obj;
                if (this.A01 != c5165Mi4.A01 || !this.A03.equals(c5165Mi4.A03) || !this.A05.equals(c5165Mi4.A05) || !this.A02.equals(c5165Mi4.A02) || !csz.areEqual(this.A09, c5165Mi4.A09) || !csz.areEqual(this.A08, c5165Mi4.A08) || this.A00 != c5165Mi4.A00 || !csz.areEqual(this.A04, c5165Mi4.A04) || !csz.areEqual(this.A06, c5165Mi4.A06) || !csz.areEqual(this.A0A, c5165Mi4.A0A) || !this.A0C.equals(c5165Mi4.A0C) || !csz.areEqual(this.A07, c5165Mi4.A07) || !this.A0B.equals(c5165Mi4.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return 18k.A08(this.A0B, (002.A05(this.A0C, (((((Dhl.A03(this.A00, (((002.A06(this.A02, 002.A06(this.A05, 002.A06(this.A03, 4HX.A06(num, A00(num)) * 31))) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A0A)) * 31) + 4HW.A07(this.A07)) * 31);
    }

    public String toString() {
        Integer num = this.A01;
        String str = this.A03;
        String str2 = this.A05;
        String str3 = this.A02;
        String str4 = this.A09;
        String str5 = this.A08;
        long j = this.A00;
        String str6 = this.A04;
        String str7 = this.A06;
        String str8 = this.A0A;
        List list = this.A0C;
        String str9 = this.A07;
        List list2 = this.A0B;
        StringBuilder sbA0v = 001.A0v("NotableEvent(type=");
        sbA0v.append(A00(num));
        sbA0v.append(7Bq.A00(298));
        sbA0v.append(str);
        sbA0v.append(", displayName=");
        sbA0v.append(str2);
        AbstractC1604L6x.A19(", contactFirstName=", str3, str4, sbA0v);
        sbA0v.append(", profilePictureLargeUrl=");
        sbA0v.append(str5);
        sbA0v.append(", eventDate=");
        sbA0v.append(j);
        sbA0v.append(", description=");
        sbA0v.append(str6);
        sbA0v.append(", eventId=");
        sbA0v.append(str7);
        sbA0v.append(", suggestedMessage=");
        sbA0v.append(str8);
        sbA0v.append(", suggestedMessages=");
        sbA0v.append(list);
        sbA0v.append(", icon=");
        sbA0v.append(str9);
        return 18n.A0U(list2, ", messageIds=", sbA0v);
    }
}
