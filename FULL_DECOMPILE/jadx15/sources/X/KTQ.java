package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTQ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ LoggingOption A03;
    public final /* synthetic */ 95s A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public KTQ(37V r1, LoggingOption loggingOption, 95s r3, Number number, Number number2, String str, String str2, int i, long j) {
        this.A00 = i;
        this.A02 = r1;
        this.A01 = j;
        this.A08 = str;
        this.A07 = str2;
        this.A05 = number;
        this.A03 = loggingOption;
        this.A06 = number2;
        this.A04 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        String strA0v = 18k.A0v(HqA.A0X(i), 29);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r1 = this.A02;
        MailboxSDKJNI.dispatchVJOOOOOOOOOO(64, this.A01, mailbox, this.A08, (Object) null, this.A07, this.A05, (Object) null, this.A03, (Object) null, this.A06, 1wx.A00(r1, Hrj.A00(r1, this, strA0v, i, 36), sessionedNotificationCenterCallbackManager, strA0v));
    }
}
