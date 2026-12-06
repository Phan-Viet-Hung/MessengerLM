package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTG implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 9Iu A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public KTG(37V r1, 9Iu r2, Number number, String str, String str2, String str3, int i, int i2) {
        this.A00 = i;
        this.A02 = r1;
        this.A01 = i2;
        this.A07 = str;
        this.A04 = number;
        this.A06 = str2;
        this.A05 = str3;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r10 = this.A02;
        int i2 = this.A01;
        KV6 kv6 = new KV6(this, this.A04, this.A07, this.A06, this.A05, i, i2);
        Nc9 nc9 = 9Iu.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r10, false, 0, 1, (NotificationScope) null, "IssueMessageSearchQuery", kv6);
    }
}
