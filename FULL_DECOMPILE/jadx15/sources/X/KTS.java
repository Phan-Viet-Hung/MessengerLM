package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTS implements MailboxCallback {
    public final /* synthetic */ 30y A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public KTS(30y r1, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, Boolean bool, Number number, Number number2, Number number3, String str, String str2, String str3) {
        this.A02 = mailboxFutureImpl;
        this.A01 = mailboxFutureImpl2;
        this.A04 = number;
        this.A06 = number2;
        this.A05 = number3;
        this.A07 = str;
        this.A03 = bool;
        this.A09 = str2;
        this.A08 = str3;
        this.A00 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(30y.A00, this.A02, mailbox);
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A01, false, 0, 1, notificationScopeListenForTaskCompletion, "JoinCommunityOrThread", new KV8(this, this.A03, this.A04, this.A06, this.A05, this.A07, this.A09, this.A08));
    }
}
