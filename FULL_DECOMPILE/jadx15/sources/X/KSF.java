package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSF implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public KSF(37V r1, 26A r2, int i, int i2, int i3, long j) {
        this.$t = i3;
        this.A01 = i;
        this.A04 = r1;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        KVQ kvq;
        NotificationScope notificationScope;
        String str;
        int i = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        int i2 = this.A01;
        4VB.A06(i2);
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        int i3 = this.A00;
        long j = this.A02;
        switch (i) {
            case 0:
                kvq = new KVQ(this, i2, i3, 3, j);
                notificationScope = null;
                str = "TamClientAttachmentRangeLoadMoreBefore";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                kvq = new KVQ(this, i2, i3, 6, j);
                notificationScope = null;
                str = "TamTransportAttachmentUpdateInterventionType";
                break;
            default:
                kvq = new KVQ(this, i2, i3, 7, j);
                notificationScope = null;
                str = "TamClientXmaDataclassUpdateRFXmaDataclassWithDefaultFirstPartyFallback";
                break;
        }
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, 1, notificationScope, str, kvq);
    }
}
