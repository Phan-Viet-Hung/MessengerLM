package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS4 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ 26A A04;

    public KS4(37V r1, 26A r2, int i, long j, long j2) {
        this.A00 = i;
        this.A03 = r1;
        this.A02 = j;
        this.A01 = j2;
        this.A04 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r2 = this.A03;
        Hrk hrk = new Hrk(this, i, 10, this.A01, this.A02);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, false, 0, 1, (NotificationScope) null, "TamClientMessageRangeLoadMoreAfter", hrk);
    }
}
