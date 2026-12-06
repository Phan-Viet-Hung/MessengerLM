package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;

/* JADX INFO: renamed from: X.MgW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5074MgW {
    public final 19I A01 = 19H.A00(164832);
    public final 19I A00 = 19h.A00(166016);

    public static final MessengerInAppBrowserLaunchParam A00(String str) {
        return UsI.A01(4uX.A09, AbstractC5185MiV.A02(str, "FB_FW/2;FBAN/FB4A", 0.0d, false, true, true, true));
    }

    public final void A01(Context context, FbUserSession fbUserSession, String str, String str2) {
        csz.A0n(fbUserSession);
        if (str != null) {
            Uri uriA04 = null;
            try {
                uriA04 = 09E.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                MessengerBrowserLauncher.A0B(context, uriA04, fbUserSession, (MessengerBrowserLauncher) 19I.A0F(this.A00), (Message) null, A00(str2), Hso.A00);
            }
        }
    }
}
