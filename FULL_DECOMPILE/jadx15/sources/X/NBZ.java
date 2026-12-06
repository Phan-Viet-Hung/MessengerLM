package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBZ implements Runnable {
    public static final String __redex_internal_original_name = "SendFriendRequestIntentHandler$sendFriendRequest$2$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 1PS A02;
    public final /* synthetic */ SendFriendRequestIntentHandler A03;

    public NBZ(FbUserSession fbUserSession, 1PS r2, SendFriendRequestIntentHandler sendFriendRequestIntentHandler, long j) {
        this.A03 = sendFriendRequestIntentHandler;
        this.A01 = fbUserSession;
        this.A02 = r2;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1PS r4 = this.A02;
        C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r4, r4.A0M(2132023964));
        AbstractC4862Mct.A01(CallerContext.A0A("SendFriendRequestIntentHandler"), MXK.A01, c1822LGoA0D, null, r4).A01();
    }
}
