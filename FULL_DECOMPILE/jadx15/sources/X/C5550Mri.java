package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.view.ContextThemeWrapper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.model.messages.Message;

/* JADX INFO: renamed from: X.Mri, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5550Mri implements Se4 {
    public final 19I A01 = 19h.A00(131410);
    public final 19I A02 = 19H.A00(166174);
    public final 19I A00 = 19H.A00(82167);

    public Intent Bzc(Context context, InterfaceC6707NSb interfaceC6707NSb, String str) {
        if (((context instanceof ContextThemeWrapper) && ((ContextWrapper) context).getBaseContext() == null) || !"/checkpoint/block".equals(str)) {
            return null;
        }
        C5074MgW c5074MgW = (C5074MgW) 19I.A0F(this.A01);
        String str2 = ((EnF) 19I.A0F(this.A00)).A01;
        MessengerBrowserLauncher messengerBrowserLauncher = (MessengerBrowserLauncher) 19I.A0F(c5074MgW.A00);
        Uri uriBuild = ((1eA) 19I.A0F(c5074MgW.A01)).A01().CIo().path("/checkpoint/block").build();
        csz.A0a(uriBuild);
        return MessengerBrowserLauncher.A00(context, uriBuild, (FbUserSession) interfaceC6707NSb, messengerBrowserLauncher, (Message) null, C5074MgW.A00(str2), false);
    }

    public Intent Bzd(Context context, InterfaceC6707NSb interfaceC6707NSb, String str) {
        csz.A0n(interfaceC6707NSb);
        if (context == null) {
            return null;
        }
        return ((Ryx) 19I.A0F(this.A02)).Bzd(context, interfaceC6707NSb, str);
    }

    public Intent Bze(Context context, Intent intent, InterfaceC6707NSb interfaceC6707NSb, String str) {
        csz.A0f(str);
        return Bzd(context, interfaceC6707NSb, str);
    }

    public Intent Bzu(Context context, InterfaceC6707NSb interfaceC6707NSb, String str) {
        csz.A0n(interfaceC6707NSb);
        return Bzd(context, interfaceC6707NSb, str);
    }
}
