package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTD implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public KTD(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, String str3, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A06 = str;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A05 = str2;
        this.A04 = str3;
        this.A00 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.$t != 0) {
            Mailbox mailbox = (Mailbox) obj;
            String strA0v = 18k.A0v(J6G.A00, 3);
            MailboxReportingSDKJNI.dispatchVOOOOOOO(5, mailbox, this.A05, this.A03, this.A06, this.A01, this.A04, Hqh.A00((MailboxFutureImpl) this.A02, mailbox.getSessionedNotificationCenterCallbackManager(), this, strA0v, 36));
            return;
        }
        AccountSession accountSession = (AccountSession) obj;
        String strA0v2 = 18k.A0v(J6K.A00, 3);
        1wx sessionedNotificationCenterCallbackManager = accountSession.getSessionedNotificationCenterCallbackManager();
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A01;
        NotificationScope notificationScopeA03 = sessionedNotificationCenterCallbackManager.A03(new Hqh(this, mailboxFutureImpl, strA0v2, 28), strA0v2, 1);
        mailboxFutureImpl.setNotification(strA0v2, notificationScopeA03);
        MailboxPaymentsJNI.dispatchVOOOOOOO(1, accountSession, this.A06, this.A03, this.A02, this.A05, this.A04, notificationScopeA03);
    }
}
