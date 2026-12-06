package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSJ implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KSJ(Object obj, Object obj2, String str, int i, int i2, long j) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = obj;
        this.A01 = j;
        this.A04 = str;
        this.A02 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA00;
        long j;
        String str;
        int i;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                int i2 = this.A00;
                String strA0v = 18k.A0v(HqA.A0X(i2), 45);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl, Hrj.A00(mailboxFutureImpl, this, strA0v, i2, 9), sessionedNotificationCenterCallbackManager, strA0v);
                j = this.A01;
                str = this.A04;
                i = 105;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int i3 = this.A00;
                String strA0v2 = 18k.A0v(HqA.A0X(i3), 8);
                1wx sessionedNotificationCenterCallbackManager2 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl2, Hrj.A00(mailboxFutureImpl2, this, strA0v2, i3, 30), sessionedNotificationCenterCallbackManager2, strA0v2);
                j = this.A01;
                str = this.A04;
                i = 53;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int i4 = this.A00;
                String strA0v3 = 18k.A0v(HqA.A0X(i4), 6);
                1wx sessionedNotificationCenterCallbackManager3 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A03;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl3, Hrj.A00(mailboxFutureImpl3, this, strA0v3, i4, 31), sessionedNotificationCenterCallbackManager3, strA0v3);
                j = this.A01;
                str = this.A04;
                i = 54;
                break;
            default:
                int i5 = this.A00;
                4VB.A06(i5);
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                Hqt hqt = new Hqt(this, this.A04, i5, 2, this.A01);
                String strA00 = Nc0.A00(266);
                Nc9 nc9 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl4, mailboxNullableA0l, 0, 0, (NotificationScope) null, strA00, hqt);
                return;
        }
        MailboxSDKJNI.dispatchVJOOO(i, j, mailbox, str, notificationScopeA00);
    }
}
