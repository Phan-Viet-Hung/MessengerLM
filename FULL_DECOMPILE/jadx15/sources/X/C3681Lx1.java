package X;

import com.facebook.litho.ComponentTree;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3681Lx1 extends 579 {
    public final 7eu A00;
    public final 1Jx A01;
    public final 1Rt A02;
    public final fum A03;

    public C3681Lx1(1Jx r1, 1Rt r2, 7eu r3, fum fumVar) {
        csz.A0n(r1);
        this.A01 = r1;
        this.A00 = r3;
        this.A03 = fumVar;
        this.A02 = r2;
    }

    public 2L5 A08(2Ks r11) {
        csz.A0q(r11, 0);
        r11.A09(1956931849, 0);
        try {
            2Vu r4 = Fv5.A0H(r11, L7G.A03(r11, 50));
            ((ComponentTree) r4.getValue()).A0U(this.A01);
            ComponentTree componentTree = (ComponentTree) r4.getValue();
            fum fumVar = this.A03;
            boolean zA1Q = 18m.A1Q(componentTree, fumVar);
            C5941My2 c5941My2 = new C5941My2();
            c5941My2.A00 = componentTree;
            c5941My2.A01 = fumVar;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1600L6t.A0Q(this.A02, c5941My2, new 1RG(AbstractC1603L6w.A0a(C5879Mx2.A00, zA1Q), L7B.A06(138), C6615NOm.A04(r4, this, 9), r11.A0B()));
        } catch (Throwable th) {
            r11.A07();
            throw th;
        }
    }
}
