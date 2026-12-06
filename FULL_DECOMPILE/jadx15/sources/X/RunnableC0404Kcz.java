package X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Kcz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0404Kcz implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingNotificationSuppressionChecker$checkForThreadStatus$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CommunityMessagingNotification A01;
    public final /* synthetic */ Jjr A02;
    public final /* synthetic */ Jsi A03;
    public final /* synthetic */ Q6D A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ 1xf A06;
    public final /* synthetic */ 1G5 A07;

    public RunnableC0404Kcz(FbUserSession fbUserSession, CommunityMessagingNotification communityMessagingNotification, Jjr jjr, Jsi jsi, Q6D q6d, ThreadKey threadKey, 1xf r7, 1G5 r8) {
        this.A04 = q6d;
        this.A05 = threadKey;
        this.A00 = fbUserSession;
        this.A07 = r8;
        this.A06 = r7;
        this.A01 = communityMessagingNotification;
        this.A02 = jjr;
        this.A03 = jsi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q6D q6d = this.A04;
        ThreadKey threadKey = this.A05;
        FbUserSession fbUserSession = this.A00;
        LiveData liveDataApj = q6d.Apj(fbUserSession, threadKey);
        1G5 r8 = this.A07;
        1xf r6 = this.A06;
        liveDataApj.observeForever(new KBZ(0, fbUserSession, this.A01, this.A03, liveDataApj, r6, this.A02, r8));
    }
}
