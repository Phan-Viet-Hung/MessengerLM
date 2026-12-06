package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBX implements Runnable {
    public static final String __redex_internal_original_name = "AddFriendInSmallGroupRequestIntentHandler$sendFriendRequest$2$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ AddFriendInSmallGroupRequestIntentHandler A03;

    public NBX(Context context, FbUserSession fbUserSession, AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler, long j) {
        this.A03 = addFriendInSmallGroupRequestIntentHandler;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AddFriendInSmallGroupRequestIntentHandler addFriendInSmallGroupRequestIntentHandler = this.A03;
        AddFriendInSmallGroupRequestIntentHandler.A00(this.A01, this.A02, addFriendInSmallGroupRequestIntentHandler, this.A00, false);
    }
}
