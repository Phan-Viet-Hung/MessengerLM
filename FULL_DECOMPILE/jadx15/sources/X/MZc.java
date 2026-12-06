package X;

import dalvik.annotation.optimization.NeverInline;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZc {
    public final C4678MZb A00 = new C4678MZb();

    @NeverInline
    public MZc() {
    }

    public final C4658MYg A00(5zU r4) {
        C4678MZb c4678MZb = this.A00;
        C4658MYg c4658MYg = new C4658MYg();
        c4658MYg.A03 = r4;
        c4658MYg.A01 = c4678MZb;
        c4658MYg.A00 = new C4678MZb();
        c4658MYg.A02 = 18k.A13();
        int i = 1w8.A00;
        c4658MYg.A04 = new 8BJ(4);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4658MYg;
    }
}
