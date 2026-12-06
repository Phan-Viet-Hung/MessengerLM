package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUR implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public KUR(37V r2, 95s r3, int i, int i2, long j) {
        this.$t = 0;
        this.A01 = i;
        this.A04 = r2;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        KVQ kvq;
        NotificationScope notificationScope;
        String str;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                int i2 = this.A01;
                String strA0v = 18k.A0v(HqA.A0X(i2), 16);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A04;
                MailboxSDKJNI.dispatchVIJOO(31, this.A00, this.A02, mailbox, 1wx.A00(mailboxFutureImpl2, new HMy(i2, 2, mailboxFutureImpl2, this), sessionedNotificationCenterCallbackManager, strA0v));
                return;
            case TonePalette.NEUTRAL /* 1 */:
                int i3 = this.A01;
                4VB.A06(i3);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                kvq = new KVQ(this, i3, this.A00, 4, this.A02);
                notificationScope = null;
                str = "TamClientParticipantUpdateAdminStatus";
                break;
            default:
                int i4 = this.A01;
                4VB.A06(i4);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                kvq = new KVQ(this, i4, this.A00, 5, this.A02);
                notificationScope = null;
                str = "TamClientThreadUpdateGroupMemberAddMode";
                break;
        }
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, notificationScope, str, kvq);
    }

    public KUR(37V r1, 26A r2, int i, int i2, int i3, long j) {
        this.$t = i3;
        this.A01 = i;
        this.A04 = r1;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = r2;
    }
}
