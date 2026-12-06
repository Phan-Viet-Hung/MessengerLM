package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0126KSc implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 26A A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public C0126KSc(37V r1, 26A r2, String str, int i, long j, boolean z) {
        this.A00 = i;
        this.A02 = r1;
        this.A01 = j;
        this.A04 = str;
        this.A05 = z;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r2 = this.A02;
        C0191KUp c0191KUp = new C0191KUp(this, this.A04, i, this.A01, this.A05);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, false, 0, 1, (NotificationScope) null, "TamClientThreadScreenshotNotification", c0191KUp);
    }
}
