package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSZ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ LoggingOption A02;
    public final /* synthetic */ 95s A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KSZ(37V r1, LoggingOption loggingOption, 95s r3, String str, String str2, int i) {
        this.A00 = i;
        this.A01 = r1;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = loggingOption;
        this.A03 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        String strA0v = 18k.A0v(HqA.A0X(i), 31);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r1 = this.A01;
        MailboxSDKJNI.dispatchVOOOOO(74, mailbox, this.A05, this.A04, this.A02, 1wx.A00(r1, Hrj.A00(r1, this, strA0v, i, 42), sessionedNotificationCenterCallbackManager, strA0v));
    }
}
