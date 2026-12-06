package X;

/* JADX INFO: renamed from: X.Mld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5289Mld {
    public final gcE A00;
    public final MEK A01;
    public final C5138Mhd A02;
    public final String A03;
    public final String A04;
    public final Yod A05;
    public final Yod A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C5289Mld(MEK mek, String str) {
        huj hujVar = huj.A01;
        this(null, mek, new C5138Mhd(null, null, false, false, null, null), str, null, hujVar, hujVar);
    }

    public static C5289Mld A00(MEK mek, C5289Mld c5289Mld, C5289Mld c5289Mld2, Yod yod) {
        C5138Mhd c5138Mhd = c5289Mld.A02;
        String str = c5289Mld2.A04;
        gcE gce = c5289Mld2.A00;
        String str2 = c5289Mld2.A03;
        Yod yod2 = c5289Mld2.A05;
        csz.A0h(yod);
        csz.A0i(yod2);
        return new C5289Mld(gce, mek, c5138Mhd, str, str2, yod, yod2);
    }

    public static C5289Mld A01(C5289Mld c5289Mld) {
        MEK mek = MEK.NextPageLoading;
        String str = c5289Mld.A04;
        gcE gce = c5289Mld.A00;
        String str2 = c5289Mld.A03;
        Yod yod = c5289Mld.A06;
        Yod yod2 = c5289Mld.A05;
        C5138Mhd c5138Mhd = c5289Mld.A02;
        csz.A0h(yod);
        csz.A0i(yod2);
        return new C5289Mld(gce, mek, c5138Mhd, str, str2, yod, yod2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5289Mld) {
                C5289Mld c5289Mld = (C5289Mld) obj;
                if (this.A01 != c5289Mld.A01 || !this.A04.equals(c5289Mld.A04) || this.A00 != c5289Mld.A00 || !csz.areEqual(this.A03, c5289Mld.A03) || !this.A06.equals(c5289Mld.A06) || !this.A05.equals(c5289Mld.A05) || !this.A02.equals(c5289Mld.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, 002.A05(this.A05, 002.A05(this.A06, (((002.A06(this.A04, 18k.A07(this.A01)) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A03)) * 31)));
    }

    public String toString() {
        MEK mek = this.A01;
        String str = this.A04;
        gcE gce = this.A00;
        String str2 = this.A03;
        Yod yod = this.A06;
        Yod yod2 = this.A05;
        C5138Mhd c5138Mhd = this.A02;
        StringBuilder sbA0t = 001.A0t(mek, "SectionData(loadingState=");
        AbstractC1604L6x.A1R(sbA0t, str);
        sbA0t.append(", sectionTitle=");
        sbA0t.append(gce);
        sbA0t.append(", name=");
        sbA0t.append(str2);
        sbA0t.append(", personas=");
        sbA0t.append(yod);
        sbA0t.append(", aiScenes=");
        sbA0t.append(yod2);
        return 18n.A0U(c5138Mhd, ", pageInfo=", sbA0t);
    }

    public C5289Mld(gcE gce, MEK mek, C5138Mhd c5138Mhd, String str, String str2, Yod yod, Yod yod2) {
        csz.A0o(str);
        this.A01 = mek;
        this.A04 = str;
        this.A00 = gce;
        this.A03 = str2;
        this.A06 = yod;
        this.A05 = yod2;
        this.A02 = c5138Mhd;
    }
}
