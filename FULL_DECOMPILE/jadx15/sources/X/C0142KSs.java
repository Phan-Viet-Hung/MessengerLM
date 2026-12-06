package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0142KSs implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C0142KSs(int i, int i2, long j, long j2, Object obj, Object obj2, Object obj3) {
        this.$t = i2;
        this.A05 = obj2;
        this.A04 = obj3;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A03 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        NotificationScope notificationScopeA0Z;
        Boolean boolA0l;
        Hrk c0177KUb;
        String str;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t != 0) {
            notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A05);
            mailboxFutureImpl = (MailboxFutureImpl) this.A04;
            i = 0;
            boolA0l = false;
            i2 = 1;
            c0177KUb = new Hrk(this, this.A00, 1, this.A01, this.A02);
            str = "IssueDirectInvitesGroupThreadResultsFetch";
        } else {
            mailboxFutureImpl = (MailboxFutureImpl) this.A04;
            notificationScopeA0Z = null;
            boolA0l = Fv3.A0l((Object) null);
            c0177KUb = new C0177KUb(this, (Number) this.A05, this.A00, this.A01, this.A02);
            str = "IssueCommunityAdminModerationActionsFetch";
            i = 0;
            i2 = 1;
            Nc9 nc9 = 30y.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i, i2, notificationScopeA0Z, str, c0177KUb);
    }
}
