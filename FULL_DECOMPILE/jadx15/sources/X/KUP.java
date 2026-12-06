package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KUP implements MailboxCallback {
    public final int $t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public KUP(30y r1, MailboxFutureImpl mailboxFutureImpl, int i, long j, long j2, long j3) {
        this.$t = i;
        this.A04 = mailboxFutureImpl;
        this.A00 = j;
        this.A02 = j2;
        this.A01 = j3;
        this.A03 = r1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C0184KUi c0184KUi;
        NotificationScope notificationScope;
        String str;
        int i;
        int i2 = this.$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        long j = this.A00;
        switch (i2) {
            case 0:
                c0184KUi = new C0184KUi(this, 0, j, this.A01, this.A02);
                notificationScope = null;
                str = "WriteAccountCapabilities";
                i = 1;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                i = 1;
                c0184KUi = new C0184KUi(this, 1, j, this.A02, this.A01);
                notificationScope = null;
                str = "IssueBulkDeleteCommunityChatSpamMessages";
                Nc9 nc9 = 30y.A00;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                c0184KUi = new C0184KUi(this, 2, j, this.A02, this.A01);
                notificationScope = null;
                str = "MarkInThreadBannerAsSeen";
                i = 1;
                Nc9 nc10 = 30y.A00;
                break;
            default:
                c0184KUi = new C0184KUi(this, 3, j, this.A01, this.A02);
                notificationScope = null;
                str = "IssueCommunityProfileSheetInformationFetch";
                i = 1;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, i, notificationScope, str, c0184KUi);
    }

    public KUP(Object obj, Object obj2, int i, long j, long j2, long j3) {
        this.$t = i;
        this.A04 = obj2;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = j3;
        this.A03 = obj;
    }
}
