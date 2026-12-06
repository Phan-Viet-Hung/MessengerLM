package X;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mmb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5331Mmb {
    public int A00;
    public int A01;
    public int A02;
    public C5165Mi4 A03;
    public C5130MhU A04;
    public C4431MPg A05;
    public String A06;
    public String A07;
    public Date A08;
    public TimeZone A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public C5331Mmb() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, 1);
        Date time = calendar.getTime();
        csz.A0a(time);
        QJa qJa = QJa.A00;
        C5130MhU c5130MhU = new C5130MhU();
        c5130MhU.A01 = qJa;
        c5130MhU.A03 = false;
        c5130MhU.A02 = false;
        c5130MhU.A00 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        TimeZone timeZone = TimeZone.getDefault();
        csz.A0a(timeZone);
        TimeZone timeZone2 = TimeZone.getDefault();
        csz.A0a(timeZone2);
        String strA00 = iOR.A00(timeZone2);
        csz.A0q(strA00, 15);
        this.A06 = "";
        this.A08 = time;
        this.A01 = 9;
        this.A02 = 0;
        this.A0D = false;
        this.A00 = 0;
        this.A04 = c5130MhU;
        this.A0A = true;
        this.A0B = true;
        this.A0I = false;
        this.A0H = false;
        this.A03 = null;
        this.A0E = false;
        this.A05 = null;
        this.A09 = timeZone;
        this.A07 = strA00;
        this.A0F = false;
        this.A0G = false;
        this.A0C = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C5331Mmb A00(C5165Mi4 c5165Mi4, C5130MhU c5130MhU, C5331Mmb c5331Mmb, C4431MPg c4431MPg, String str, String str2, Date date, TimeZone timeZone, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C5130MhU c5130MhU2 = c5130MhU;
        C4431MPg c4431MPg2 = c4431MPg;
        String str3 = str;
        String str4 = str2;
        Date date2 = date;
        TimeZone timeZone2 = timeZone;
        int i5 = i;
        int i6 = i2;
        int i7 = i3;
        boolean z8 = z;
        boolean z9 = z2;
        boolean z10 = z3;
        boolean z11 = z4;
        boolean z12 = z5;
        boolean z13 = z6;
        boolean z14 = z7;
        if ((i4 & 1) != 0) {
            str3 = c5331Mmb.A06;
        }
        if ((i4 & 2) != 0) {
            date2 = c5331Mmb.A08;
        }
        if ((i4 & 4) != 0) {
            i5 = c5331Mmb.A01;
        }
        if ((i4 & 8) != 0) {
            i6 = c5331Mmb.A02;
        }
        if ((i4 & 16) != 0) {
            z8 = c5331Mmb.A0D;
        }
        if ((i4 & 32) != 0) {
            i7 = c5331Mmb.A00;
        }
        if ((i4 & 64) != 0) {
            c5130MhU2 = c5331Mmb.A04;
        }
        if ((i4 & 128) != 0) {
            z9 = c5331Mmb.A0A;
        }
        if ((i4 & 256) != 0) {
            z10 = c5331Mmb.A0B;
        }
        boolean z15 = c5331Mmb.A0I;
        boolean z16 = c5331Mmb.A0H;
        if ((i4 & 2048) != 0) {
            c5165Mi4 = c5331Mmb.A03;
        }
        if ((i4 & 4096) != 0) {
            z11 = c5331Mmb.A0E;
        }
        if ((i4 & 8192) != 0) {
            c4431MPg2 = c5331Mmb.A05;
        }
        if ((i4 & 16384) != 0) {
            timeZone2 = c5331Mmb.A09;
        }
        if ((i4 & 32768) != 0) {
            str4 = c5331Mmb.A07;
        }
        if ((i4 & 65536) != 0) {
            z12 = c5331Mmb.A0F;
        }
        if ((i4 & 131072) != 0) {
            z13 = c5331Mmb.A0G;
        }
        if ((i4 & 262144) != 0) {
            z14 = c5331Mmb.A0C;
        }
        csz.A0n(str3);
        csz.A0o(date2);
        csz.A0j(c5130MhU2);
        AbstractC1602L6v.A1O(timeZone2, 14, str4);
        C5331Mmb c5331Mmb2 = new C5331Mmb();
        c5331Mmb2.A06 = str3;
        c5331Mmb2.A08 = date2;
        c5331Mmb2.A01 = i5;
        c5331Mmb2.A02 = i6;
        c5331Mmb2.A0D = z8;
        c5331Mmb2.A00 = i7;
        c5331Mmb2.A04 = c5130MhU2;
        c5331Mmb2.A0A = z9;
        c5331Mmb2.A0B = z10;
        c5331Mmb2.A0I = z15;
        c5331Mmb2.A0H = z16;
        c5331Mmb2.A03 = c5165Mi4;
        c5331Mmb2.A0E = z11;
        c5331Mmb2.A05 = c4431MPg2;
        c5331Mmb2.A09 = timeZone2;
        c5331Mmb2.A07 = str4;
        c5331Mmb2.A0F = z12;
        c5331Mmb2.A0G = z13;
        c5331Mmb2.A0C = z14;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5331Mmb2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5331Mmb) {
                C5331Mmb c5331Mmb = (C5331Mmb) obj;
                if (!csz.areEqual(this.A06, c5331Mmb.A06) || !csz.areEqual(this.A08, c5331Mmb.A08) || this.A01 != c5331Mmb.A01 || this.A02 != c5331Mmb.A02 || this.A0D != c5331Mmb.A0D || this.A00 != c5331Mmb.A00 || !csz.areEqual(this.A04, c5331Mmb.A04) || this.A0A != c5331Mmb.A0A || this.A0B != c5331Mmb.A0B || this.A0I != c5331Mmb.A0I || this.A0H != c5331Mmb.A0H || !csz.areEqual(this.A03, c5331Mmb.A03) || this.A0E != c5331Mmb.A0E || !csz.areEqual(this.A05, c5331Mmb.A05) || !csz.areEqual(this.A09, c5331Mmb.A09) || !csz.areEqual(this.A07, c5331Mmb.A07) || this.A0F != c5331Mmb.A0F || this.A0G != c5331Mmb.A0G || this.A0C != c5331Mmb.A0C) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0C, 2n6.A03(this.A0G, 2n6.A03(this.A0F, 002.A06(this.A07, 002.A05(this.A09, (2n6.A03(this.A0E, (2n6.A03(this.A0H, 2n6.A03(this.A0I, 2n6.A03(this.A0B, 2n6.A03(this.A0A, 002.A05(this.A04, (2n6.A03(this.A0D, (((002.A05(this.A08, 18k.A0A(this.A06)) + this.A01) * 31) + this.A02) * 31) + this.A00) * 31))))) + 002.A04(this.A03)) * 31) + 18l.A04(this.A05)) * 31)))));
    }

    public String toString() {
        String str = this.A06;
        Date date = this.A08;
        int i = this.A01;
        int i2 = this.A02;
        boolean z = this.A0D;
        int i3 = this.A00;
        C5130MhU c5130MhU = this.A04;
        boolean z2 = this.A0A;
        boolean z3 = this.A0B;
        boolean z4 = this.A0I;
        boolean z5 = this.A0H;
        C5165Mi4 c5165Mi4 = this.A03;
        boolean z6 = this.A0E;
        C4431MPg c4431MPg = this.A05;
        TimeZone timeZone = this.A09;
        String str2 = this.A07;
        boolean z7 = this.A0F;
        boolean z8 = this.A0G;
        boolean z9 = this.A0C;
        StringBuilder sbA0w = 001.A0w("ScheduleMessageUIState(messageText=", str);
        sbA0w.append(", selectedDate=");
        sbA0w.append(date);
        sbA0w.append(", selectedHour=");
        sbA0w.append(i);
        sbA0w.append(", selectedMinute=");
        sbA0w.append(i2);
        sbA0w.append(", isLoading=");
        sbA0w.append(z);
        sbA0w.append(", errorResId=");
        sbA0w.append(i3);
        sbA0w.append(", notableEventsState=");
        sbA0w.append(c5130MhU);
        sbA0w.append(", birthdayEventsLoading=");
        sbA0w.append(z2);
        sbA0w.append(", chatSuggestionsLoading=");
        sbA0w.append(z3);
        sbA0w.append(", showHolidaysSection=");
        sbA0w.append(z4);
        sbA0w.append(", showContextualSection=");
        sbA0w.append(z5);
        sbA0w.append(", selectedEvent=");
        sbA0w.append(c5165Mi4);
        sbA0w.append(", isScheduleEnabled=");
        sbA0w.append(z6);
        sbA0w.append(", editingMessage=");
        sbA0w.append(c4431MPg);
        sbA0w.append(", selectedTimeZone=");
        sbA0w.append(timeZone);
        sbA0w.append(", selectedTimeZoneDisplayName=");
        sbA0w.append(str2);
        sbA0w.append(", isTimeZonePickerVisible=");
        sbA0w.append(z7);
        sbA0w.append(", returningFromTimeZonePicker=");
        sbA0w.append(z8);
        return 7Bt.A0w(", hasExplicitTimeZoneSelection=", sbA0w, z9);
    }
}
