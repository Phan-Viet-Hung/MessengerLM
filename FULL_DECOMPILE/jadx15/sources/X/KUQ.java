package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUQ implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public KUQ(37V r1, 26A r2, int i, int i2, long j, long j2) {
        this.$t = i2;
        this.A00 = i;
        this.A04 = r1;
        switch (i2) {
            case 5:
            case 6:
                this.A01 = j;
                this.A02 = j2;
                break;
            default:
                this.A02 = j;
                this.A01 = j2;
                break;
        }
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        Hrk hrk;
        NotificationScope notificationScope;
        String str;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A04;
                MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
                Hrk hrk2 = new Hrk(this, this.A00, 0, this.A01, this.A02);
                Nc9 nc9 = 30y.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "GetAllGroupThreadResults", hrk2);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                hrk = new Hrk(this, this.A00, 2, this.A01, this.A02);
                notificationScope = null;
                str = "PromoteOrDemoteCommunityMember";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                hrk = new Hrk(this, this.A00, 3, this.A01, this.A02);
                notificationScope = null;
                str = "CqlUpdateCommunityNotificationSetting";
                break;
            case 3:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                hrk = new Hrk(this, this.A00, 4, this.A02, this.A01);
                notificationScope = null;
                str = "ReportAndFetchAggregatedCoPresenceCountsForCommunityChat";
                i2 = 1;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hrk);
            case 4:
                MailboxFutureImpl mailboxFutureImpl3 = (MailboxFutureImpl) this.A04;
                MailboxNullable mailboxNullableA0l2 = Fv3.A0l((Object) null);
                Hrk hrk3 = new Hrk(this, this.A00, 5, this.A02, this.A01);
                Nc9 nc10 = 32H.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl3, mailboxNullableA0l2, 0, 1, (NotificationScope) null, "QuickPromotionEvent", hrk3);
                return;
            case 5:
                int i3 = this.A00;
                4VB.A06(i3);
                MailboxFutureImpl mailboxFutureImpl4 = (MailboxFutureImpl) this.A04;
                MailboxNullable mailboxNullableA0l3 = Fv3.A0l((Object) null);
                Hrk hrk4 = new Hrk(this, i3, 8, this.A01, this.A02);
                Nc9 nc11 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl4, mailboxNullableA0l3, 0, 0, (NotificationScope) null, "TamPollVotersList", hrk4);
                return;
            case 6:
                int i4 = this.A00;
                4VB.A06(i4);
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A04;
                MailboxNullable mailboxNullableA0l4 = Fv3.A0l((Object) null);
                Hrk hrk5 = new Hrk(this, i4, 11, this.A01, this.A02);
                Nc9 nc12 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl5, mailboxNullableA0l4, 0, 0, (NotificationScope) null, "TamClientDoesThreadHaveActivitySinceTimestamp", hrk5);
                return;
            default:
                int i5 = this.A00;
                4VB.A06(i5);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                z = false;
                hrk = new Hrk(this, i5, 12, this.A02, this.A01);
                notificationScope = null;
                str = "TamClientThreadMuteUntil";
                i2 = 1;
                Nc9 nc13 = 26A.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hrk);
        }
        i2 = 1;
        Nc9 nc14 = 30y.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, notificationScope, str, hrk);
    }

    @NeverInline
    public KUQ(Object obj, Object obj2, int i, int i2, long j, long j2) {
        this.$t = i2;
        this.A04 = obj2;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A03 = obj;
    }
}
