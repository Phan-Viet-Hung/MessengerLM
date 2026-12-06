package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUM implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public KUM(37V r1, 95s r2, String str, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        switch (i2) {
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 5:
            case 6:
                this.A02 = r1;
                this.A03 = str;
                break;
            case 4:
            default:
                this.A03 = str;
                this.A02 = r1;
                break;
        }
        this.A01 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        NotificationScope notificationScopeA00;
        int i;
        switch (this.$t) {
            case 0:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, false, 0, 1, (NotificationScope) null, "ReportAppState", new Pix(this, this.A03, this.A00, 0));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                mailbox = (Mailbox) obj;
                int i2 = this.A00;
                4VB.A06(i2);
                String strA0v = 18k.A0v(95s.A00, 37);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl, new Fw0(mailboxFutureImpl, this, strA0v, i2, 1), sessionedNotificationCenterCallbackManager, strA0v);
                i = 102;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Mailbox mailbox2 = (Mailbox) obj;
                int i3 = this.A00;
                4VB.A06(i3);
                String strA0v2 = 18k.A0v(95s.A00, 35);
                1wx sessionedNotificationCenterCallbackManager2 = mailbox2.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                mailboxFutureImpl2.setNotification(strA0v2, sessionedNotificationCenterCallbackManager2.A02(new HMy(i3, 1, mailboxFutureImpl2, this), strA0v2));
                MailboxSDKJNI.dispatchVOO(25, mailbox2, this.A03);
                return;
            case 3:
                mailbox = (Mailbox) obj;
                int i4 = this.A00;
                4VB.A06(i4);
                String strA0v3 = 18k.A0v(95s.A00, 36);
                1wx sessionedNotificationCenterCallbackManager3 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl3, new Fw0(mailboxFutureImpl3, this, strA0v3, i4, 11), sessionedNotificationCenterCallbackManager3, strA0v3);
                i = 26;
                break;
            case 4:
                4VB.A06(this.A00);
                MailboxSDKJNI.dispatchVOO(29, obj, this.A03);
                ((MailboxObservableImpl) this.A02).setResult((Object) null);
                return;
            case 5:
                mailbox = (Mailbox) obj;
                int i5 = this.A00;
                4VB.A06(i5);
                String strA0v4 = 18k.A0v(95s.A00, 15);
                1wx sessionedNotificationCenterCallbackManager4 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl4, new Fw0(mailboxFutureImpl4, this, strA0v4, i5, 13), sessionedNotificationCenterCallbackManager4, strA0v4);
                i = 40;
                break;
            default:
                mailbox = (Mailbox) obj;
                int i6 = this.A00;
                4VB.A06(i6);
                String strA0v5 = 18k.A0v(95s.A00, 3);
                1wx sessionedNotificationCenterCallbackManager5 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl5, new Fw0(mailboxFutureImpl5, this, strA0v5, i6, 17), sessionedNotificationCenterCallbackManager5, strA0v5);
                i = 85;
                break;
        }
        MailboxSDKJNI.dispatchVOOO(i, mailbox, this.A03, notificationScopeA00);
    }

    public KUM(MailboxFutureImpl mailboxFutureImpl, 9Of r3, String str, int i) {
        this.$t = 0;
        this.A02 = mailboxFutureImpl;
        this.A00 = i;
        this.A03 = str;
        this.A01 = r3;
    }
}
