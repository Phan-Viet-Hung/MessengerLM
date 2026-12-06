package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KTd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0153KTd implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 9Iu A03;
    public final /* synthetic */ Object A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;
    public final /* synthetic */ boolean A0F;

    public C0153KTd(37V r2, 9Iu r3, Object obj, String str, String str2, int i, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.A00 = i;
        this.A02 = r2;
        this.A01 = j;
        this.A06 = str;
        this.A04 = obj;
        this.A05 = str2;
        this.A0A = z;
        this.A08 = z2;
        this.A09 = z3;
        this.A0E = z4;
        this.A0D = z5;
        this.A0B = z6;
        this.A0C = z7;
        this.A07 = z8;
        this.A0F = z9;
        this.A03 = r3;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r0 = this.A02;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        long j = this.A01;
        KVL kvl = new KVL(this, this.A04, this.A06, this.A05, i, j, this.A0A, this.A08, this.A09, this.A0E, this.A0D, this.A0B, this.A0C, this.A07, this.A0F);
        Nc9 nc9 = 9Iu.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r0, mailboxNullableA0l, 0, 1, (NotificationScope) null, "SdkQuerySearchAndroidMessengerOmnipicker", kvl);
    }
}
