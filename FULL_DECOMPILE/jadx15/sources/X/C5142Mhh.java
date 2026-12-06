package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mhh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5142Mhh {
    public MJ3 A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public C5142Mhh() {
        C5143Mhi c5143Mhi = new C5143Mhi(null, null, null, null, null, null);
        M79 m79 = new M79();
        m79.A00 = c5143Mhi;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = m79;
        this.A05 = false;
        this.A01 = null;
        this.A02 = null;
        this.A03 = false;
        this.A04 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C5142Mhh A00(MJ3 mj3, String str, String str2, boolean z, boolean z2, boolean z3) {
        csz.A0n(mj3);
        C5142Mhh c5142Mhh = new C5142Mhh();
        c5142Mhh.A00 = mj3;
        c5142Mhh.A05 = z;
        c5142Mhh.A01 = str;
        c5142Mhh.A02 = str2;
        c5142Mhh.A03 = z2;
        c5142Mhh.A04 = z3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5142Mhh;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5142Mhh) {
                C5142Mhh c5142Mhh = (C5142Mhh) obj;
                if (!csz.areEqual(this.A00, c5142Mhh.A00) || this.A05 != c5142Mhh.A05 || !csz.areEqual(this.A01, c5142Mhh.A01) || !csz.areEqual(this.A02, c5142Mhh.A02) || this.A03 != c5142Mhh.A03 || this.A04 != c5142Mhh.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A04, 2n6.A03(this.A03, (((2n6.A03(this.A05, 18k.A07(this.A00)) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02)) * 31));
    }

    public String toString() {
        MJ3 mj3 = this.A00;
        boolean z = this.A05;
        String str = this.A01;
        String str2 = this.A02;
        boolean z2 = this.A03;
        boolean z3 = this.A04;
        StringBuilder sbA0t = 001.A0t(mj3, "DeterministicThreadUIState(content=");
        sbA0t.append(", streamFinished=");
        sbA0t.append(z);
        AbstractC1604L6x.A1B(str, str2, sbA0t);
        sbA0t.append(", canDismiss=");
        sbA0t.append(z2);
        return 7Bt.A0w(", isPollLoading=", sbA0t, z3);
    }
}
