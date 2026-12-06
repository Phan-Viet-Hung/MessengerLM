package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT2 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ 37V A05;
    public final /* synthetic */ 26A A06;

    public KT2(37V r1, 26A r2, int i, int i2, long j, long j2, long j3) {
        this.A01 = i;
        this.A05 = r1;
        this.A00 = i2;
        this.A04 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A06 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A01;
        4VB.A06(i);
        37V r3 = this.A05;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        KV0 kv0 = new KV0(this, i, this.A00, this.A04, this.A03, this.A02);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r3, mailboxNullableA0l, 0, 0, (NotificationScope) null, "TamClientAttachmentGetCountInRange", kv0);
    }
}
