package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler;

/* JADX INFO: renamed from: X.Kab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0328Kab implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationHandler$onForegroundAppJob$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessageExpirationHandler A01;

    public RunnableC0328Kab(FbUserSession fbUserSession, MessageExpirationHandler messageExpirationHandler) {
        this.A01 = messageExpirationHandler;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessageExpirationHandler messageExpirationHandler = this.A01;
        0MK r3 = messageExpirationHandler.A02.A00;
        ((JuW) r3.get()).A02(0Rv.A04, 0Rv.A0C);
        FbUserSession fbUserSession = this.A00;
        if (MessageExpirationHandler.A00(fbUserSession, messageExpirationHandler)) {
            ((2Eg) 1DJ.A06(fbUserSession, 114856)).A03(0Rv.A08);
        }
        ((JuW) r3.get()).A01();
    }
}
