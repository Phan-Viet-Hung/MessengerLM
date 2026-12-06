package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTH implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ 26A A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public KTH(37V r1, 26A r2, Number number, String str, String str2, int i, long j, long j2) {
        this.A00 = i;
        this.A03 = r1;
        this.A02 = j;
        this.A01 = j2;
        this.A06 = str;
        this.A05 = number;
        this.A07 = str2;
        this.A04 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r13 = this.A03;
        long j = this.A02;
        long j2 = this.A01;
        KVA kva = new KVA(this, this.A05, this.A06, this.A07, i, 0, j, j2);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r13, false, 0, 1, (NotificationScope) null, "TamClientMessageEditOptimistic", kva);
    }
}
