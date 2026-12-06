package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Attachment;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTX implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ Attachment A03;
    public final /* synthetic */ 95s A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public KTX(37V r1, Attachment attachment, 95s r3, Number number, Number number2, String str, String str2, String str3, String str4, String str5, int i, long j) {
        this.A00 = i;
        this.A02 = r1;
        this.A01 = j;
        this.A03 = attachment;
        this.A0A = str;
        this.A0B = str2;
        this.A09 = str3;
        this.A08 = str4;
        this.A06 = number;
        this.A05 = number2;
        this.A07 = str5;
        this.A04 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A00;
        String strA0v = 18k.A0v(HqA.A0X(i), 28);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r1 = this.A02;
        MailboxSDKJNI.dispatchVJOOOOOOOOOO(78, this.A01, mailbox, this.A03, this.A0A, this.A0B, this.A09, this.A08, this.A06, this.A05, this.A07, 1wx.A00(r1, Hrj.A00(r1, this, strA0v, i, 44), sessionedNotificationCenterCallbackManager, strA0v));
    }
}
