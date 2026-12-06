package X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LG0 extends AbstractC1763LDz {
    public FbUserSession A00;
    public C4677MYz A01;
    public MigColorScheme A02;
    public List A03;

    public /* bridge */ /* synthetic */ void A0D(5p2 r3) {
        LET let = (LET) r3;
        csz.A0n(let);
        let.A01.EJN(0Rv.A0C);
    }

    public /* bridge */ /* synthetic */ void A0F(5p2 r3) {
        LET let = (LET) r3;
        csz.A0n(let);
        let.A01.EJN(0Rv.A00);
    }

    public /* bridge */ /* synthetic */ void A0G(5p2 r3) {
        LET let = (LET) r3;
        csz.A0n(let);
        let.A01.EJN(0Rv.A01);
    }

    public /* bridge */ /* synthetic */ void EQM(5p2 r19, int i) {
        LET let = (LET) r19;
        int i2 = 0;
        csz.A0q(let, 0);
        C2485Lct c2485Lct = (C2485Lct) AbstractC1602L6v.A14(this.A03, i);
        csz.A0q(c2485Lct, 0);
        LithoView lithoView = ((5p2) let).A0I;
        csz.A0t(lithoView, 18j.A00(3));
        LithoView lithoView2 = lithoView;
        1zx r6 = null;
        C3571LvE c3571LvE = new C3571LvE(let.A00, r6, r6, c2485Lct, let.A02, let.A03, r6, r6, i2, i2, i2, i2, 8176);
        ComponentTree componentTree = lithoView2.A01;
        if (componentTree != null) {
            componentTree.A0U(c3571LvE);
            return;
        }
        20b r1 = ComponentTree.A04(c3571LvE, lithoView2.A0B);
        r1.A07 = let.A01;
        AbstractC1600L6t.A1S(r1, lithoView2);
    }

    public /* bridge */ /* synthetic */ 5p2 EX2(ViewGroup viewGroup, int i) {
        csz.A0n(viewGroup);
        FbUserSession fbUserSession = this.A00;
        LithoView lithoViewA0G = Fv5.A0G(18l.A08(viewGroup));
        MigColorScheme migColorScheme = this.A02;
        C4677MYz c4677MYz = this.A01;
        4HX.A1O(fbUserSession, migColorScheme, c4677MYz);
        LET let = new LET(lithoViewA0G);
        let.A00 = fbUserSession;
        let.A03 = migColorScheme;
        let.A02 = c4677MYz;
        let.A01 = new 1ON(0Rv.A00);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return let;
    }
}
