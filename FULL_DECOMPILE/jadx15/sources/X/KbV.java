package X;

import com.facebook.messaging.communitymessaging.invitelink.handlers.CommunityMessagingUserVisibleErrorDialogFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbV implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingJoinFlowHandler$showUserVisibleErrorDialog$1";
    public final /* synthetic */ K5M A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public KbV(K5M k5m, String str, String str2) {
        this.A00 = k5m;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K5M k5m = this.A00;
        0YG r2 = k5m.A01;
        if (r2.A1W()) {
            HqA.A14(k5m.A00, this.A01, 1);
        } else {
            CommunityMessagingUserVisibleErrorDialogFragment.A03(r2, this.A02, this.A01);
        }
    }
}
