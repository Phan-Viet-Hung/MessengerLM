package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSI implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public KSI(int i, int i2, int i3, long j, Object obj, Object obj2) {
        this.$t = i3;
        this.A04 = obj2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        int i2;
        KVQ kvq;
        NotificationScope notificationScope;
        String str;
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t != 0) {
            int i3 = this.A01;
            4VB.A06(i3);
            mailboxFutureImpl = (MailboxFutureImpl) this.A04;
            i = 0;
            z = false;
            kvq = new KVQ(this, i3, this.A00, 2, this.A02);
            notificationScope = null;
            str = "UpdatePymkFriendStatus";
            i2 = 1;
            Nc9 nc9 = 9Iu.A00;
        } else {
            mailboxFutureImpl = (MailboxFutureImpl) this.A04;
            i = 0;
            z = false;
            i2 = 1;
            kvq = new KVQ(this, this.A01, this.A00, 1, this.A02);
            notificationScope = null;
            str = "ReportCoPresence";
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, kvq);
    }
}
