package X;

import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOL {
    public String A00;
    public String A01;
    public TimeZone A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOL) {
                MOL mol = (MOL) obj;
                if (!csz.areEqual(this.A02, mol.A02) || !csz.areEqual(this.A00, mol.A00) || !csz.areEqual(this.A01, mol.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A00, 18k.A07(this.A02)));
    }

    public String toString() {
        TimeZone timeZone = this.A02;
        String str = this.A00;
        String str2 = this.A01;
        StringBuilder sbA0t = 001.A0t(timeZone, "TimeZoneEntry(timeZone=");
        sbA0t.append(", cityName=");
        sbA0t.append(str);
        return 4HX.A0l(", regionName=", str2, sbA0t);
    }
}
