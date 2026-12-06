package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0144KSu implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C0144KSu(int i, int i2, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i2;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A00 = i;
        this.A01 = j;
        this.A05 = obj4;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NotificationScope notificationScopeA0Z;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        MailboxNullable mailboxNullableA0l;
        HMp hu0;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                mailboxNullableA0l = false;
                hu0 = new Hu0(this.A00, 0, this.A01, this, this.A05);
                str = "CancelThreadRoleInvite";
                i2 = 1;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                mailboxNullableA0l = false;
                i2 = 1;
                hu0 = new Hu0(this.A00, 1, this.A01, this, this.A05);
                str = "RemoveThreadRole";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                mailboxNullableA0l = false;
                hu0 = new HMp(this.A00, 0, this.A01, this, this.A05, this.A03);
                notificationScopeA0Z = null;
                str = "SendBulkCommunityInvitation";
                i2 = 1;
                Nc9 nc9 = 30y.A00;
                break;
            case 3:
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                mailboxNullableA0l = false;
                hu0 = new Hu0(this.A00, 2, this.A01, this, this.A05);
                str = "SendThreadRoleInvite";
                i2 = 1;
                break;
            default:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                notificationScopeA0Z = null;
                mailboxNullableA0l = Fv3.A0l((Object) null);
                hu0 = new HMp(this.A00, 2, this.A01, this, this.A05, this.A04);
                str = "GetThreadUnreadMessages";
                i = 0;
                i2 = 0;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0l, i, i2, notificationScopeA0Z, str, hu0);
    }
}
