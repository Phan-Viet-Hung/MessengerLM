package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: renamed from: X.KSx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0147KSx implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public C0147KSx(Object obj, Object obj2, String str, String str2, int i, int i2, long j) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = obj;
        this.A01 = j;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t == 0) {
            int i = this.A00;
            String strA0v = 18k.A0v(HqA.A0X(i), 48);
            1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            MailboxSDKJNI.dispatchVJOOOOO(112, this.A01, mailbox, this.A05, (Object) null, this.A04, 1wx.A00(mailboxFutureImpl, Hrj.A00(mailboxFutureImpl, this, strA0v, i, 13), sessionedNotificationCenterCallbackManager, strA0v));
            return;
        }
        int i2 = this.A00;
        4VB.A06(i2);
        MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
        Jkr jkr = new Jkr();
        long j = this.A01;
        C0200KUy c0200KUy = new C0200KUy(this, this.A05, this.A04, i2, 1, j);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, jkr, 0, 1, (NotificationScope) null, "TamClientXmaDataclassUpdateRFXmaDataclass", c0200KUy);
    }
}
