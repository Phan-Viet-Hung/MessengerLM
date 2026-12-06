package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LpN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3209LpN extends 1NX {
    public C5136Mhb A00;

    public C3209LpN(C5136Mhb c5136Mhb) {
        this.A00 = c5136Mhb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r3) {
        csz.A0n(r3);
        Object objA0y = AbstractC1601L6u.A0y(r3, AbstractC4595MVu.A00);
        if (objA0y != null) {
            return ((InterfaceC6731NSz) objA0y).Dr8(this.A00);
        }
        throw 001.A0Q("ArenaFoaIcon requires ArenaFoaRendererTreeProp");
    }
}
