package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSY implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 95s A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KSY(37V r1, 95s r2, String str, String str2, int i, long j) {
        this.A00 = i;
        this.A02 = r1;
        this.A01 = j;
        this.A04 = str;
        this.A05 = str2;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        String strA0v = 18k.A0v(HqA.A0X(i), 23);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r1 = this.A02;
        MailboxSDKJNI.dispatchVJOOOO(69, this.A01, mailbox, this.A04, this.A05, 1wx.A00(r1, Hrj.A00(r1, this, strA0v, i, 38), sessionedNotificationCenterCallbackManager, strA0v));
    }
}
