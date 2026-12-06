package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import java.util.Collections;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8H extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "InspirationFragment";
    public final 0V3 A00;
    public final 0V3 A01;

    public M8H() {
        C6556NMe c6556NMeA02 = C6556NMe.A02(this, 39);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6556NMe.A02(C6556NMe.A02(this, 36), 37));
        this.A01 = AbstractC1602L6v.A0R(r3, C6556NMe.A02(r3, 38), c6556NMeA02, 18k.A1D(InspirationViewModel.class), 0);
        this.A00 = C6556NMe.A01(this, 35);
    }

    public static final void A02(C4840McX c4840McX, M8H m8h) {
        InspirationViewModel inspirationViewModel = (InspirationViewModel) m8h.A01.getValue();
        1G9.A07(new NIC(c4840McX, inspirationViewModel, (5Bx) null, 52), inspirationViewModel.A0D);
        inspirationViewModel.A0B.invoke(Collections.singletonList(c4840McX));
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        return AbstractC1600L6t.A0p(this.A00);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        NIE.A06(this, null, 1vc.A00, lifecycleScope, 36);
    }
}
