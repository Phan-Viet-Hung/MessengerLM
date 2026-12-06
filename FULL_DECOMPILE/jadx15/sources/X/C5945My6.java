package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.My6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5945My6 implements 4He {
    public /* bridge */ boolean BqV() {
        return false;
    }

    public /* bridge */ boolean Dxs(4He r2) {
        return 18m.A1R(r2, this);
    }

    public 1RW E95(1RU r5, long j) {
        csz.A0q(r5, 0);
        long jA02 = 2aq.A02(0, j, 0);
        int i = 18l.A09(r5.A00.A05).orientation;
        C2361Lak c2361Lak = new C2361Lak();
        c2361Lak.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new 1RW(c2361Lak, jA02);
    }

    public /* bridge */ int EIl(1RU r2, long j) {
        return 98G.A00(this, r2, j);
    }

    public /* bridge */ int EIp(1RU r2, long j) {
        return 98G.A01(this, r2, j);
    }

    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return 18m.A1R(obj, this);
    }
}
