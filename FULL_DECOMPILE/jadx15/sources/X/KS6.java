package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS6 implements MailboxCallback {
    public final /* synthetic */ 30y A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KS6(30y r1, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, String str4) {
        this.A01 = mailboxFutureImpl;
        this.A03 = str;
        this.A05 = str2;
        this.A02 = str3;
        this.A04 = str4;
        this.A00 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0178KUc c0178KUc = new C0178KUc(this, this.A03, this.A05, this.A02, this.A04);
        Nc9 nc9 = 30y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0l, 0, 1, (NotificationScope) null, "OptimisticEditMessage", c0178KUc);
    }
}
