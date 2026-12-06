package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTR implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ 30y A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public KTR(30y r1, MailboxFutureImpl mailboxFutureImpl, int i, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A03 = j;
        this.A02 = j2;
        this.A01 = j3;
        this.A09 = z;
        this.A06 = z2;
        this.A08 = z3;
        this.A07 = z4;
        this.A04 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A05;
        KVC kvc = new KVC(this, this.A00, this.A03, this.A02, this.A01, this.A09, this.A06, this.A08, this.A07);
        Nc9 nc9 = 30y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "BlockOrUnblockFromCommunity", kvc);
    }
}
