package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0116KRs implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 269 A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;

    public C0116KRs(37V r1, 269 r2, Number number, String str, int i) {
        this.A00 = i;
        this.A01 = r1;
        this.A03 = number;
        this.A04 = str;
        this.A02 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r2 = this.A01;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0188KUm c0188KUm = new C0188KUm(this, this.A03, this.A04, i, 1);
        Nc9 nc9 = 269.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "MessageSendErrorsForMessage", c0188KUm);
    }
}
