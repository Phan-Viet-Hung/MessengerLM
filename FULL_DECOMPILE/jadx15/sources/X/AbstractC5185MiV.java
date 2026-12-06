package X;

import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MiV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5185MiV {
    public static MessengerWebViewParams A00() {
        return A02(null, null, 1.0d, false, false, true, true);
    }

    public static MessengerWebViewParams A01(double d, boolean z) {
        return A02(null, null, d, false, false, false, z);
    }

    public static MessengerWebViewParams A02(String str, String str2, double d, boolean z, boolean z2, boolean z3, boolean z4) {
        if (d < 0.25d || d > 1.0d) {
            d = 1.0d;
        }
        MessengerWebViewParams messengerWebViewParams = new MessengerWebViewParams();
        messengerWebViewParams.A00 = d;
        messengerWebViewParams.A02 = str2;
        messengerWebViewParams.A01 = str;
        messengerWebViewParams.A04 = z2;
        messengerWebViewParams.A03 = z;
        messengerWebViewParams.A09 = z4;
        messengerWebViewParams.A06 = z3;
        messengerWebViewParams.A08 = false;
        messengerWebViewParams.A07 = false;
        messengerWebViewParams.A05 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return messengerWebViewParams;
    }
}
