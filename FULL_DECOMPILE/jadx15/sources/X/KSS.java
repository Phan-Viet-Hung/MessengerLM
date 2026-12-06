package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.reportingsdk.mca.MailboxReportingSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSS implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public KSS(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A04 = str;
        this.A03 = str2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Boolean jkn;
        C0189KUn c0189KUn;
        NotificationScope notificationScope;
        String str;
        int i;
        int i2;
        switch (this.$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                i = 0;
                jkn = false;
                c0189KUn = new C0189KUn(this, this.A02, this.A04, this.A03, 0);
                notificationScope = null;
                str = "CreateBusinessSavedReplies";
                i2 = 1;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Long nullableLong = ((6BW) obj).resultSet.getNullableLong(0, 11);
                if (nullableLong != null) {
                    Jwz.A00((FbUserSession) this.A01, this.A04, this.A03, 18l.A0p(nullableLong), this.A00.toString());
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                jkn = new Jkn();
                c0189KUn = new C0189KUn(this, this.A02, this.A04, this.A03, 1);
                notificationScope = null;
                str = "ProcessURLServerLookupResponse";
                i = 0;
                i2 = 0;
                break;
            default:
                Mailbox mailbox2 = (Mailbox) obj;
                MailboxReportingSDKJNI.dispatchVOOOOO(4, mailbox2, this.A04, this.A02, this.A03, Hqh.A00((MailboxFutureImpl) this.A01, mailbox2.getSessionedNotificationCenterCallbackManager(), this, 18k.A0v(J6G.A00, 3), 35));
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, jkn, i, i2, notificationScope, str, c0189KUn);
    }
}
