package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mhs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5153Mhs {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public MEK A04;
    public String A05;
    public Yod A06;
    public Yod A07;
    public boolean A08;

    public C5153Mhs() {
        MEK mek = MEK.Initial;
        huj hujVar = huj.A01;
        this.A04 = mek;
        this.A07 = hujVar;
        this.A06 = hujVar;
        this.A03 = 0;
        this.A02 = 0;
        this.A08 = false;
        this.A00 = 0;
        this.A05 = null;
        this.A01 = 0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C5153Mhs A00(C5153Mhs c5153Mhs, String str, int i, int i2, int i3, int i4, int i5, boolean z) {
        MEK mek = c5153Mhs.A04;
        Yod yod = c5153Mhs.A07;
        Yod yod2 = c5153Mhs.A06;
        if ((i5 & 8) != 0) {
            i = c5153Mhs.A03;
        }
        if ((i5 & 16) != 0) {
            i2 = c5153Mhs.A02;
        }
        if ((i5 & 32) != 0) {
            z = c5153Mhs.A08;
        }
        if ((i5 & 64) != 0) {
            i3 = c5153Mhs.A00;
        }
        if ((i5 & 128) != 0) {
            str = c5153Mhs.A05;
        }
        if ((i5 & 256) != 0) {
            i4 = c5153Mhs.A01;
        }
        18m.A1A(mek, yod, yod2);
        C5153Mhs c5153Mhs2 = new C5153Mhs();
        c5153Mhs2.A04 = mek;
        c5153Mhs2.A07 = yod;
        c5153Mhs2.A06 = yod2;
        c5153Mhs2.A03 = i;
        c5153Mhs2.A02 = i2;
        c5153Mhs2.A08 = z;
        c5153Mhs2.A00 = i3;
        c5153Mhs2.A05 = str;
        c5153Mhs2.A01 = i4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5153Mhs2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5153Mhs) {
                C5153Mhs c5153Mhs = (C5153Mhs) obj;
                if (this.A04 != c5153Mhs.A04 || !csz.areEqual(this.A07, c5153Mhs.A07) || !csz.areEqual(this.A06, c5153Mhs.A06) || this.A03 != c5153Mhs.A03 || this.A02 != c5153Mhs.A02 || this.A08 != c5153Mhs.A08 || this.A00 != c5153Mhs.A00 || !csz.areEqual(this.A05, c5153Mhs.A05) || this.A01 != c5153Mhs.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A08, (((002.A05(this.A06, 002.A05(this.A07, 18k.A07(this.A04))) + this.A03) * 31) + this.A02) * 31) + this.A00) * 31) + 18o.A03(this.A05)) * 31) + this.A01;
    }

    public String toString() {
        MEK mek = this.A04;
        Yod yod = this.A07;
        Yod yod2 = this.A06;
        int i = this.A03;
        int i2 = this.A02;
        boolean z = this.A08;
        int i3 = this.A00;
        String str = this.A05;
        int i4 = this.A01;
        StringBuilder sbA0t = 001.A0t(mek, "UiState(loadingState=");
        sbA0t.append(", sectionHeaders=");
        sbA0t.append(yod);
        sbA0t.append(", listItems=");
        sbA0t.append(yod2);
        sbA0t.append(", selectedSectionIndex=");
        sbA0t.append(i);
        sbA0t.append(", selectedHeroSectionIndex=");
        sbA0t.append(i2);
        sbA0t.append(", hybridModeEnabled=");
        sbA0t.append(z);
        sbA0t.append(", listScrollIndex=");
        sbA0t.append(i3);
        sbA0t.append(", listScrollItemId=");
        sbA0t.append(str);
        return AbstractC1604L6x.A0j(", listScrollOffset=", sbA0t, i4);
    }
}
