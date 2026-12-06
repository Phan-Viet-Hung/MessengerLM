package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYQ implements 655 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ 6iR A03;
    public final /* synthetic */ PfV A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;

    public KYQ(Context context, FbUserSession fbUserSession, 6iR r3, PfV pfV, String str, String str2, String str3, long j, boolean z) {
        this.A03 = r3;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = pfV;
        this.A08 = z;
        this.A00 = j;
        this.A07 = str3;
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        190.A03(115292);
        CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel((JHL) null, (2zL) null, String.valueOf(this.A00), (String) null, (String) null, (String) null, (String) null, "direct_invite_sheet", "send_direct_invite_message_failure", (String) null, (String) null, 39C.A03("direct_invite_message_failure_reason", 0SF.A0b(th.getMessage(), " can not find cutover threadkey")));
        FbUserSession fbUserSession = this.A02;
        csz.A0n(fbUserSession);
        K3q.A01(fbUserSession, communityMessagingLoggerModel, (String) null);
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ThreadKey threadKey = (ThreadKey) obj;
        if (threadKey != null) {
            Context context = this.A01;
            FbUserSession fbUserSession = this.A02;
            String str = this.A06;
            String str2 = this.A05;
            PfV pfV = this.A04;
            boolean z = this.A08;
            long j = this.A00;
            6iR.A00(context, fbUserSession, (Jgo) null, threadKey, pfV, 0SF.A0o(str, " ", str2), str2, this.A07, j, z, false);
        }
    }
}
