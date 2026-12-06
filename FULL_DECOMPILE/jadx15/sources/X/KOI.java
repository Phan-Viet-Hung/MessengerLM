package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.links.tabcontent.SharedLinksTabContentImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOI implements InterfaceC0749Kp0 {
    public final /* synthetic */ SharedLinksTabContentImplementation A00;

    public KOI(SharedLinksTabContentImplementation sharedLinksTabContentImplementation) {
        this.A00 = sharedLinksTabContentImplementation;
    }

    @Override // X.InterfaceC0749Kp0
    public void ETV(IqV iqV) {
        4uX r0;
        9F4 r6 = Fv7.A0n();
        SharedLinksTabContentImplementation sharedLinksTabContentImplementation = this.A00;
        FbUserSession fbUserSession = sharedLinksTabContentImplementation.A01;
        Context context = sharedLinksTabContentImplementation.A06.A0B;
        Uri uri = iqV.A02;
        ThreadKey threadKey = sharedLinksTabContentImplementation.A09;
        if (threadKey.A1G()) {
            r0 = 4uX.A0j;
        } else {
            r0 = (threadKey.A1t() || threadKey.A1J()) ? 4uX.A11 : 4uX.A1K;
        }
        r6.A0H(context, uri, fbUserSession, r0);
        sharedLinksTabContentImplementation.A0B.A0E(fbUserSession, SharedLinksTabContentImplementation.A0E);
    }

    @Override // X.InterfaceC0749Kp0
    public void F2o() {
        SharedLinksTabContentImplementation sharedLinksTabContentImplementation = this.A00;
        ((Cu5) 19I.A0F(sharedLinksTabContentImplementation.A04)).A00(JHM.A0c, sharedLinksTabContentImplementation.A01, sharedLinksTabContentImplementation.A09, 6);
    }
}
