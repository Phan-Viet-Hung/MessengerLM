package X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOH implements InterfaceC0749Kp0 {
    public final /* synthetic */ AdvancedCryptoSharedLinksTabContentImplementation A00;

    public KOH(AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation) {
        this.A00 = advancedCryptoSharedLinksTabContentImplementation;
    }

    @Override // X.InterfaceC0749Kp0
    public void ETV(IqV iqV) {
        4uX r0;
        9F4 r6 = Fv7.A0n();
        AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = this.A00;
        FbUserSession fbUserSession = advancedCryptoSharedLinksTabContentImplementation.A01;
        Context context = advancedCryptoSharedLinksTabContentImplementation.A07.A0B;
        Uri uri = iqV.A02;
        ThreadKey threadKey = advancedCryptoSharedLinksTabContentImplementation.A0A;
        if (threadKey.A1G()) {
            r0 = 4uX.A0j;
        } else {
            r0 = (threadKey.A1t() || threadKey.A1J()) ? 4uX.A11 : 4uX.A1K;
        }
        r6.A0H(context, uri, fbUserSession, r0);
        advancedCryptoSharedLinksTabContentImplementation.A0C.A0E(fbUserSession, AdvancedCryptoSharedLinksTabContentImplementation.A0L);
    }

    @Override // X.InterfaceC0749Kp0
    public void F2o() {
        AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = this.A00;
        ((Cu5) 19I.A0F(advancedCryptoSharedLinksTabContentImplementation.A04)).A00(JHM.A0c, advancedCryptoSharedLinksTabContentImplementation.A01, advancedCryptoSharedLinksTabContentImplementation.A0A, 6);
    }
}
