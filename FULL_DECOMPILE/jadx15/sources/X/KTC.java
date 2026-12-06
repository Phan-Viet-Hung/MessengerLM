package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTC implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    public KTC(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i, int i2) {
        this.$t = i2;
        this.A04 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A02 = obj4;
        this.A06 = str;
        this.A05 = str2;
        this.A01 = obj3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t != 0) {
            int i = this.A00;
            String strA0v = 18k.A0v(HqA.A0X(i), 34);
            1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
            MailboxSDKJNI.dispatchVOOOOOO(98, mailbox, this.A06, this.A03, this.A04, this.A05, 1wx.A00(mailboxFutureImpl, Hrj.A00(mailboxFutureImpl, this, strA0v, i, 6), sessionedNotificationCenterCallbackManager, strA0v));
            return;
        }
        NotificationScope notificationScopeA0Z = HqA.A0Z(J6M.A00, mailbox, this.A04);
        MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
        int i2 = this.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, false, 0, 1, notificationScopeA0Z, "UpdateDiscoverableChatDirectInvite", new C0201KUz(this, this.A02, this.A05, this.A06, i2, 0));
    }
}
