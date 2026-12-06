package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4820McC {
    public String A05 = null;
    public String A06 = null;
    public String A00 = null;
    public String A04 = null;
    public String A03 = null;
    public String A01 = null;
    public String A02 = null;

    public C4820McC() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4820McC) {
                C4820McC c4820McC = (C4820McC) obj;
                if (!csz.areEqual(this.A05, c4820McC.A05) || !csz.areEqual(this.A06, c4820McC.A06) || !csz.areEqual(this.A00, c4820McC.A00) || !csz.areEqual(this.A04, c4820McC.A04) || !csz.areEqual(this.A03, c4820McC.A03) || !csz.areEqual(this.A01, c4820McC.A01) || !csz.areEqual(this.A02, c4820McC.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((18o.A03(this.A05) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A00)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A06;
        String str3 = this.A00;
        String str4 = this.A04;
        String str5 = this.A03;
        String str6 = this.A01;
        String str7 = this.A02;
        StringBuilder sbA0w = 001.A0w("PlaceAddressData(streetAddress=", str);
        sbA0w.append(", subpremise=");
        sbA0w.append(str2);
        sbA0w.append(", city=");
        sbA0w.append(str3);
        sbA0w.append(", stateProvince=");
        sbA0w.append(str4);
        sbA0w.append(", postalCode=");
        sbA0w.append(str5);
        sbA0w.append(", country=");
        sbA0w.append(str6);
        return 4HX.A0l(", neighborhood=", str7, sbA0w);
    }
}
