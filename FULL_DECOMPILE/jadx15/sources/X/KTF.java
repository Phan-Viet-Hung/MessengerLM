package X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.sdk.mca.MailboxSDKJNI;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTF implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 95s A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public KTF(37V r1, 95s r2, Number number, Number number2, String str, int i, boolean z, boolean z2) {
        this.A00 = i;
        this.A05 = str;
        this.A03 = number;
        this.A04 = number2;
        this.A06 = z;
        this.A07 = z2;
        this.A01 = r1;
        this.A02 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        4VB.A06(this.A00);
        MailboxSDKJNI.dispatchVOOOOZZ(21, obj, this.A05, this.A03, this.A04, this.A06, this.A07);
        this.A01.setResult((Object) null);
    }
}
