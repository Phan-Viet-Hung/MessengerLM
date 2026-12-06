package X;

import android.net.Uri;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.browser.util.MessengerBrowserLauncher;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRK implements InterfaceC0701KoE {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public KRK(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0701KoE
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                csz.A0n(view);
                IzP izP = (IzP) this.A01;
                OIO oio = izP.A03;
                InterfaceC0794Kpj interfaceC0794Kpj = izP.A02;
                MigColorScheme migColorScheme = izP.A05;
                interfaceC0794Kpj.EY1(oio, migColorScheme);
                JYP.A00(view, migColorScheme, 1BH.A03);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(view);
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04("https://www.facebook.com/help/211926158839933?cms_platform=android-app&helpref=platform_switcher");
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null) {
                    K6H k6h = (K6H) this.A01;
                    ((MessengerBrowserLauncher) 19I.A0F(k6h.A0D)).A0J(18l.A08(view), uriA04, (FbUserSession) this.A00, 4uX.A11, Hso.A00);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((InterfaceC0732Koj) this.A00).ETT((C0280KYe) this.A01);
                break;
            case 3:
                csz.A0n(view);
                ((InterfaceC0620Kml) this.A00).A03.invoke(view);
                HqD.A0W().A06(((Htd) this.A01).A00, 0Rv.A00, (Integer) null, true);
                break;
            default:
                OQ7 oq7 = (OQ7) this.A01;
                Oog oog = oq7.A05;
                FbUserSession fbUserSession = oq7.A02;
                oog.A00(oq7.A00, oq7.A01, fbUserSession, (User) this.A00);
                break;
        }
    }
}
