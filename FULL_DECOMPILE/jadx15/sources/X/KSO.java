package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSO implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KSO(Object obj, Object obj2, String str, int i, long j, long j2) {
        this.$t = i;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
        this.A04 = str;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        int i2;
        KVT kvt;
        NotificationScope notificationScope;
        String str;
        switch (this.$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA0v = 18k.A0v(1nq.A00, 13);
                MailboxAdvancedCryptoTransportJNI.dispatchVJJOOO(27, this.A00, this.A01, accountSession, Hrn.A00((MailboxFutureImpl) this.A03, accountSession.getSessionedNotificationCenterCallbackManager(), this, strA0v, 6), this.A04);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                i2 = 1;
                kvt = new KVT(this, this.A04, 1, this.A01, this.A00);
                notificationScope = null;
                str = "UpdateCommunityChannelCategoryName";
                Nc9 nc9 = 30y.A00;
                break;
            default:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                z = false;
                kvt = new KVT(this, this.A04, 4, this.A00, this.A01);
                notificationScope = null;
                str = "ReplyToPromptResponse";
                i2 = 1;
                Nc9 nc10 = J6M.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, kvt);
    }
}
