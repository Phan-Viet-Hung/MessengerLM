package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS7 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 30y A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ MailboxFutureImpl A05;

    public KS7(30y r1, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, int i, int i2, long j) {
        this.A05 = mailboxFutureImpl;
        this.A04 = mailboxFutureImpl2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A04, false, 0, 1, MailboxFeature.listenForTaskCompletion(30y.A00, this.A05, mailbox), "AcceptOrDeclineThreadRoleInvite", new KVQ(this, this.A01, this.A00, 0, this.A02));
    }
}
