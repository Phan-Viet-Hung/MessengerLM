package X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8O extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "DepSideChatFullscreenFragment";

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        A0N(C5341Mml.A00(null, null, null, null, AbstractC1600L6t.A0p(((AbstractC3907M3x) this).A02), new C5161Mi0(7HS.A11, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6607NOe.A01(), 2132029188), null, null, null, null, QJa.A00, null, 1073741375, 0L, false, false, true, false, false, false, false));
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            N0M n0m = (N0M) A0D();
            6KS r5 = new 6KS();
            Parcelable parcelable = n0m.A01;
            long j = n0m.A00;
            csz.A0q(parcelable, 0);
            Bundle bundleA06 = 001.A06();
            bundleA06.putParcelable("thread_key", parcelable);
            bundleA06.putLong(4HV.A00(594), j);
            bundleA06.putBoolean("is_fullscreen", true);
            r5.setArguments(bundleA06);
            08j r1 = HqC.A0E(this);
            r1.A0O(r5, 2131430311);
            r1.A07();
        }
    }
}
