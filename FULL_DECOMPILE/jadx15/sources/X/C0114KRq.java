package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* JADX INFO: renamed from: X.KRq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0114KRq implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 30y A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ MailboxFutureImpl A04;

    public C0114KRq(30y r1, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, long j, long j2) {
        this.A04 = mailboxFutureImpl;
        this.A03 = mailboxFutureImpl2;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A03, false, 0, 1, MailboxFeature.listenForTaskCompletion(30y.A00, this.A04, mailbox), "FetchCommunityJoinInfo", new KVU(this.A00, 6, this.A01, this));
    }
}
