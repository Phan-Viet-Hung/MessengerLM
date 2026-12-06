package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KT4 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 26A A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;

    public KT4(37V r1, 26A r2, Number number, Number number2, String str, int i, long j) {
        this.A00 = i;
        this.A02 = r1;
        this.A01 = j;
        this.A06 = str;
        this.A05 = number;
        this.A04 = number2;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r11 = this.A02;
        long j = this.A01;
        KV5 kv5 = new KV5(this, this.A05, this.A04, this.A06, i, 1, j);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r11, false, 0, 1, (NotificationScope) null, "TamClientReactionSetOptimistic", kv5);
    }
}
