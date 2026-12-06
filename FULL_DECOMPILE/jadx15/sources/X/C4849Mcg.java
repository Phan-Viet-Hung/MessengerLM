package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: renamed from: X.Mcg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4849Mcg {
    public MCM A00;
    public C4820McC A01;
    public C4383MNk A02;
    public C4385MNm A03;
    public Boolean A04;
    public Double A05;
    public Double A06;
    public Double A07;
    public Double A08;
    public Integer A09;
    public Integer A0A;
    public Integer A0B;
    public Integer A0C;
    public Integer A0D;
    public Integer A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public List A0U;
    public List A0V;
    public List A0W;
    public List A0X;
    public List A0Y;
    public List A0Z;
    public List A0a;
    public List A0b;
    public List A0c;
    public List A0d;
    public List A0e;
    public List A0f;
    public List A0g;
    public List A0h;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "HIGH";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "MEDIUM";
            case 3:
                return "LOW";
            default:
                return "UNKNOWN";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4849Mcg) {
                C4849Mcg c4849Mcg = (C4849Mcg) obj;
                if (!csz.areEqual(this.A0N, c4849Mcg.A0N) || !csz.areEqual(this.A0O, c4849Mcg.A0O) || !csz.areEqual(this.A0S, c4849Mcg.A0S) || !csz.areEqual(this.A0P, c4849Mcg.A0P) || !csz.areEqual(this.A0G, c4849Mcg.A0G) || !csz.areEqual(this.A0T, c4849Mcg.A0T) || !csz.areEqual(this.A0K, c4849Mcg.A0K) || !csz.areEqual(this.A0L, c4849Mcg.A0L) || !csz.areEqual(this.A0M, c4849Mcg.A0M) || this.A0D != c4849Mcg.A0D || this.A0E != c4849Mcg.A0E || !csz.areEqual(this.A06, c4849Mcg.A06) || !csz.areEqual(this.A0C, c4849Mcg.A0C) || !csz.areEqual(this.A07, c4849Mcg.A07) || !csz.areEqual(this.A08, c4849Mcg.A08) || !csz.areEqual(this.A0a, c4849Mcg.A0a) || !csz.areEqual(this.A0h, c4849Mcg.A0h) || !csz.areEqual(this.A0d, c4849Mcg.A0d) || !csz.areEqual(this.A0F, c4849Mcg.A0F) || !csz.areEqual(this.A0J, c4849Mcg.A0J) || this.A0A != c4849Mcg.A0A || this.A00 != c4849Mcg.A00 || !csz.areEqual(this.A0H, c4849Mcg.A0H) || !csz.areEqual(this.A0I, c4849Mcg.A0I) || !csz.areEqual(this.A0g, c4849Mcg.A0g) || !csz.areEqual(this.A0f, c4849Mcg.A0f) || !csz.areEqual(this.A01, c4849Mcg.A01) || !csz.areEqual(this.A0Z, c4849Mcg.A0Z) || !csz.areEqual(this.A0Q, c4849Mcg.A0Q) || !csz.areEqual(this.A0R, c4849Mcg.A0R) || !csz.areEqual(this.A0U, c4849Mcg.A0U) || !csz.areEqual(this.A02, c4849Mcg.A02) || !csz.areEqual(this.A0W, c4849Mcg.A0W) || !csz.areEqual(this.A0Y, c4849Mcg.A0Y) || !csz.areEqual(this.A0X, c4849Mcg.A0X) || !csz.areEqual(this.A0V, c4849Mcg.A0V) || !csz.areEqual(this.A0e, c4849Mcg.A0e) || !csz.areEqual(this.A0b, c4849Mcg.A0b) || !csz.areEqual(this.A0c, c4849Mcg.A0c) || this.A09 != c4849Mcg.A09 || !csz.areEqual(this.A03, c4849Mcg.A03) || !csz.areEqual(this.A05, c4849Mcg.A05) || !csz.areEqual(this.A0B, c4849Mcg.A0B) || !csz.A11() || !csz.areEqual(this.A04, c4849Mcg.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = ((((((((((((((((18o.A03(this.A0N) * 31) + 18o.A03(this.A0O)) * 31) + 18o.A03(this.A0S)) * 31) + 18o.A03(this.A0P)) * 31) + 18o.A03(this.A0G)) * 31) + 18o.A03(this.A0T)) * 31) + 18o.A03(this.A0K)) * 31) + 18o.A03(this.A0L)) * 31) + 18o.A03(this.A0M)) * 31;
        Integer num = this.A0D;
        int iA06 = (iA03 + (num == null ? 0 : 4HX.A06(num, AbstractC4535MTm.A00(num)))) * 31;
        Integer num2 = this.A0E;
        int iA05 = (((002.A05(this.A0d, 002.A05(this.A0h, 002.A05(this.A0a, (((((((((iA06 + (num2 == null ? 0 : 4HX.A06(num2, AbstractC4536MTn.A00(num2)))) * 31) + 002.A04(this.A06)) * 31) + 002.A04(this.A0C)) * 31) + 002.A04(this.A07)) * 31) + 002.A04(this.A08)) * 31))) + 18o.A03(this.A0F)) * 31) + 18o.A03(this.A0J)) * 31;
        Integer num3 = this.A0A;
        int iA07 = (((((((((((((((((((((((((((((((((((((iA05 + (num3 == null ? 0 : 4HX.A06(num3, AbstractC4535MTm.A00(num3)))) * 31) + 002.A04(this.A00)) * 31) + 18o.A03(this.A0H)) * 31) + 18o.A03(this.A0I)) * 31) + 002.A04(this.A0g)) * 31) + 002.A04(this.A0f)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A0Z)) * 31) + 18o.A03(this.A0Q)) * 31) + 18o.A03(this.A0R)) * 31) + 002.A04(this.A0U)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A0W)) * 31) + 002.A04(this.A0Y)) * 31) + 002.A04(this.A0X)) * 31) + 002.A04(this.A0V)) * 31) + 002.A04(this.A0e)) * 31) + 002.A04(this.A0b)) * 31) + 002.A04(this.A0c)) * 31;
        Integer num4 = this.A09;
        return (AbstractC1600L6t.A06((((((iA07 + (num4 == null ? 0 : 4HX.A06(num4, A00(num4)))) * 31) + 002.A04(this.A03)) * 31) + 002.A04(this.A05)) * 31, 002.A04(this.A0B)) * 31) + 18l.A04(this.A04);
    }

    public String toString() {
        String str = this.A0N;
        String str2 = this.A0O;
        String str3 = this.A0S;
        String str4 = this.A0P;
        String str5 = this.A0G;
        String str6 = this.A0T;
        String str7 = this.A0K;
        String str8 = this.A0L;
        String str9 = this.A0M;
        Integer num = this.A0D;
        Integer num2 = this.A0E;
        Double d = this.A06;
        Integer num3 = this.A0C;
        Double d2 = this.A07;
        Double d3 = this.A08;
        List list = this.A0a;
        List list2 = this.A0h;
        List list3 = this.A0d;
        String str10 = this.A0F;
        String str11 = this.A0J;
        Integer num4 = this.A0A;
        MCM mcm = this.A00;
        String str12 = this.A0H;
        String str13 = this.A0I;
        List list4 = this.A0g;
        List list5 = this.A0f;
        C4820McC c4820McC = this.A01;
        List list6 = this.A0Z;
        String str14 = this.A0Q;
        String str15 = this.A0R;
        List list7 = this.A0U;
        C4383MNk c4383MNk = this.A02;
        List list8 = this.A0W;
        List list9 = this.A0Y;
        List list10 = this.A0X;
        List list11 = this.A0V;
        List list12 = this.A0e;
        List list13 = this.A0b;
        List list14 = this.A0c;
        Integer num5 = this.A09;
        C4385MNm c4385MNm = this.A03;
        Double d4 = this.A05;
        Integer num6 = this.A0B;
        Boolean bool = this.A04;
        StringBuilder sbA0w = 001.A0w("RichPlaceDetails(placeId=", str);
        sbA0w.append(", richSummary=");
        AbstractC1604L6x.A1D(str2, str3, sbA0w);
        AbstractC1604L6x.A1Q(sbA0w, str4);
        sbA0w.append(", description=");
        sbA0w.append(str5);
        sbA0w.append(", website=");
        sbA0w.append(str6);
        sbA0w.append(", phoneNumber=");
        sbA0w.append(str7);
        sbA0w.append(", phoneNumberDisplay=");
        sbA0w.append(str8);
        sbA0w.append(", phoneNumberE164=");
        sbA0w.append(str9);
        sbA0w.append(", openingStatus=");
        sbA0w.append(num != null ? AbstractC4535MTm.A00(num) : "null");
        sbA0w.append(", priceLevel=");
        sbA0w.append(num2 != null ? AbstractC4536MTn.A00(num2) : "null");
        sbA0w.append(", avgRating=");
        sbA0w.append(d);
        sbA0w.append(", numRatings=");
        sbA0w.append(num3);
        sbA0w.append(", latitude=");
        sbA0w.append(d2);
        sbA0w.append(", longitude=");
        sbA0w.append(d3);
        sbA0w.append(", photos=");
        sbA0w.append(list);
        sbA0w.append(", supportingContent=");
        sbA0w.append(list2);
        sbA0w.append(", quotes=");
        sbA0w.append(list3);
        sbA0w.append(", category=");
        sbA0w.append(str10);
        sbA0w.append(", nextStatusTime=");
        sbA0w.append(str11);
        sbA0w.append(", nextStatus=");
        sbA0w.append(num4 != null ? AbstractC4535MTm.A00(num4) : "null");
        sbA0w.append(", nextStatusDay=");
        sbA0w.append(mcm);
        sbA0w.append(", fbLink=");
        sbA0w.append(str12);
        sbA0w.append(", igLink=");
        sbA0w.append(str13);
        sbA0w.append(", richOfferings=");
        sbA0w.append(list4);
        sbA0w.append(", richAttributes=");
        sbA0w.append(list5);
        sbA0w.append(", address=");
        sbA0w.append(c4820McC);
        sbA0w.append(", openingHours=");
        sbA0w.append(list6);
        sbA0w.append(", timeZone=");
        sbA0w.append(str14);
        sbA0w.append(", timeZoneId=");
        sbA0w.append(str15);
        sbA0w.append(", categories=");
        sbA0w.append(list7);
        sbA0w.append(", entrancePin=");
        sbA0w.append(c4383MNk);
        sbA0w.append(", entrancePins=");
        sbA0w.append(list8);
        sbA0w.append(", offerings=");
        sbA0w.append(list9);
        sbA0w.append(", links=");
        sbA0w.append(list10);
        sbA0w.append(", dataSources3p=");
        sbA0w.append(list11);
        sbA0w.append(", ratingsFrom3p=");
        sbA0w.append(list12);
        sbA0w.append(", photosFrom3p=");
        sbA0w.append(list13);
        sbA0w.append(", provenance=");
        sbA0w.append(list14);
        sbA0w.append(", geoCoverageQuality=");
        sbA0w.append(num5 != null ? A00(num5) : "null");
        sbA0w.append(", reviewsSummary=");
        sbA0w.append(c4385MNm);
        sbA0w.append(", avgLocalRating=");
        sbA0w.append(d4);
        sbA0w.append(", numLocalRatings=");
        sbA0w.append(num6);
        sbA0w.append(", events=");
        sbA0w.append((Object) null);
        sbA0w.append(", whatsappEnabled=");
        sbA0w.append((Object) null);
        return 18n.A0U(bool, ", isTemporarilyClosed=", sbA0w);
    }
}
