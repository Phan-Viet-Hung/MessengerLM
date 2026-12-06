package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8I extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "MetaAIConsentNuxLandingFragment";
    public boolean A00;
    public boolean A01;
    public final 0V3 A02;

    public M8I() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 103);
        0V3 r3 = C6563NMl.A01(0Rv.A0C, C6563NMl.A03(this, 100), 101);
        this.A02 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 102), c6563NMlA03, 18k.A1D(LDE.class), 16);
    }

    public static final M8P A02(Fragment fragment) {
        M8P m8p;
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof M8P) || (m8p = (M8P) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be NuxLauncherFragment");
        }
        return m8p;
    }

    public void onDestroy() {
        int iA02 = 05s.A02(1641603915);
        if (this.A01 && !this.A00) {
            this.A00 = true;
            001.A07().post(new RunnableC6318NAt(getActivity() != null ? ((C4757Mb9) ((LDE) this.A02.getValue()).A03.getValue()).A01 : false, ((N0K) A02(this).A00.getValue()).A01));
        }
        super.onDestroy();
        05s.A08(654298171, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        NIF.A06(this, 1vc.A00, lifecycleScope, 50);
    }
}
