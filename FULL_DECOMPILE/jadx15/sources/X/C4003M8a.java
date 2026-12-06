package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.M8a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4003M8a extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "NuxLauncherFragment";
    public Function0 A00;
    public final 0V3 A02 = MU0.A00(C6562NMk.A04(this, 86));
    public final 7HQ A01 = 1Y8.A0A("IMPLEMENTATION").A00;

    public static final C4003M8a A01(Fragment fragment) {
        C4003M8a c4003M8a;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C4003M8a) || (c4003M8a = (C4003M8a) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be NuxLauncherFragment");
        }
        return c4003M8a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.AbstractC1735LCe
    public void onDestroy() throws 0S4 {
        int iA02 = 05s.A02(-2016527841);
        super.onDestroy();
        Function0 function0 = this.A00;
        if (function0 == null) {
            csz.A0x("onNuxed");
            throw 0S4.createAndThrow();
        }
        function0.invoke();
        05s.A08(-383112932, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, M8C.class);
    }
}
