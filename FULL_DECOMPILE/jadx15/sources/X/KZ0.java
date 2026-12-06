package X;

import android.content.res.Resources;
import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZ0 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadNameSettingDialogFragment$afterSaveDetailsError$1";
    public final /* synthetic */ ThreadNameSettingDialogFragment A00;

    public KZ0(ThreadNameSettingDialogFragment threadNameSettingDialogFragment) {
        this.A00 = threadNameSettingDialogFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        ThreadNameSettingDialogFragment threadNameSettingDialogFragment = this.A00;
        7hV r2 = threadNameSettingDialogFragment.A03;
        if (r2 == null) {
            csz.A0x("errorDialogs");
            throw 0S4.createAndThrow();
        }
        Resources resourcesA0A = 7Bs.A0A(threadNameSettingDialogFragment);
        csz.A0a(resourcesA0A);
        K1g k1g = new K1g(resourcesA0A);
        Resources resourcesA0A2 = 7Bs.A0A(threadNameSettingDialogFragment);
        csz.A0a(resourcesA0A2);
        k1g.A05 = 3GX.A02(resourcesA0A2);
        k1g.A01(2132024435);
        k1g.A02 = K8A.A00(threadNameSettingDialogFragment, 39);
        r2.A03(new K4g(k1g));
    }
}
