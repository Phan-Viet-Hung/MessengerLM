package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBY implements Runnable {
    public static final String __redex_internal_original_name = "SendFriendRequestIntentHandler$sendFriendRequest$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 1PS A02;
    public final /* synthetic */ SendFriendRequestIntentHandler A03;

    public NBY(FbUserSession fbUserSession, 1PS r2, SendFriendRequestIntentHandler sendFriendRequestIntentHandler, long j) {
        this.A03 = sendFriendRequestIntentHandler;
        this.A01 = fbUserSession;
        this.A02 = r2;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A01;
        1PS r6 = this.A02;
        long j = this.A00;
        C1822LGo c1822LGoA0D = AbstractC5347Mmr.A0D(r6, r6.A0M(2132023965));
        LGD lgd = new LGD(r6);
        lgd.A0X(r6.A0M(2132020292));
        lgd.A0W(r6.A0M(2132020292));
        AbstractC5347Mmr.A0Y(lgd, c1822LGoA0D, new 2LP((1PS) null, (Function0) null, new fcs(j, fbUserSession, 2)));
        AbstractC4862Mct.A01(CallerContext.A0A("SendFriendRequestIntentHandler"), MXK.A01, c1822LGoA0D, null, r6).A01();
    }
}
