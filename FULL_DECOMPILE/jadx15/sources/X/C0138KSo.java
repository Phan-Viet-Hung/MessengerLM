package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: renamed from: X.KSo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0138KSo implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C0138KSo(Object obj, Object obj2, Object obj3, String str, int i, int i2, int i3) {
        this.$t = i3;
        this.A01 = i;
        this.A03 = obj;
        this.A00 = i2;
        this.A05 = str;
        this.A04 = obj3;
        this.A02 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                int i = this.A01;
                String strA0v = 18k.A0v(HqA.A0X(i), 21);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                MailboxSDKJNI.dispatchVIOOOO(97, this.A00, mailbox, this.A05, this.A04, 1wx.A00(mailboxFutureImpl, new Fw0(mailboxFutureImpl, this, strA0v, i, 0), sessionedNotificationCenterCallbackManager, strA0v));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int i2 = this.A00;
                4VB.A06(i2);
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                int i3 = this.A01;
                C0198KUw c0198KUw = new C0198KUw(this, (Number) this.A04, this.A05, i2, i3, 0);
                Nc9 nc9 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "MessageSearchQueryStatus", c0198KUw);
                break;
            default:
                int i4 = this.A00;
                4VB.A06(i4);
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                int i5 = this.A01;
                C0198KUw c0198KUw2 = new C0198KUw(this, (Number) this.A04, this.A05, i4, i5, 1);
                Nc9 nc10 = 9Iu.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, mailboxNullableA0l2, 0, 0, (NotificationScope) null, "MessageSearchResults", c0198KUw2);
                break;
        }
    }
}
