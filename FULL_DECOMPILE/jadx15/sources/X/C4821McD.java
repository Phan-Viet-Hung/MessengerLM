package X;

/* JADX INFO: renamed from: X.McD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4821McD {
    public final EnumC4087MBh A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    public C4821McD(EnumC4087MBh enumC4087MBh, String str, String str2, String str3, String str4, String str5, boolean z) {
        csz.A0n(str);
        csz.A0o(str2);
        this.A02 = str;
        this.A05 = str2;
        this.A03 = str3;
        this.A01 = str4;
        this.A00 = enumC4087MBh;
        this.A06 = z;
        this.A04 = str5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4821McD) {
                C4821McD c4821McD = (C4821McD) obj;
                if (!this.A02.equals(c4821McD.A02) || !this.A05.equals(c4821McD.A05) || !csz.areEqual(this.A03, c4821McD.A03) || !csz.areEqual(this.A01, c4821McD.A01) || this.A00 != c4821McD.A00 || this.A06 != c4821McD.A06 || !csz.areEqual(this.A04, c4821McD.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A06, 002.A05(this.A00, (((002.A06(this.A05, 18k.A0A(this.A02)) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A01)) * 31)) + 4HW.A07(this.A04);
    }

    public String toString() {
        String str = this.A02;
        String str2 = this.A05;
        String str3 = this.A03;
        String str4 = this.A01;
        EnumC4087MBh enumC4087MBh = this.A00;
        boolean z = this.A06;
        String str5 = this.A04;
        StringBuilder sbA0v = 001.A0v("TopicModel(id=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        AbstractC1604L6x.A1Q(sbA0v, str3);
        sbA0v.append(", emoji=");
        sbA0v.append(str4);
        sbA0v.append(", category=");
        sbA0v.append(enumC4087MBh);
        sbA0v.append(", isSubscribed=");
        sbA0v.append(z);
        return 4HX.A0l(", suggestedCadence=", str5, sbA0v);
    }
}
