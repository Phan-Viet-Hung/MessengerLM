package X;

import com.facebook.litho.ComponentTree;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LwT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3647LwT extends 579 {
    public 1Jx A00;
    public 1Rt A01;
    public 7eu A02;

    public 2L5 A08(2Ks r6) {
        csz.A0q(r6, 0);
        r6.A09(-461478630, 0);
        try {
            2Vu r4 = Fv5.A0H(r6, C6562NMk.A04(r6, 34));
            ComponentTree componentTree = (ComponentTree) r4.getValue();
            1Jx r0 = this.A00;
            boolean zA1Q = 18m.A1Q(componentTree, r0);
            C5942My3 c5942My3 = new C5942My3();
            c5942My3.A01 = componentTree;
            c5942My3.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1600L6t.A0Q(this.A01, c5942My3, AbstractC1602L6v.A0o(r6, AbstractC1603L6w.A0a(C5889MxC.A00, zA1Q), C6615NOm.A04(r4, this, 141)));
        } catch (Throwable th) {
            r6.A07();
            throw th;
        }
    }
}
