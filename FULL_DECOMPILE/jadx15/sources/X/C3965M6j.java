package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.M6j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3965M6j extends M8N {
    public static final String __redex_internal_original_name = "ImagineVideoLauncherFragment";
    public final 0V3 A03 = C6563NMl.A02(this, 0);
    public final 0V3 A01 = C6558NMg.A01(this, 167);
    public final 0V3 A02 = C6558NMg.A01(this, 168);
    public Function1 A00 = C6607NOe.A02(10);

    public static final C3965M6j A01(Fragment fragment) {
        C3965M6j c3965M6j;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C3965M6j) || (c3965M6j = (C3965M6j) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be ImagineVideoLauncherFragment");
        }
        return c3965M6j;
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A03.getValue();
        AbstractC5296Mlq.A04(this, M8K.class);
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.AAK(new L9A(view, 7));
        }
    }
}
