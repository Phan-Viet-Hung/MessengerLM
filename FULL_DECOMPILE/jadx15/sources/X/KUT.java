package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUT implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KUT(37V r1, 95s r2, Number number, String str, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = r1;
        this.A02 = number;
        this.A04 = str;
        this.A01 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        NotificationScope notificationScopeA00;
        Object obj2;
        Object obj3;
        int i;
        Mailbox mailbox2;
        NotificationScope notificationScopeA01;
        Object obj4;
        String str;
        boolean z;
        int i2;
        switch (this.$t) {
            case 0:
                if (!001.A1V(obj)) {
                    0sS.A0L("NewFriendBumpDismissHandler", "expireNewFriendBump returned success=false for thread %s", new Object[]{this.A04});
                } else {
                    JrU jrU = (JrU) this.A03;
                    if (18l.A1Y(19I.A0C(((JmD) 19I.A0F(jrU.A01)).A01), 1FI.A3H)) {
                        K3A k3a = (K3A) 19I.A0F(jrU.A02);
                        1Dh r0 = K3A.A09;
                        if (!19I.A0C(k3a.A04).BA7(K3A.A06, false)) {
                            FbSharedPreferences fbSharedPreferencesA0C = 19I.A0C(k3a.A04);
                            1Dh r2 = K3A.A08;
                            int iBzP = fbSharedPreferencesA0C.BzP(r2, 0);
                            if (iBzP < 8) {
                                18l.A1L(19I.A0C(k3a.A04).edit(), r2, iBzP);
                            }
                        }
                    }
                    String strA01 = 2jc.A01((ThreadSummary) this.A02);
                    19I.A0H(jrU.A00);
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    String str2 = this.A04;
                    long j = this.A00;
                    2Or r3 = 2Or.A08(1Nf.A01(fbUserSession));
                    if (0K2.A00(r3)) {
                        r3.A0F("event", "new_friend_bump_remove");
                        r3.A0F("thread_id", str2);
                        r3.A0E(18j.A00(2238), Long.valueOf(j));
                        r3.A0F("other_recipient_id", strA01);
                        r3.EAs();
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mailbox = (Mailbox) obj;
                int i3 = this.A00;
                String strA0v = 18k.A0v(HqA.A0X(i3), 38);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl, Hrj.A00(mailboxFutureImpl, this, strA0v, i3, 25), sessionedNotificationCenterCallbackManager, strA0v);
                obj2 = this.A02;
                obj3 = this.A04;
                i = 48;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj2, obj3, notificationScopeA00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailbox2 = (Mailbox) obj;
                int i4 = this.A00;
                String strA0v2 = 18k.A0v(HqA.A0X(i4), 5);
                1wx sessionedNotificationCenterCallbackManager2 = mailbox2.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                notificationScopeA01 = 1wx.A00(mailboxFutureImpl2, Hrj.A00(mailboxFutureImpl2, this, strA0v2, i4, 26), sessionedNotificationCenterCallbackManager2, strA0v2);
                obj4 = this.A02;
                str = this.A04;
                z = true;
                i2 = 49;
                MailboxSDKJNI.dispatchVOOOOZ(i2, mailbox2, obj4, str, notificationScopeA01, z);
                break;
            case 3:
                mailbox2 = (Mailbox) obj;
                int i5 = this.A00;
                String strA0v3 = 18k.A0v(HqA.A0X(i5), 39);
                1wx sessionedNotificationCenterCallbackManager3 = mailbox2.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A03;
                notificationScopeA01 = 1wx.A00(mailboxFutureImpl3, Hrj.A00(mailboxFutureImpl3, this, strA0v3, i5, 27), sessionedNotificationCenterCallbackManager3, strA0v3);
                obj4 = this.A02;
                str = this.A04;
                z = true;
                i2 = 50;
                MailboxSDKJNI.dispatchVOOOOZ(i2, mailbox2, obj4, str, notificationScopeA01, z);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                int i6 = this.A00;
                String strA0v4 = 18k.A0v(HqA.A0X(i6), 25);
                1wx sessionedNotificationCenterCallbackManager4 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A03;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl4, Hrj.A00(mailboxFutureImpl4, this, strA0v4, i6, 28), sessionedNotificationCenterCallbackManager4, strA0v4);
                obj2 = this.A02;
                obj3 = this.A04;
                i = 51;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj2, obj3, notificationScopeA00);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                int i7 = this.A00;
                String strA0v5 = 18k.A0v(HqA.A0X(i7), 42);
                1wx sessionedNotificationCenterCallbackManager5 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A03;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl5, Hrj.A00(mailboxFutureImpl5, this, strA0v5, i7, 29), sessionedNotificationCenterCallbackManager5, strA0v5);
                obj2 = this.A02;
                obj3 = this.A04;
                i = 52;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj2, obj3, notificationScopeA00);
                break;
            case 6:
                mailbox = (Mailbox) obj;
                int i8 = this.A00;
                String strA0v6 = 18k.A0v(HqA.A0X(i8), 43);
                1wx sessionedNotificationCenterCallbackManager6 = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A02;
                notificationScopeA00 = 1wx.A00(mailboxFutureImpl6, Hrj.A00(mailboxFutureImpl6, this, strA0v6, i8, 40), sessionedNotificationCenterCallbackManager6, strA0v6);
                obj2 = this.A04;
                obj3 = this.A03;
                i = 72;
                MailboxSDKJNI.dispatchVOOOO(i, mailbox, obj2, obj3, notificationScopeA00);
                break;
            default:
                int i9 = this.A00;
                4VB.A06(i9);
                MailboxFutureImpl mailboxFutureImpl7 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                C0188KUm c0188KUm = new C0188KUm(this, this.A03, this.A04, i9, 4);
                String strA00 = Nc0.A00(304);
                Nc9 nc9 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl7, mailboxNullableA0l, 0, 0, (NotificationScope) null, strA00, c0188KUm);
                break;
        }
    }

    public KUT(Object obj, Object obj2, Object obj3, String str, int i, int i2) {
        this.$t = i2;
        this.A03 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
        this.A04 = str;
        this.A00 = i;
    }
}
