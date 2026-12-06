package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KST implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    public KST(int i, int i2, long j, Object obj, Object obj2, boolean z) {
        this.$t = i2;
        this.A00 = i;
        this.A03 = obj;
        this.A01 = j;
        this.A04 = z;
        this.A02 = obj2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        C0185KUj c0185KUj;
        NotificationScope notificationScope;
        String str;
        int i2 = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        int i3 = this.A00;
        4VB.A06(i3);
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        long j = this.A01;
        boolean z = this.A04;
        if (i2 != 0) {
            c0185KUj = new C0185KUj(this, i3, 2, j, z);
            notificationScope = null;
            str = "TamClientThreadSetEnableDeviceBackup";
            i = 1;
            Nc9 nc9 = 26A.A00;
        } else {
            i = 1;
            c0185KUj = new C0185KUj(this, i3, 1, j, z);
            notificationScope = null;
            str = "RemoveRowsFromMarketplaceRecentSearch";
            Nc9 nc10 = 9Iu.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, i, notificationScope, str, c0185KUj);
    }
}
