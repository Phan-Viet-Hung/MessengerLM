package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0141KSr implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final Object A04;
    public final Object A05;

    public C0141KSr(Object obj, Object obj2, int i, int i2, int i3, long j, long j2) {
        this.$t = i3;
        this.A05 = obj2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = j2;
        this.A04 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C0196KUu c0196KUu;
        NotificationScope notificationScope;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t != 0) {
            int i3 = this.A01;
            4VB.A06(i3);
            mailboxFutureImpl = (MailboxFutureImpl) this.A05;
            i = 0;
            z = false;
            i2 = 1;
            c0196KUu = new C0196KUu(this, i3, this.A00, 1, this.A03, this.A02);
            notificationScope = null;
            str = "AddRowToMarketplaceRecentSearch";
            Nc9 nc9 = 9Iu.A00;
        } else {
            mailboxFutureImpl = (MailboxFutureImpl) this.A05;
            i = 0;
            z = false;
            c0196KUu = new C0196KUu(this, this.A01, this.A00, 0, this.A02, this.A03);
            notificationScope = null;
            str = "OptimisticUpdateEventRSVP";
            i2 = 1;
            Nc9 nc10 = 30y.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, c0196KUu);
    }
}
