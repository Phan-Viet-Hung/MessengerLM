package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0136KSm implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ J6K A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C0136KSm(MailboxFutureImpl mailboxFutureImpl, J6K j6k, String str, String str2, String str3, long j, long j2) {
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A01 = j2;
        this.A05 = str;
        this.A04 = str2;
        this.A06 = str3;
        this.A03 = j6k;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        MailboxNullable mailboxNullable = new MailboxNullable((Object) null);
        long j = this.A00;
        long j2 = this.A01;
        KV3 kv3 = new KV3(this, this.A06, this.A05, this.A04, 1, j2, j);
        Nc9 nc9 = J6K.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullable, 0, 0, (NotificationScope) null, "OpenPhoneMessageSourceStatus", kv3);
    }
}
