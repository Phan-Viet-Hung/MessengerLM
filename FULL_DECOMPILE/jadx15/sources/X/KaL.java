package X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaL implements Runnable {
    public static final String __redex_internal_original_name = "SuggestedCommunityChatClickActionHelper$logInboxTabDataAndViewChannel$1";
    public final /* synthetic */ IpV A00;
    public final /* synthetic */ K0u A01;

    public KaL(IpV ipV, K0u k0u) {
        this.A01 = k0u;
        this.A00 = ipV;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K0u k0u = this.A01;
        IpV ipV = this.A00;
        FbUserSession fbUserSession = k0u.A02;
        LiveData liveDataApj = ((Q6D) 1DJ.A06(fbUserSession, 65627)).Apj(fbUserSession, ThreadKey.A08(ipV.A05));
        liveDataApj.observeForever(new KBi(7, liveDataApj, ipV, k0u));
    }
}
