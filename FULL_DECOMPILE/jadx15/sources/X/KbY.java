package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.communitymessaging.notify.survey.CommunityMessagingNotificationSurveyData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbY implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingReceiver$handleSurveyResponse$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 19I A01;
    public final /* synthetic */ CommunityMessagingNotification A02;

    public KbY(FbUserSession fbUserSession, 19I r2, CommunityMessagingNotification communityMessagingNotification) {
        this.A02 = communityMessagingNotification;
        this.A00 = fbUserSession;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CommunityMessagingNotification communityMessagingNotification = this.A02;
        communityMessagingNotification.A00 = CommunityMessagingNotificationSurveyData.A00(communityMessagingNotification.A0G(), true);
        ((2zw) 19I.A0F(this.A01)).A04(this.A00, communityMessagingNotification);
    }
}
