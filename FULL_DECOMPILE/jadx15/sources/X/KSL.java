package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSL implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public KSL(Object obj, Object obj2, String str, String str2, int i, int i2) {
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A04 = str;
        this.A03 = str2;
        this.A01 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        KVP kvp;
        NotificationScope notificationScope;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                kvp = new KVP(this, this.A04, this.A03, this.A00, 0);
                notificationScope = null;
                str = "MediaReceiverFetchTransportInsertStatus";
                i2 = 1;
                Nc9 nc9 = SoH.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, kvp);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                i2 = 1;
                kvp = new KVP(this, this.A04, this.A03, this.A00, 1);
                notificationScope = null;
                str = "MediaReceiverFetchTransportUpdateStatus";
                Nc9 nc10 = SoH.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, kvp);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                kvp = new KVP(this, this.A04, this.A03, this.A00, 3);
                notificationScope = null;
                str = "IssueBCFRealTimeRankingRequest";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, kvp);
                break;
            default:
                int i3 = this.A00;
                String strA0v = 18k.A0v(HqA.A0X(i3), 20);
                1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                MailboxSDKJNI.dispatchVOOOO(95, mailbox, this.A04, this.A03, 1wx.A00(mailboxFutureImpl2, Hrj.A00(mailboxFutureImpl2, this, strA0v, i3, 5), sessionedNotificationCenterCallbackManager, strA0v));
                break;
        }
    }
}
