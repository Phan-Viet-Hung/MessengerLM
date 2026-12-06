package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSD implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 269 A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KSD(37V r1, 269 r2, String str, String str2, int i, int i2) {
        this.A01 = i;
        this.A02 = r1;
        this.A00 = i2;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A01;
        4VB.A06(i);
        37V r4 = this.A02;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        int i2 = this.A00;
        KVP kvp = new KVP(this, this.A05, this.A04, i);
        Nc9 nc9 = 269.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r4, mailboxNullableA0l, 0, i2, (NotificationScope) null, "OrcaAttachmentLookup", kvp);
    }
}
