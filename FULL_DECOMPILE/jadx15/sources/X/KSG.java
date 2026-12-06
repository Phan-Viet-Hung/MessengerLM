package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSG implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    @NeverInline
    public KSG(int i, int i2, long j, Object obj, Object obj2, boolean z) {
        this.$t = i2;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = j;
        this.A04 = z;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        if (this.$t == 0) {
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
            C0185KUj c0185KUj = new C0185KUj(this, this.A00, 0, this.A01, this.A04);
            Nc9 nc9 = 30y.A00;
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l, 0, 0, (NotificationScope) null, "GetCommunityMembersRange", c0185KUj);
            return;
        }
        int i = this.A00;
        4VB.A06(i);
        MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
        C0185KUj c0185KUj2 = new C0185KUj(this, i, 3, this.A01, this.A04);
        Nc9 nc10 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, false, 0, 1, (NotificationScope) null, "TamClientThreadBannerEnsureHiddenContactBannerForCanonicalThread", c0185KUj2);
    }
}
