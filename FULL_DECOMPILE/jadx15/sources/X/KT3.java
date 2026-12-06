package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT3 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ 37V A04;
    public final /* synthetic */ 26A A05;
    public final /* synthetic */ Number A06;

    public KT3(37V r1, 26A r2, Number number, int i, long j, long j2, long j3) {
        this.A00 = i;
        this.A04 = r1;
        this.A03 = j;
        this.A02 = j2;
        this.A01 = j3;
        this.A06 = number;
        this.A05 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r3 = this.A04;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        KV1 kv1 = new KV1(this, this.A06, i, this.A03, this.A02, this.A01);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r3, mailboxNullableA0l, 0, 1, (NotificationScope) null, "TamClientP2pPaymentInsertLocalFailedPayment", kv1);
    }
}
