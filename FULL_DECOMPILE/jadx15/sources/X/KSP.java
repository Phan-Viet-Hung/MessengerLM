package X;

import com.facebook.mplwaisyncmonitor.mca.MailboxMPLWaiSyncMonitorJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSP implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KSP(Object obj, Object obj2, String str, int i, int i2, int i3) {
        this.$t = i3;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = str;
        this.A03 = obj2;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.$t == 0) {
            MailboxMPLWaiSyncMonitorJNI.dispatchVIIOOZ(0, this.A00, this.A01, obj, this.A04, false);
            HqB.A1X(this.A03);
            return;
        }
        int i = this.A01;
        4VB.A06(i);
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        int i2 = this.A00;
        KUZ kuz = new KUZ(this, this.A04, i, 1);
        Nc9 nc9 = 269.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0l, 0, i2, (NotificationScope) null, "OrcaReplyAttachmentLookup", kuz);
    }
}
