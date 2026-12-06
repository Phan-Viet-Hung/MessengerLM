package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTM implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 30y A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public KTM(30y r1, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, Number number, Number number2, String str, String str2, long j, long j2) {
        this.A04 = mailboxFutureImpl;
        this.A03 = mailboxFutureImpl2;
        this.A00 = j;
        this.A01 = j2;
        this.A08 = str;
        this.A06 = number;
        this.A05 = number2;
        this.A07 = str2;
        this.A02 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(30y.A00, this.A04, mailbox);
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        long j = this.A00;
        long j2 = this.A01;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, notificationScopeListenForTaskCompletion, "UpdateCommunityMemberContextualProfile", new KVB(this, this.A06, this.A05, this.A08, this.A07, 0, j, j2));
    }
}
