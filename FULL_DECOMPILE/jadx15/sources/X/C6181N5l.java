package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6181N5l implements InterfaceC7007Nbc {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;
    public boolean A09;
    public boolean A0A;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return 7Bq.A00(562);
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A09;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6181N5l) {
                C6181N5l c6181N5l = (C6181N5l) obj;
                if (!csz.areEqual(this.A02, c6181N5l.A02) || !csz.areEqual(this.A05, c6181N5l.A05) || !csz.areEqual(this.A07, c6181N5l.A07) || !csz.areEqual(this.A06, c6181N5l.A06) || !csz.areEqual(this.A00, c6181N5l.A00) || this.A0A != c6181N5l.A0A || !csz.areEqual(this.A04, c6181N5l.A04) || !csz.areEqual(this.A01, c6181N5l.A01) || !csz.areEqual(this.A03, c6181N5l.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A0A, (((((((18k.A0A(this.A02) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A05;
        String str3 = this.A07;
        String str4 = this.A06;
        String str5 = this.A00;
        boolean z = this.A0A;
        String str6 = this.A04;
        String str7 = this.A01;
        String str8 = this.A03;
        StringBuilder sbA0v = 001.A0v("ReminderSectionContent(reminderId=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        sbA0v.append(", triggerType=");
        sbA0v.append(str3);
        sbA0v.append(", triggerTime=");
        sbA0v.append(str4);
        sbA0v.append(", createTime=");
        sbA0v.append(str5);
        sbA0v.append(", isDeleted=");
        sbA0v.append(z);
        sbA0v.append(", thumbnailUrl=");
        sbA0v.append(str6);
        sbA0v.append(", fullSizeUrl=");
        sbA0v.append(str7);
        return 4HX.A0l(", reminderMediaKey=", str8, sbA0v);
    }
}
