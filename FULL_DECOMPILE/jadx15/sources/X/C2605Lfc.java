package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lfc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2605Lfc extends 1NX {
    public emx A00;

    /* JADX WARN: Code duplicated, block: B:6:0x0020  */
    public /* bridge */ /* synthetic */ 1Jx render(2Gk r7) {
        int i;
        emx emxVar = this.A00;
        csz.A0q(emxVar, 0);
        7Uc r2 = emxVar.A0F;
        if (!7Uc.A01(r2, 7V0.A0M, false)) {
            i = 7Uc.A01(r2, 7V0.A0N, false) ? 2132017228 : 2132017229;
        }
        if (7Uc.A01(emxVar.A0F, 7V0.A0J, true)) {
            return null;
        }
        C2917Lkf c2917Lkf = new C2917Lkf();
        c2917Lkf.A03 = emxVar;
        c2917Lkf.A02 = 2132017231;
        c2917Lkf.A00 = i;
        c2917Lkf.A01 = 2132476509;
        c2917Lkf.A04 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2917Lkf;
    }
}
