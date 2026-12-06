package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: renamed from: X.KSp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0139KSp implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public C0139KSp(Object obj, Object obj2, Object obj3, String str, String str2, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = obj;
        this.A05 = str;
        this.A03 = obj3;
        this.A04 = str2;
        this.A01 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t == 0) {
            int i = this.A00;
            String strA0v = 18k.A0v(HqA.A0X(i), 19);
            1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
            MailboxSDKJNI.dispatchVOOOOO(92, mailbox, this.A05, this.A03, this.A04, 1wx.A00(mailboxFutureImpl, Hrj.A00(mailboxFutureImpl, this, strA0v, i, 3), sessionedNotificationCenterCallbackManager, strA0v));
            return;
        }
        int i2 = this.A00;
        4VB.A06(i2);
        MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0201KUz c0201KUz = new C0201KUz(this, this.A03, this.A04, this.A05, i2, 1);
        Nc9 nc9 = 9Iu.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "LoadStatusForFilteredQuery", c0201KUz);
    }
}
