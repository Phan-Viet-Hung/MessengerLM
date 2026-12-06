package X;

import android.net.Uri;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;

/* JADX INFO: renamed from: X.Mjn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5211Mjn {
    public final 19I A01 = 19H.A00(164832);
    public final 19I A00 = 19h.A00(166016);

    public static final Uri A00(C5211Mjn c5211Mjn, String str) {
        4G5 r0 = ((1eA) 19I.A0F(c5211Mjn.A01)).A01();
        csz.A0a(r0);
        Uri uriBuild = r0.CIo().appendPath(str).build();
        csz.A0a(uriBuild);
        return uriBuild;
    }

    public static final MessengerInAppBrowserLaunchParam A01(4uX r8) {
        return UsI.A01(r8, AbstractC5185MiV.A02(null, null, 0.0d, true, false, true, true));
    }
}
