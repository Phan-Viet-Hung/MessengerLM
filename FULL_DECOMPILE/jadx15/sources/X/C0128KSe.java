package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* JADX INFO: renamed from: X.KSe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0128KSe implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 30y A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;

    public C0128KSe(30y r1, MailboxFutureImpl mailboxFutureImpl, Number number, String str, List list, int i, long j) {
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A06 = list;
        this.A04 = number;
        this.A05 = str;
        this.A02 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        int i = this.A00;
        long j = this.A01;
        KV5 kv5 = new KV5(this, this.A04, this.A06, this.A05, i, 0, j);
        Nc9 nc9 = 30y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, (NotificationScope) null, "SendBulkCommunityChannelInvitation", kv5);
    }
}
