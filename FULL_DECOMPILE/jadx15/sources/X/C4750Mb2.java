package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4750Mb2 {
    public MEK A00;
    public Yod A01;

    public C4750Mb2() {
        MEK mek = MEK.Initial;
        huj hujVar = huj.A01;
        this.A00 = mek;
        this.A01 = hujVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4750Mb2) {
                C4750Mb2 c4750Mb2 = (C4750Mb2) obj;
                if (this.A00 != c4750Mb2.A00 || !csz.areEqual(this.A01, c4750Mb2.A01) || !csz.A11()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1600L6t.A06(002.A05(this.A01, 18k.A07(this.A00)), 2n6.A00()) * 31 * 31;
    }

    public String toString() {
        MEK mek = this.A00;
        Yod yod = this.A01;
        StringBuilder sbA0t = 001.A0t(mek, "UiState(loadingState=");
        sbA0t.append(", listItems=");
        sbA0t.append(yod);
        sbA0t.append(", hasNextPage=");
        sbA0t.append(false);
        sbA0t.append(", afterCursor=");
        sbA0t.append((String) null);
        sbA0t.append(", listScrollIndex=");
        sbA0t.append(0);
        sbA0t.append(", listScrollOffset=");
        sbA0t.append(0);
        return 4HX.A0l(", paginationError=", (String) null, sbA0t);
    }
}
