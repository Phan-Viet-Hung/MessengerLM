package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8C extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "NuxLandingPageFragment";
    public final 0V3 A00 = MU0.A00(C6562NMk.A04(this, 81));
    public final 0V3 A01;

    public M8C() {
        C6562NMk c6562NMkA04 = C6562NMk.A04(this, 85);
        0V3 r3 = C6562NMk.A03(0Rv.A0C, C6562NMk.A04(this, 82), 83);
        this.A01 = AbstractC1602L6v.A0R(r3, C6562NMk.A04(r3, 84), c6562NMkA04, 18k.A1D(LDZ.class), 18);
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        return AbstractC1600L6t.A0p(this.A00);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void onDestroy() throws 0Up {
        int iA02 = 05s.A02(1445490060);
        0V3 r2 = this.A01;
        if (!((LDZ) r2.getValue()).A0E && !csz.areEqual(((LDZ) r2.getValue()).A0D, M9N.A00)) {
            ((LDZ) r2.getValue()).A0E();
        }
        super.onDestroy();
        05s.A08(-145448747, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void onViewCreated(View view, Bundle bundle) throws 0Up {
        csz.A0n(view);
        0V3 r4 = this.A01;
        LDZ ldz = (LDZ) r4.getValue();
        ldz.A04.EDA(LDZ.A00(ldz), LDZ.A01(ldz), ldz.A0B);
        ((LDZ) r4.getValue()).A0F();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        NIF.A06(this, 1vc.A00, lifecycleScope, 54);
    }
}
