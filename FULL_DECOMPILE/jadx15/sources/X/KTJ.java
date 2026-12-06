package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTJ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ J6A A04;
    public final /* synthetic */ Object A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public KTJ(MailboxFutureImpl mailboxFutureImpl, J6A j6a, Object obj, String str, String str2, int i, long j, long j2) {
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A06 = str;
        this.A05 = obj;
        this.A07 = str2;
        this.A04 = j6a;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        int i = this.A00;
        long j = this.A02;
        long j2 = this.A01;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0l, 0, 1, (NotificationScope) null, "TamSendImpersonationReportShim", new KVA(this, this.A05, this.A06, this.A07, i, 1, j, j2));
    }
}
