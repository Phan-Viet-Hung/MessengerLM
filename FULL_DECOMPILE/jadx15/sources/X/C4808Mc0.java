package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4808Mc0 {
    public int A00;
    public 1Rt A01;
    public MEK A02;
    public Yod A03;
    public Yod A04;
    public boolean A05;

    public C4808Mc0() {
        MEK mek = MEK.Initial;
        huj hujVar = huj.A01;
        20X r1 = 1Rt.A02;
        this.A02 = mek;
        this.A04 = hujVar;
        this.A03 = hujVar;
        this.A00 = 0;
        this.A05 = false;
        this.A01 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4808Mc0) {
                C4808Mc0 c4808Mc0 = (C4808Mc0) obj;
                if (this.A02 != c4808Mc0.A02 || !csz.areEqual(this.A04, c4808Mc0.A04) || !csz.areEqual(this.A03, c4808Mc0.A03) || this.A00 != c4808Mc0.A00 || this.A05 != c4808Mc0.A05 || !csz.areEqual(this.A01, c4808Mc0.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 2n6.A03(this.A05, (002.A05(this.A03, 002.A05(this.A04, 18k.A07(this.A02))) + this.A00) * 31));
    }

    public String toString() {
        MEK mek = this.A02;
        Yod yod = this.A04;
        Yod yod2 = this.A03;
        int i = this.A00;
        boolean z = this.A05;
        1Rt r2 = this.A01;
        StringBuilder sbA0t = 001.A0t(mek, "UiState(loadingState=");
        sbA0t.append(", sectionHeaders=");
        sbA0t.append(yod);
        sbA0t.append(", listItems=");
        sbA0t.append(yod2);
        sbA0t.append(", selectedSectionIndex=");
        sbA0t.append(i);
        sbA0t.append(", hidePersonaCreators=");
        sbA0t.append(z);
        return 18n.A0U(r2, ", aiSectionListComponentStyle=", sbA0t);
    }
}
