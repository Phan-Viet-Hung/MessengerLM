package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KTW implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 9Iu A02;
    public final /* synthetic */ Object A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;

    public KTW(37V r1, 9Iu r2, Object obj, String str, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A00 = i;
        this.A01 = r1;
        this.A04 = str;
        this.A03 = obj;
        this.A07 = z;
        this.A09 = z2;
        this.A06 = z3;
        this.A0A = z4;
        this.A08 = z5;
        this.A05 = z6;
        this.A02 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r13 = this.A01;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        KVG kvg = new KVG(this, this.A03, this.A04, i, this.A07, this.A09, this.A06, this.A0A, this.A08, this.A05);
        Nc9 nc9 = 9Iu.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r13, mailboxNullableA0l, 0, 1, (NotificationScope) null, "SdkQuerySearchAndroidMessengerBcf", kvg);
    }
}
