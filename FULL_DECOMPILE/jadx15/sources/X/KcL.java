package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AcceptFriendRequestIntentHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcL implements Runnable {
    public static final String __redex_internal_original_name = "AcceptFriendRequestIntentHandler$acceptFriendRequest$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 1PS A02;
    public final /* synthetic */ AcceptFriendRequestIntentHandler A03;

    public KcL(Context context, FbUserSession fbUserSession, 1PS r3, AcceptFriendRequestIntentHandler acceptFriendRequestIntentHandler) {
        this.A03 = acceptFriendRequestIntentHandler;
        this.A01 = fbUserSession;
        this.A02 = r3;
        this.A00 = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AcceptFriendRequestIntentHandler.A00(this.A02, this.A00.getString(2132017881));
    }
}
