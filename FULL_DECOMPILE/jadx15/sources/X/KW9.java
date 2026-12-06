package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KW9 implements Hm9 {
    public final FbUserSession A00;
    public final 38y A01;
    public final 19I A02 = 19h.A00(98973);
    public final ThreadKey A03;

    public KW9(FbUserSession fbUserSession, 38y r3, ThreadKey threadKey) {
        this.A03 = threadKey;
        this.A00 = fbUserSession;
        this.A01 = r3;
    }

    public void Dis(Context context, Bwn bwn) {
        csz.A0n(context);
        csz.A0o(bwn);
        if (bwn instanceof C2552Leb) {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession instanceof InterfaceC6707NSb) {
                7Bs.A0M(fbUserSession, (4uo) 19I.A0F(this.A02), this.A03, "TopicSubscriptionViewCallToActionHandler").A03(new KKK(5, context, this, fbUserSession));
            }
        }
    }
}
