package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTK implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ J6A A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Object A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public KTK(MailboxFutureImpl mailboxFutureImpl, J6A j6a, Number number, Object obj, String str, String str2, long j, long j2) {
        this.A02 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = str;
        this.A04 = number;
        this.A05 = obj;
        this.A07 = str2;
        this.A03 = j6a;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        long j = this.A01;
        long j2 = this.A00;
        String str = this.A06;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0l, 0, 1, (NotificationScope) null, "TamSendReportShim", new KVB(this, this.A05, this.A04, str, this.A07, 1, j, j2));
    }
}
