package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTA implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public KTA(37V r1, 95s r2, Number number, String str, String str2, String str3, int i, int i2) {
        this.$t = i2;
        this.A00 = i;
        if (i2 != 0) {
            this.A02 = r1;
            this.A06 = str;
            this.A04 = str2;
            this.A03 = number;
        } else {
            this.A03 = r1;
            this.A06 = str;
            this.A04 = str2;
            this.A02 = number;
        }
        this.A05 = str3;
        this.A01 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        String strA00;
        String str;
        String str2;
        Object objA00;
        Object obj2;
        int i;
        int i2 = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        int i3 = this.A00;
        Nc9 nc9A0X = HqA.A0X(i3);
        if (i2 != 0) {
            String strA0v = 18k.A0v(nc9A0X, 43);
            1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
            objA00 = 1wx.A00(mailboxFutureImpl, Hrj.A00(mailboxFutureImpl, this, strA0v, i3, 39), sessionedNotificationCenterCallbackManager, strA0v);
            str = this.A06;
            str2 = this.A04;
            obj2 = this.A03;
            strA00 = this.A05;
            i = 71;
        } else {
            String strA0v2 = 18k.A0v(nc9A0X, 45);
            1wx sessionedNotificationCenterCallbackManager2 = mailbox.getSessionedNotificationCenterCallbackManager();
            MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
            strA00 = 1wx.A00(mailboxFutureImpl2, Hrj.A00(mailboxFutureImpl2, this, strA0v2, i3, 10), sessionedNotificationCenterCallbackManager2, strA0v2);
            str = this.A06;
            str2 = this.A04;
            objA00 = this.A02;
            obj2 = this.A05;
            i = 106;
        }
        MailboxSDKJNI.dispatchVOOOOOO(i, mailbox, str, str2, objA00, obj2, strA00);
    }
}
