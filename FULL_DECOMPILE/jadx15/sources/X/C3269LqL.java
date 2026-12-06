package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LqL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3269LqL extends 1NX {
    public 1Jx A01 = null;
    public 1Jx A00 = null;
    public 1Jx A02 = null;

    public C3269LqL() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        r15.A09(-125026937, 0);
        try {
            1js r0 = 1js.A2N;
            1PS r4 = r15.A0D;
            int iA04 = AbstractC5343Mmn.A04(r0, r4, r15);
            r15.A09(-125026936, 0);
            2mN r1 = Fv3.A0X("search-header");
            r1.A04(2ae.A01);
            r1.A03(1QY.A02);
            2mc.A00(r15, r1);
            1Rt r5 = 4bK.A01(r4, 20Y.A0G(Fv3.A0R(r15), iA04), "search-header");
            1Rz r2 = Fv3.A0a();
            r2.A00(this.A01);
            r2.A00(this.A00);
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(this.A02, r2), false);
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
