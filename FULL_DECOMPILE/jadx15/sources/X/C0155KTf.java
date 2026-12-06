package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Attachment;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: renamed from: X.KTf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0155KTf implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ 37V A03;
    public final /* synthetic */ Attachment A04;
    public final /* synthetic */ VideoEdits A05;
    public final /* synthetic */ 95s A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ String A0G;
    public final /* synthetic */ boolean A0H;
    public final /* synthetic */ boolean A0I;
    public final /* synthetic */ boolean A0J;
    public final /* synthetic */ boolean A0K;

    public C0155KTf(37V r3, Attachment attachment, VideoEdits videoEdits, 95s r6, Number number, Number number2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = i;
        this.A03 = r3;
        this.A00 = i2;
        this.A02 = j;
        this.A04 = attachment;
        this.A0E = str;
        this.A0F = str2;
        this.A0D = str3;
        this.A0C = str4;
        this.A08 = number;
        this.A0A = str5;
        this.A05 = videoEdits;
        this.A0G = str6;
        this.A07 = number2;
        this.A09 = str7;
        this.A0B = str8;
        this.A0K = z;
        this.A0J = z2;
        this.A0I = z3;
        this.A0H = z4;
        this.A06 = r6;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        int i = this.A01;
        String strA0v = 18k.A0v(HqA.A0X(i), 28);
        1wx sessionedNotificationCenterCallbackManager = mailbox.getSessionedNotificationCenterCallbackManager();
        37V r1 = this.A03;
        MailboxSDKJNI.dispatchVIJOOOOOOOOOOOOOOOOOZZZZZZ(83, this.A00, this.A02, mailbox, this.A04, this.A0E, this.A0F, this.A0D, this.A0C, this.A08, (Object) null, this.A0A, this.A05, this.A0G, this.A07, this.A09, (Object) null, (Object) null, this.A0B, 1wx.A00(r1, Hrj.A00(r1, this, strA0v, i, 45), sessionedNotificationCenterCallbackManager, strA0v), true, this.A0K, true, this.A0J, this.A0I, this.A0H);
    }
}
