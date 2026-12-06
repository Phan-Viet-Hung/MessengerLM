package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTT implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 7CJ A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public KTT(7CJ r1, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, String str, int i, int i2, long j, boolean z, boolean z2) {
        this.A04 = mailboxFutureImpl;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A07 = str;
        this.A05 = number;
        this.A06 = number2;
        this.A08 = z;
        this.A09 = z2;
        this.A03 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A04;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        int i = this.A01;
        int i2 = this.A00;
        long j = this.A02;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0l, 0, 1, (NotificationScope) null, "MessengerFTSACTQueryMessages", new KVD(this, this.A05, this.A06, this.A07, i, i2, j, this.A08, this.A09));
    }
}
