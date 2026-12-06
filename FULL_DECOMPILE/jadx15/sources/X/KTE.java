package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTE implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ J6G A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ java.util.Map A07;

    public KTE(MailboxFutureImpl mailboxFutureImpl, J6G j6g, String str, String str2, String str3, java.util.Map map, int i, long j) {
        this.A02 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A07 = map;
        this.A03 = j6g;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA0v = 18k.A0v(J6G.A00, 11);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        NotificationScope notificationScopeA03 = sessionedNotificationCenterCallbackManager.A03(new Hqh(this, mailboxFutureImpl, strA0v, 32), strA0v, 1);
        mailboxFutureImpl.setNotification(strA0v, notificationScopeA03);
        MailboxReportingSDKJNI.dispatchVIJOOOOOO(1, this.A00, this.A01, mailbox, this.A06, this.A04, this.A05, this.A07, notificationScopeA03);
    }
}
