package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MzD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6003MzD implements InterfaceC6731NSz {
    public static final C6003MzD A00 = new C6003MzD();

    @Override // X.InterfaceC6731NSz
    public 1Jx Dr8(C5136Mhb c5136Mhb) {
        csz.A0n(c5136Mhb);
        C2629Lg0 c2629Lg0 = new C2629Lg0();
        c2629Lg0.A00 = c5136Mhb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2629Lg0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6731NSz
    public 1Jx E8D(C5147Mhm c5147Mhm) throws 0Up {
        CharSequence charSequence = c5147Mhm.A05;
        MGR mgrA00 = AbstractC4937Me7.A00(c5147Mhm.A06);
        MGS mgsA01 = AbstractC4937Me7.A01(c5147Mhm.A04);
        2Qs r3 = c5147Mhm.A03;
        int i = c5147Mhm.A00;
        return new C3462LtS(c5147Mhm.A01, c5147Mhm.A02, r3, 2QN.A04, null, mgrA00, mgsA01, charSequence, null, 0Rv.A00, i, c5147Mhm.A07);
    }
}
