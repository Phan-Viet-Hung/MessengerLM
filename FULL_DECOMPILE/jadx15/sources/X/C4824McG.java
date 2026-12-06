package X;

import java.util.List;

/* JADX INFO: renamed from: X.McG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4824McG {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final List A07;

    public C4824McG(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list) {
        csz.A0k(list);
        this.A06 = str;
        this.A05 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        this.A00 = str6;
        this.A01 = str7;
        this.A07 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4824McG) {
                C4824McG c4824McG = (C4824McG) obj;
                if (!this.A06.equals(c4824McG.A06) || !this.A05.equals(c4824McG.A05) || !csz.areEqual(this.A02, c4824McG.A02) || !csz.areEqual(this.A03, c4824McG.A03) || !csz.areEqual(this.A04, c4824McG.A04) || !csz.areEqual(this.A00, c4824McG.A00) || !csz.areEqual(this.A01, c4824McG.A01) || !this.A07.equals(c4824McG.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A07, (((((((((002.A06(this.A05, 18k.A0A(this.A06)) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A00)) * 31) + 4HW.A07(this.A01)) * 31);
    }

    public String toString() {
        String str = this.A06;
        String str2 = this.A05;
        String str3 = this.A02;
        String str4 = this.A03;
        String str5 = this.A04;
        String str6 = this.A00;
        String str7 = this.A01;
        List list = this.A07;
        StringBuilder sbA0w = 001.A0w("CalendarEvent(title=", str);
        sbA0w.append(", startTime=");
        sbA0w.append(str2);
        sbA0w.append(", endTime=");
        sbA0w.append(str3);
        sbA0w.append(", location=");
        sbA0w.append(str4);
        sbA0w.append(", recurrenceText=");
        sbA0w.append(str5);
        AbstractC1604L6x.A18(", deeplink=", str6, str7, sbA0w);
        return 18n.A0U(list, ", attendees=", sbA0w);
    }
}
