package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KSX implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 95s A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public KSX(37V r1, 95s r2, Number number, String str, int i, boolean z) {
        this.A00 = i;
        this.A01 = r1;
        this.A03 = number;
        this.A04 = str;
        this.A05 = z;
        this.A02 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        String strA0v = 18k.A0v(HqA.A0X(i), 4);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r1 = this.A01;
        MailboxSDKJNI.dispatchVOOOOZ(47, mailbox, this.A03, this.A04, 1wx.A00(r1, Hrj.A00(r1, this, strA0v, i, 24), sessionedNotificationCenterCallbackManager, strA0v), this.A05);
    }
}
