package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSK implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public KSK(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i2;
        this.A03 = obj;
        this.A02 = obj2;
        this.A00 = i;
        this.A04 = obj4;
        this.A01 = obj3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        NotificationScope notificationScopeA0Z;
        Boolean boolA0l;
        MailboxFeature.DbConnectionResolutionCallback c0186KUk;
        String str;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t != 0) {
            notificationScopeA0Z = HqA.A0Z(Tuu.A00, mailbox, this.A03);
            mailboxFutureImpl = (MailboxFutureImpl) this.A02;
            i = 0;
            boolA0l = false;
            c0186KUk = new KVN(this.A00, 6, this, this.A04);
            str = "RichStatusOptimisticallyUpdateCustomAudience";
            i2 = 1;
        } else {
            int i3 = this.A00;
            4VB.A06(i3);
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            notificationScopeA0Z = null;
            boolA0l = Fv3.A0l((Object) null);
            c0186KUk = new C0186KUk(i3, 2, this, this.A04, this.A02);
            str = "OrcaGroupThreadNameLookup";
            i = 0;
            Nc9 nc9 = 269.A00;
            i2 = 0;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i, i2, notificationScopeA0Z, str, c0186KUk);
    }
}
