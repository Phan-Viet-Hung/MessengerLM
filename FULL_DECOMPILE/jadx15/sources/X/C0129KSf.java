package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* JADX INFO: renamed from: X.KSf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0129KSf implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ 30y A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ java.util.Map A06;

    public C0129KSf(30y r1, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, String str, List list, java.util.Map map, long j) {
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = j;
        this.A04 = str;
        this.A05 = list;
        this.A06 = map;
        this.A01 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(30y.A00, this.A03, mailbox);
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        long j = this.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, notificationScopeListenForTaskCompletion, "VerifyThreadsActivityStatus", new C0199KUx(this, this.A05, this.A06, this.A04, 3, j));
    }
}
