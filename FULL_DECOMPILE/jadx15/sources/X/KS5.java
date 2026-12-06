package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS5 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ B56 A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KS5(B56 b56, MailboxFutureImpl mailboxFutureImpl, String str, String str2, int i, long j) {
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = b56;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, false, 0, 1, (NotificationScope) null, "UpdateAttachmentInterventionType", new C0200KUy(this, this.A05, this.A04, this.A00, 0, this.A01));
    }
}
