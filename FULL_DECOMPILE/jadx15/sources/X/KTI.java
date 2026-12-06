package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTI implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ 26A A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ List A07;

    public KTI(37V r1, 26A r2, List list, List list2, List list3, int i, long j, long j2) {
        this.A00 = i;
        this.A03 = r1;
        this.A02 = j;
        this.A01 = j2;
        this.A05 = list;
        this.A06 = list2;
        this.A07 = list3;
        this.A04 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r12 = this.A03;
        KV7 kv7 = new KV7(this, this.A05, this.A06, this.A07, i, this.A02, this.A01);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r12, false, 0, 1, (NotificationScope) null, "TamClientPollUpdate", kv7);
    }
}
