package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0130KSg implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ J61 A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public C0130KSg(J61 j61, MailboxFutureImpl mailboxFutureImpl, Number number, int i, long j, boolean z, boolean z2) {
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A04 = number;
        this.A05 = z;
        this.A06 = z2;
        this.A02 = j61;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, Fv3.A0l((Object) null), 0, 0, (NotificationScope) null, "FacebookShareWithYou", new C0192KUq(this, this.A04, this.A00, this.A01, this.A05, this.A06));
    }
}
