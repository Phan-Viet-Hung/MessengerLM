package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0131KSh implements MailboxCallback {
    public final /* synthetic */ J6I A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;

    public C0131KSh(J6I j6i, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, Boolean bool, Number number, Number number2, String str) {
        this.A02 = mailboxFutureImpl;
        this.A01 = mailboxFutureImpl2;
        this.A06 = str;
        this.A05 = number;
        this.A04 = number2;
        this.A03 = bool;
        this.A00 = j6i;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(J6I.A00, this.A02, mailbox);
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        String str = this.A06;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, notificationScopeListenForTaskCompletion, "OptimisticFetchPendingGroupInvite", new C0181KUf(this, this.A03, this.A05, this.A04, str));
    }
}
