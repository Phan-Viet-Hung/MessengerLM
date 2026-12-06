package X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LE4 extends 3DA {
    public final FbUserSession A00;
    public final C4677MYz A01;
    public final MigColorScheme A02;
    public final List A03;
    public final boolean A04;

    public LE4(FbUserSession fbUserSession, C4677MYz c4677MYz, MigColorScheme migColorScheme, boolean z) {
        csz.A0n(fbUserSession);
        csz.A0o(migColorScheme);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = c4677MYz;
        this.A04 = z;
        this.A03 = 001.A0z();
    }

    public /* bridge */ /* synthetic */ void EQM(5p2 r18, int i) {
        LEU leu = (LEU) r18;
        int i2 = 0;
        csz.A0q(leu, 0);
        C2485Lct c2485Lct = (C2485Lct) AbstractC1602L6v.A14(this.A03, i);
        csz.A0q(c2485Lct, 0);
        LithoView lithoView = ((5p2) leu).A0I;
        csz.A0t(lithoView, 18j.A00(3));
        LithoView lithoView2 = lithoView;
        Integer num = c2485Lct.A00;
        int iIntValue = num != null ? num.intValue() : leu.A03.B7b();
        C4677MYz c4677MYz = c2485Lct.A02;
        if (c4677MYz == null) {
            c4677MYz = leu.A02;
        }
        if (leu.A04) {
            1zx r5 = null;
            lithoView2.A12(new C3571LvE(leu.A00, r5, r5, c2485Lct, c4677MYz, leu.A03, r5, r5, iIntValue, i2, i2, i2, 8112));
            return;
        }
        1zx r6 = null;
        1PS r2 = new 1PS(18l.A08(leu.A01), (1uG) null, (1Pk) null);
        C3571LvE c3571LvE = new C3571LvE(leu.A00, r6, r6, c2485Lct, c4677MYz, leu.A03, r6, r6, iIntValue, i2, i2, i2, 8112);
        20b r0 = new 20b(r2);
        r0.A04 = c3571LvE;
        Fv9.A1D(r0, lithoView2);
    }

    public /* bridge */ /* synthetic */ 5p2 EX2(ViewGroup viewGroup, int i) {
        csz.A0n(viewGroup);
        FbUserSession fbUserSession = this.A00;
        LithoView lithoViewA0G = Fv5.A0G(18l.A08(viewGroup));
        MigColorScheme migColorScheme = this.A02;
        C4677MYz c4677MYz = this.A01;
        boolean z = this.A04;
        LEU leu = new LEU(lithoViewA0G);
        leu.A00 = fbUserSession;
        leu.A01 = lithoViewA0G;
        leu.A03 = migColorScheme;
        leu.A02 = c4677MYz;
        leu.A04 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return leu;
    }

    public int getItemCount() {
        return this.A03.size();
    }
}
