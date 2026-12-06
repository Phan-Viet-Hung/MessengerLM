package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSE implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ 269 A04;
    public final /* synthetic */ boolean A05;

    public KSE(37V r1, 269 r2, int i, long j, long j2, boolean z) {
        this.A00 = i;
        this.A03 = r1;
        this.A02 = j;
        this.A01 = j2;
        this.A05 = z;
        this.A04 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r2 = this.A03;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0182KUg c0182KUg = new C0182KUg(this, i, this.A02, this.A01, this.A05);
        Nc9 nc9 = 269.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "MdcoreMessageListRangeServerState", c0182KUg);
    }
}
