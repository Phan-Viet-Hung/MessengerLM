package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS9 implements MailboxCallback {
    public final /* synthetic */ QvY A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public KS9(QvY qvY, MailboxFutureImpl mailboxFutureImpl, String str, boolean z, boolean z2, boolean z3) {
        this.A01 = mailboxFutureImpl;
        this.A02 = str;
        this.A05 = z;
        this.A04 = z2;
        this.A03 = z3;
        this.A00 = qvY;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, new JnY(), 0, 1, (NotificationScope) null, "FetchContentReminderParamsForMessageOtid", new C0180KUe(this, this.A02, this.A05, this.A04, this.A03));
    }
}
