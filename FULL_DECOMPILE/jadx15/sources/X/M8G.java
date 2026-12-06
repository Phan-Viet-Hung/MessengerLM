package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8G extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "CanvasIcebreakersFragment";
    public final 0V3 A00;
    public final 0V3 A01;

    public M8G() {
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 151);
        0V3 r3 = C1618L7l.A02(0Rv.A0C, C1618L7l.A04(this, 148), 149);
        this.A01 = HqM.A00(r3, C1618L7l.A04(r3, 150), c1618L7lA04, 18k.A1D(CanvasIcebreakersViewModel.class), 165);
        this.A00 = C1618L7l.A03(this, 147);
    }

    public static final void A02(C3934M4z c3934M4z, M8G m8g) {
        C4008M8f c4008M8fA01 = C4008M8f.A01(m8g);
        String str = c3934M4z.A01;
        C4008M8f.A02(c4008M8fA01, c3934M4z.A00, new N52(c4008M8fA01, 5), str, null, c3934M4z.A02, c3934M4z.A03, c3934M4z.A04);
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        return AbstractC1600L6t.A0p(this.A00);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        NIE.A06(this, null, 1vc.A00, lifecycleScope, 33);
        C4008M8f c4008M8fA01 = C4008M8f.A01(this);
        String str = AbstractC1600L6t.A0h(c4008M8fA01.A0E).A0H;
        if (c4008M8fA01.A07 || str == null || str.length() == 0) {
            return;
        }
        c4008M8fA01.A07 = true;
        ((CanvasIcebreakersViewModel) this.A01.getValue()).A06(str, "create_image");
    }
}
