package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M6k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3966M6k extends M8N {
    public static C3966M6k A02 = null;
    public static final String __redex_internal_original_name = "CanvasCameraRollLauncherFragment";
    public Function1 A00;
    public final 0V3 A01 = C1618L7l.A03(this, 140);

    public static final C3966M6k A01(Fragment fragment) {
        C3966M6k c3966M6k;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C3966M6k) || (c3966M6k = (C3966M6k) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be CanvasCameraRollLauncherFragment");
        }
        return c3966M6k;
    }

    public void onPause() {
        int iA02 = 05s.A02(-1356347287);
        super.onPause();
        if (csz.areEqual(A02, this)) {
            A02 = null;
        }
        05s.A08(1020739915, iA02);
    }

    public void onResume() {
        int iA02 = 05s.A02(1888856110);
        super.onResume();
        A02 = this;
        05s.A08(1843809978, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, M8L.class);
    }
}
