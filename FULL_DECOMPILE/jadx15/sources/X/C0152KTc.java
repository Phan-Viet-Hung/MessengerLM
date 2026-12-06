package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Attachment;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: renamed from: X.KTc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0152KTc implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ Attachment A04;
    public final /* synthetic */ 95s A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ boolean A0F;

    public C0152KTc(37V r3, Attachment attachment, 95s r5, Number number, Number number2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, long j, boolean z) {
        this.A01 = i;
        this.A03 = r3;
        this.A00 = i2;
        this.A02 = j;
        this.A04 = attachment;
        this.A0D = str;
        this.A0C = str2;
        this.A0B = str3;
        this.A07 = number;
        this.A09 = str4;
        this.A0E = str5;
        this.A06 = number2;
        this.A08 = str6;
        this.A0A = str7;
        this.A0F = z;
        this.A05 = r5;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A01;
        String strA0v = 18k.A0v(HqA.A0X(i), 28);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r2 = this.A03;
        MailboxSDKJNI.dispatchVIJOOOOOOOOOOOOOOZZ(76, this.A00, this.A02, mailbox, this.A04, this.A0D, this.A0C, this.A0B, this.A07, (Object) null, this.A09, this.A0E, this.A06, this.A08, (Object) null, this.A0A, 1wx.A00(r2, Hrj.A00(r2, this, strA0v, i, 43), sessionedNotificationCenterCallbackManager, strA0v), true, this.A0F);
    }
}
