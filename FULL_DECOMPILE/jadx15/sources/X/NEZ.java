package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEZ implements InterfaceC6732NTa {
    public double A00;
    public double A01;
    public double A02;
    public Integer A03;
    public Integer A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "weather";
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
            if (obj instanceof NEZ) {
                NEZ nez = (NEZ) obj;
                if (!csz.areEqual(this.A06, nez.A06) || !csz.areEqual(this.A05, nez.A05) || Double.compare(this.A02, nez.A02) != 0 || Double.compare(this.A00, nez.A00) != 0 || Double.compare(this.A01, nez.A01) != 0 || this.A04 != nez.A04 || this.A03 != nez.A03 || !csz.areEqual(this.A07, nez.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = 7cm.A01(this.A01, 7cm.A01(this.A00, 7cm.A01(this.A02, 002.A06(this.A05, 18k.A0A(this.A06)))));
        int iIntValue = this.A04.intValue();
        int iA0I = Dhl.A0I(1 != iIntValue ? "CELSIUS" : "FAHRENHEIT", iIntValue, iA01);
        Integer num = this.A03;
        return 18k.A08(this.A07, AbstractC1603L6w.A05(num, au5.A00(num), iA0I));
    }

    public String toString() {
        String str;
        String str2 = this.A06;
        String str3 = this.A05;
        double d = this.A02;
        double d2 = this.A00;
        double d3 = this.A01;
        Integer num = this.A04;
        Integer num2 = this.A03;
        List list = this.A07;
        StringBuilder sbA0w = 001.A0w("WeatherSectionContent(locationName=", str2);
        sbA0w.append(", description=");
        sbA0w.append(str3);
        sbA0w.append(", temperature=");
        sbA0w.append(d);
        sbA0w.append(", dailyHigh=");
        sbA0w.append(d2);
        sbA0w.append(", dailyLow=");
        sbA0w.append(d3);
        sbA0w.append(", temperatureUnit=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "CELSIUS" : "FAHRENHEIT";
        } else {
            str = "null";
        }
        sbA0w.append(str);
        sbA0w.append(", icon=");
        sbA0w.append(num2 != null ? au5.A00(num2) : "null");
        return 18n.A0U(list, ", forecast=", sbA0w);
    }
}
