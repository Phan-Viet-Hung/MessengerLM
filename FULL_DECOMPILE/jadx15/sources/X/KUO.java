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
public final class KUO implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KUO(37V r1, 9Iu r2, Number number, String str, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = r1;
        this.A04 = str;
        this.A03 = number;
        this.A01 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA00;
        String str;
        Object obj2;
        int i;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                int i2 = this.A00;
                String strA0v = 18k.A0v(HqA.A0X(i2), 49);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl, Hrj.A00(mailboxFutureImpl, this, strA0v, i2, 20), sessionedNotificationCenterCallbackManager, strA0v);
                str = this.A04;
                obj2 = this.A03;
                i = 38;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int i3 = this.A00;
                String strA0v2 = 18k.A0v(HqA.A0X(i3), 49);
                1wx sessionedNotificationCenterCallbackManager2 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl2, Hrj.A00(mailboxFutureImpl2, this, strA0v2, i3, 21), sessionedNotificationCenterCallbackManager2, strA0v2);
                str = this.A04;
                obj2 = this.A03;
                i = 41;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int i4 = this.A00;
                String strA0v3 = 18k.A0v(HqA.A0X(i4), 22);
                1wx sessionedNotificationCenterCallbackManager3 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl3, Hrj.A00(mailboxFutureImpl3, this, strA0v3, i4, 22), sessionedNotificationCenterCallbackManager3, strA0v3);
                str = this.A04;
                obj2 = this.A03;
                i = 44;
                break;
            case 3:
                int i5 = this.A00;
                String strA0v4 = 18k.A0v(HqA.A0X(i5), 8);
                1wx sessionedNotificationCenterCallbackManager4 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl4, Hrj.A00(mailboxFutureImpl4, this, strA0v4, i5, 33), sessionedNotificationCenterCallbackManager4, strA0v4);
                str = this.A04;
                obj2 = this.A03;
                i = 56;
                break;
            case 4:
                int i6 = this.A00;
                4VB.A06(i6);
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                C0188KUm c0188KUm = new C0188KUm(this, this.A03, this.A04, i6, 2);
                Nc9 nc9 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl5, mailboxNullableA0l, 0, 0, (NotificationScope) null, "GetSearchErrorStateInfo", c0188KUm);
                return;
            default:
                int i7 = this.A00;
                4VB.A06(i7);
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                C0188KUm c0188KUm2 = new C0188KUm(this, this.A03, this.A04, i7, 3);
                Nc9 nc10 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl6, mailboxNullableA0l2, 0, 0, (NotificationScope) null, "LoadStatusForQuery", c0188KUm2);
                return;
        }
        MailboxSDKJNI.dispatchVOOOO(i, mailbox, str, obj2, notificationScopeA00);
    }

    public KUO(Object obj, Object obj2, Object obj3, String str, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A02 = obj;
        this.A04 = str;
        this.A03 = obj3;
        this.A01 = obj2;
    }
}
