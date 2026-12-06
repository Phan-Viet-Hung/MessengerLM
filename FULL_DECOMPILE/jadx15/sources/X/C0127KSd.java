package X;

import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0127KSd implements MailboxCallback {
    public final /* synthetic */ 8DU A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ boolean A06;

    public C0127KSd(8DU r1, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, boolean z) {
        this.A01 = mailboxFutureImpl;
        this.A03 = number;
        this.A04 = number2;
        this.A05 = number3;
        this.A02 = number4;
        this.A06 = z;
        this.A00 = r1;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA0v = 18k.A0v(8DU.A00, 39);
        1wx sessionedNotificationCenterCallbackManager = accountSession.getSessionedNotificationCenterCallbackManager();
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        NotificationScope notificationScopeA03 = sessionedNotificationCenterCallbackManager.A03(new Hqh(this, mailboxFutureImpl, strA0v, 12), strA0v, 1);
        mailboxFutureImpl.setNotification(strA0v, notificationScopeA03);
        MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOOOZ(1, accountSession, this.A03, this.A04, this.A05, this.A02, notificationScopeA03, this.A06);
    }
}
