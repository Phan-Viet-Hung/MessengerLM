package X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.messaging.model.messages.Message;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0O extends C1709LAz {
    public Uri A00;
    public FbUserSession A01;
    public 19I A02;

    @Override // X.C1709LAz, android.text.style.ClickableSpan
    public void onClick(View view) {
        csz.A0q(view, 0);
        super.onClick(view);
        MessengerBrowserLauncher messengerBrowserLauncher = (MessengerBrowserLauncher) 19I.A0F(this.A02);
        MessengerBrowserLauncher.A0B(18l.A08(view), this.A00, this.A01, messengerBrowserLauncher, (Message) null, UsI.A02(AbstractC5185MiV.A00()), Hso.A00);
    }
}
