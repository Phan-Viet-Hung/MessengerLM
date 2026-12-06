package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0124KSa implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ 26A A04;
    public final /* synthetic */ String A05;

    public C0124KSa(37V r1, 26A r2, String str, int i, int i2, long j) {
        this.A01 = i;
        this.A03 = r1;
        this.A00 = i2;
        this.A02 = j;
        this.A05 = str;
        this.A04 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A01;
        4VB.A06(i);
        37V r2 = this.A03;
        C0190KUo c0190KUo = new C0190KUo(this, this.A05, i, this.A00, this.A02);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, false, 0, 1, (NotificationScope) null, "TamTransportAttachmentUpdatePath", c0190KUo);
    }
}
