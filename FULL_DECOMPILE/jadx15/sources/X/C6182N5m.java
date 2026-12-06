package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6182N5m implements InterfaceC7007Nbc {
    public MP4 A00;
    public InterfaceC6688NRi A01;
    public Integer A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return this.A05;
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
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
            if (obj instanceof C6182N5m) {
                C6182N5m c6182N5m = (C6182N5m) obj;
                if (!csz.areEqual(this.A06, c6182N5m.A06) || this.A02 != c6182N5m.A02 || this.A03 != c6182N5m.A03 || !csz.areEqual(this.A04, c6182N5m.A04) || !csz.areEqual(this.A09, c6182N5m.A09) || !csz.areEqual(this.A00, c6182N5m.A00) || !csz.areEqual(this.A07, c6182N5m.A07) || !csz.areEqual(this.A01, c6182N5m.A01) || !csz.areEqual(this.A08, c6182N5m.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = 18o.A03(this.A06) * 31;
        Integer num = this.A02;
        int iA05 = AbstractC1603L6w.A05(num, AbstractC4542MTt.A00(num), iA03);
        Integer num2 = this.A03;
        return 002.A05(this.A01, (((((((AbstractC1603L6w.A05(num2, AbstractC4541MTs.A00(num2), iA05) + 002.A04(this.A04)) * 31) + 18o.A03(this.A09)) * 31) + 002.A04(this.A00)) * 31) + 18o.A03(this.A07)) * 31) + 4HW.A07(this.A08);
    }

    public String toString() {
        String str = this.A06;
        Integer num = this.A02;
        Integer num2 = this.A03;
        Long l = this.A04;
        String str2 = this.A09;
        MP4 mp4 = this.A00;
        String str3 = this.A07;
        InterfaceC6688NRi interfaceC6688NRi = this.A01;
        String str4 = this.A08;
        StringBuilder sbA0w = 001.A0w("SportsWidgetSectionContent(gameId=", str);
        sbA0w.append(", league=");
        sbA0w.append(num != null ? AbstractC4542MTt.A00(num) : "null");
        sbA0w.append(", status=");
        sbA0w.append(num2 != null ? AbstractC4541MTs.A00(num2) : "null");
        sbA0w.append(", startTimeUtcSeconds=");
        sbA0w.append(l);
        sbA0w.append(", statusDetail=");
        sbA0w.append(str2);
        sbA0w.append(", venue=");
        sbA0w.append(mp4);
        sbA0w.append(", group=");
        sbA0w.append(str3);
        sbA0w.append(", content=");
        sbA0w.append(interfaceC6688NRi);
        return 4HX.A0l(", groupName=", str4, sbA0w);
    }
}
