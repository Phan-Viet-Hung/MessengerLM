package X;

import android.app.Activity;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5057MgD {
    public static final C5057MgD A00 = new C5057MgD();

    public final void A00(65P r6, C5283MlA c5283MlA) {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        csz.A0n(r6);
        csz.A0o(c5283MlA);
        Activity activityA00 = 1QE.A00(Fv3.A05(r6));
        if (activityA00 == null || activityA00.isFinishing() || activityA00.isDestroyed()) {
            return;
        }
        boolean zHasCapability = true;
        Object systemService = activityA00.getSystemService(000.A00(280));
        if ((systemService instanceof ConnectivityManager) && (connectivityManager = (ConnectivityManager) systemService) != null) {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            zHasCapability = false;
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                zHasCapability = networkCapabilities.hasCapability(12);
            }
        }
        1PS r1 = r6.BMg();
        String strA0M = r1.A0M(zHasCapability ? 2132027263 : 2132027267);
        String strA0M2 = r1.A0M(2132027264);
        String strA0M3 = r1.A0M(2132027242);
        DialogInterfaceOnClickListenerC5390Mna dialogInterfaceOnClickListenerC5390Mna = new DialogInterfaceOnClickListenerC5390Mna(c5283MlA, 14);
        MN8 mn8 = new MN8();
        mn8.A01 = strA0M3;
        mn8.A00 = dialogInterfaceOnClickListenerC5390Mna;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC4511MSm.A00(r6, mn8, null, strA0M2, strA0M);
    }
}
