package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT9 implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    public KT9(Object obj, Object obj2, String str, int i, int i2, int i3, long j, boolean z) {
        this.$t = i3;
        this.A04 = obj2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A05 = str;
        this.A06 = z;
        this.A03 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        if (i != 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "RtcInsertSilencedCall", new KV4(this, this.A05, this.A01, this.A00, 1, this.A02, this.A06));
            return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, Fv3.A0l((Object) null), 0, 1, (NotificationScope) null, "MessengerFTSACTQueryMessagesOfAllThreads", new KV4(this, this.A05, this.A01, this.A00, 0, this.A02, this.A06));
    }
}
