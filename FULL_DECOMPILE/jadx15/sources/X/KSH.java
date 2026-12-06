package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.tam.mca.MailboxTamJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSH implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public KSH(int i, int i2, long j, Object obj, Object obj2, Object obj3) {
        this.$t = i2;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A00 = i;
        this.A01 = j;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        Hu0 hqu;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                notificationScopeA0Z = HqA.A0Z(Tur.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                hqu = new Hqu(this, this.A00, 10, this.A01);
                str = "IssueThreadFetch";
                i2 = 1;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                int i3 = this.A00;
                4VB.A06(i3);
                String strA0v = 18k.A0v(26A.A00, 23);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                MailboxTamJNI.dispatchVJOOO(0, this.A01, mailbox, this.A04, 1wx.A00(mailboxFutureImpl2, new HMy(i3, 4, mailboxFutureImpl2, this), sessionedNotificationCenterCallbackManager, strA0v));
                return;
            default:
                int i4 = this.A00;
                4VB.A06(i4);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                hqu = new Hu0(i4, 9, this.A01, this, this.A03);
                notificationScopeA0Z = null;
                str = "TamClientThreadUpdateEphemeralMediaStatus";
                i2 = 1;
                Nc9 nc9 = 26A.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScopeA0Z, str, hqu);
    }
}
