package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KSl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0135KSl implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ 37V A04;
    public final /* synthetic */ 269 A05;
    public final /* synthetic */ String A06;

    public C0135KSl(37V r1, 269 r2, String str, int i, int i2, int i3, long j) {
        this.A01 = i;
        this.A04 = r1;
        this.A02 = i2;
        this.A00 = i3;
        this.A03 = j;
        this.A06 = str;
        this.A05 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A01;
        4VB.A06(i);
        37V r2 = this.A04;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0195KUt c0195KUt = new C0195KUt(this, this.A06, i, this.A02, this.A00, this.A03);
        Nc9 nc9 = 269.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "MdcoreMessageIsland", c0195KUt);
    }
}
