package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.model.messages.Message;

/* JADX INFO: renamed from: X.MZk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4683MZk {
    public final 19I A01 = 19H.A00(164832);
    public final 19I A00 = 19h.A00(166016);

    public final void A00(FbUserSession fbUserSession, Context context) {
        boolean zA1S = 18m.A1S(fbUserSession, context);
        MessengerBrowserLauncher messengerBrowserLauncher = (MessengerBrowserLauncher) 19I.A0F(this.A00);
        4G5 r0 = ((1eA) 19I.A0F(this.A01)).A01();
        csz.A0a(r0);
        Uri uriBuild = r0.CIo().appendEncodedPath("settings/security_login/sessions/").build();
        csz.A0a(uriBuild);
        MessengerBrowserLauncher.A0B(context, uriBuild, fbUserSession, messengerBrowserLauncher, (Message) null, UsI.A01(4uX.A04, AbstractC5185MiV.A02(null, null, 0.0d, zA1S, false, zA1S, zA1S)), Hso.A00);
    }
}
