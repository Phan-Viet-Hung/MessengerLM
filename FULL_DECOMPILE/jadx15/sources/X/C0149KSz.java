package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: renamed from: X.KSz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0149KSz implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 95s A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C0149KSz(MailboxFutureImpl mailboxFutureImpl, 37V r2, 95s r3, Number number, String str, String str2, int i) {
        this.A00 = i;
        this.A01 = mailboxFutureImpl;
        this.A02 = r2;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = number;
        this.A03 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        Nc9 nc9A0X = HqA.A0X(i);
        NotificationScope notificationScopeListenForTaskCompletion = MailboxFeature.listenForTaskCompletion(nc9A0X, this.A01, mailbox);
        String strA0v = 18k.A0v(nc9A0X, 8);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r1 = this.A02;
        MailboxSDKJNI.dispatchVOOOOOO(55, mailbox, this.A06, this.A05, 1wx.A00(r1, Hrj.A00(r1, this, strA0v, i, 32), sessionedNotificationCenterCallbackManager, strA0v), notificationScopeListenForTaskCompletion, this.A04);
    }
}
