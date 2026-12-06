package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KO6 implements InterfaceC0673Knm {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Jib A02;
    public final /* synthetic */ QuickPromotionDefinition.Creative A03;

    public KO6(Context context, FbUserSession fbUserSession, Jib jib, QuickPromotionDefinition.Creative creative) {
        this.A03 = creative;
        this.A02 = jib;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // X.InterfaceC0673Knm
    public void ETK() {
        String str;
        QuickPromotionDefinition.Action action = this.A03._primaryAction;
        if (action == null || (str = action._url) == null) {
            throw 001.A0P();
        }
        Uri uriA04 = null;
        try {
            uriA04 = 09E.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 != null) {
            ((MessengerBrowserLauncher) 19I.A0F(this.A02.A00)).A0J(this.A00, uriA04, this.A01, 4uX.A0I, Hso.A00);
        }
    }
}
