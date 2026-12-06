package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8A extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "CanvasCreationFragment";
    public final 0V3 A00;
    public final 0V3 A01;
    public final 0V3 A02;

    public M8A() {
        Integer num = 0Rv.A0C;
        this.A01 = C1618L7l.A02(num, this, 142);
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 146);
        0V3 r3 = C1618L7l.A02(num, C1618L7l.A04(this, 143), 144);
        this.A02 = HqM.A00(r3, C1618L7l.A04(r3, 145), c1618L7lA04, 18k.A1D(CanvasCreationViewModel.class), 164);
        this.A00 = C1618L7l.A03(this, 141);
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        return AbstractC1600L6t.A0p(this.A00);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        4Di r3 = 1vc.A00;
        NIE.A06(this, null, r3, lifecycleScope, 31);
        NIE.A06(this, null, r3, LifecycleOwnerKt.getLifecycleScope(this), 32);
    }
}
