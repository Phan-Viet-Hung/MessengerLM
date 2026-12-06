package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0133KSj implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ 37V A04;
    public final /* synthetic */ 269 A05;
    public final /* synthetic */ boolean A06;

    public C0133KSj(37V r1, 269 r2, int i, int i2, long j, long j2, boolean z) {
        this.A00 = i;
        this.A04 = r1;
        this.A01 = i2;
        this.A03 = j;
        this.A02 = j2;
        this.A06 = z;
        this.A05 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r2 = this.A04;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0194KUs c0194KUs = new C0194KUs(this, i, this.A01, this.A03, this.A02, this.A06);
        Nc9 nc9 = 269.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "MdcoreMessageListPage", c0194KUs);
    }
}
