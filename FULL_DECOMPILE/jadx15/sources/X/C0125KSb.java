package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.KSb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0125KSb implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ 37V A04;
    public final /* synthetic */ 26A A05;

    @NeverInline
    public C0125KSb(37V r1, 26A r2, int i, int i2, int i3, long j) {
        this.A02 = i;
        this.A04 = r1;
        this.A00 = i2;
        this.A01 = i3;
        this.A03 = j;
        this.A05 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A02;
        4VB.A06(i);
        37V r2 = this.A04;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0197KUv c0197KUv = new C0197KUv(this, this.A01, i, this.A00, 1, this.A03);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, mailboxNullableA0l, 0, 1, (NotificationScope) null, "TamClientDisappearingMessageUpgradeInsertAdminMessage", c0197KUv);
    }
}
