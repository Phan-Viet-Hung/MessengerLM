package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0113KRp implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 26A A02;
    public final /* synthetic */ boolean A03;

    public C0113KRp(37V r1, 26A r2, int i, boolean z) {
        this.A00 = i;
        this.A01 = r1;
        this.A03 = z;
        this.A02 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r3 = this.A01;
        KUX kux = new KUX(this, i, this.A03);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r3, false, 0, 1, (NotificationScope) null, "TamTransportScheduleEphemeralMessageErrorLoggingTaskIfNeeded", kux);
    }
}
