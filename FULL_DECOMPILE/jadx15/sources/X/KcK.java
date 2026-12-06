package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcK implements Runnable {
    public static final String __redex_internal_original_name = "AcceptFriendInSmallGroupRequestIntentHandler$acceptFriendRequest$2$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 1PS A02;
    public final /* synthetic */ AcceptFriendInSmallGroupRequestIntentHandler A03;

    public KcK(Context context, FbUserSession fbUserSession, 1PS r3, AcceptFriendInSmallGroupRequestIntentHandler acceptFriendInSmallGroupRequestIntentHandler) {
        this.A03 = acceptFriendInSmallGroupRequestIntentHandler;
        this.A01 = fbUserSession;
        this.A02 = r3;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AcceptFriendInSmallGroupRequestIntentHandler.A00(this.A02, this.A00.getString(2132017876));
    }
}
