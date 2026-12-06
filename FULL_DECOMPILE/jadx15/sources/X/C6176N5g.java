package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6176N5g implements InterfaceC7007Nbc {
    public Integer A00;
    public Integer A01;
    public Integer A02;
    public List A03;
    public List A04;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "sports_schedule_widget";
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
            if (obj instanceof C6176N5g) {
                C6176N5g c6176N5g = (C6176N5g) obj;
                if (this.A00 != c6176N5g.A00 || this.A01 != c6176N5g.A01 || !csz.areEqual(this.A02, c6176N5g.A02) || !csz.areEqual(this.A03, c6176N5g.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        int iA06 = 4HX.A06(num, AbstractC4542MTt.A00(num)) * 31;
        Integer num2 = this.A01;
        return 18k.A08(this.A03, (((iA06 + (num2 == null ? 0 : 4HX.A06(num2, AbstractC4540MTr.A00(num2)))) * 31) + 18l.A04(this.A02)) * 31);
    }

    public String toString() {
        Integer num = this.A00;
        Integer num2 = this.A01;
        Integer num3 = this.A02;
        List list = this.A03;
        StringBuilder sbA0v = 001.A0v("SportsScheduleWidgetSectionContent(league=");
        sbA0v.append(num != null ? AbstractC4542MTt.A00(num) : "null");
        sbA0v.append(", seasonType=");
        sbA0v.append(num2 != null ? AbstractC4540MTr.A00(num2) : "null");
        sbA0v.append(", week=");
        sbA0v.append(num3);
        return 18n.A0U(list, ", games=", sbA0v);
    }
}
