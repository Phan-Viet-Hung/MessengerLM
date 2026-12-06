package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT5 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ J6I A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public KT5(J6I j6i, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, String str, String str2, String str3, String str4, int i) {
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = i;
        this.A06 = str;
        this.A04 = str2;
        this.A07 = str3;
        this.A05 = str4;
        this.A01 = j6i;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(J6I.A00, this.A03, mailbox);
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A02, false, 0, 1, notificationScopeListenForTaskCompletion, "OptimisticJoinThreadViaInviteLink", new C0193KUr(this, this.A06, this.A04, this.A07, this.A05, this.A00));
    }
}
