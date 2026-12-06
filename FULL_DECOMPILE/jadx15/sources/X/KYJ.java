package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYJ implements 655 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ 19I A02;
    public final /* synthetic */ Jgo A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public KYJ(FbUserSession fbUserSession, 19I r2, Jgo jgo, ThreadKey threadKey, String str, String str2, long j) {
        this.A00 = j;
        this.A04 = threadKey;
        this.A06 = str;
        this.A05 = str2;
        this.A01 = fbUserSession;
        this.A03 = jgo;
        this.A02 = r2;
    }

    public void Edf(Throwable th) {
        csz.A0q(th, 0);
        String message = th.getMessage();
        if (message == null) {
            message = "message failure unknown";
        }
        CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(this.A00), (String) null, 18m.A0j(this.A04), (String) null, (String) null, "direct_invite_sheet", "send_direct_invite_message_failure", (String) null, (String) null, ANT.A0q("direct_invite_message_failure_reason", message, 02y.A00("direct_invite_message_thread_type", this.A06), 02y.A00("direct_invite_message_thread_level", this.A05)));
        19I.A0H(this.A02);
        FbUserSession fbUserSession = this.A01;
        csz.A0n(fbUserSession);
        K3q.A01(fbUserSession, communityMessagingLoggerModel, (String) null);
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(this.A00), (String) null, 18m.A0j(this.A04), (String) null, (String) null, "direct_invite_sheet", "send_direct_invite_message_success", (String) null, (String) null, 39C.A04("direct_invite_message_thread_level", this.A05, 02y.A00("direct_invite_message_thread_type", this.A06)));
        19I.A0H(this.A02);
        FbUserSession fbUserSession = this.A01;
        csz.A0n(fbUserSession);
        K3q.A01(fbUserSession, communityMessagingLoggerModel, (String) null);
        Jgo jgo = this.A03;
        if (jgo != null) {
            I0v.A02(jgo.A00);
        }
    }
}
