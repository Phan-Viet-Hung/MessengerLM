package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSN implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public KSN(int i, int i2, long j, Object obj, Object obj2, Object obj3) {
        this.$t = i2;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A00 = i;
        this.A01 = j;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Boolean boolA0l;
        Hu0 hu0;
        NotificationScope notificationScopeA0Z;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                notificationScopeA0Z = HqA.A0Z(30y.A00, mailbox, this.A04);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                boolA0l = false;
                hu0 = new Hqu(this, this.A00, 4, this.A01);
                str = "UpdateMemberRequestApprovalSetting";
                i2 = 1;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                notificationScopeA0Z = null;
                boolA0l = Fv3.A0l((Object) null);
                hu0 = new Hu0(this.A00, 5, this.A01, this, this.A04);
                str = "TempMessageAttachmentListInterventionsForMediaIds";
                i = 0;
                i2 = 0;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                boolA0l = false;
                hu0 = new Hu0(this.A00, 6, this.A01, this, this.A04);
                notificationScopeA0Z = null;
                str = "VerifyReachabilityBannerEligible";
                i2 = 1;
                break;
            case 3:
                int i3 = this.A00;
                4VB.A06(i3);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                boolA0l = false;
                hu0 = new Hu0(i3, 7, this.A01, this, this.A04);
                notificationScopeA0Z = null;
                str = "TamClientRequestParticipantsAdd";
                i2 = 1;
                Nc9 nc9 = 26A.A00;
                break;
            default:
                int i4 = this.A00;
                4VB.A06(i4);
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                i = 0;
                boolA0l = false;
                hu0 = new Hu0(i4, 8, this.A01, this, this.A04);
                notificationScopeA0Z = null;
                str = "TamClientRequestParticipantsRemove";
                i2 = 1;
                Nc9 nc10 = 26A.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, boolA0l, i, i2, notificationScopeA0Z, str, hu0);
    }
}
