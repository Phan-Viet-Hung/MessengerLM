package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS2 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 9Iu A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public KS2(37V r1, 9Iu r2, String str, int i, boolean z) {
        this.A00 = i;
        this.A01 = r1;
        this.A03 = str;
        this.A04 = z;
        this.A02 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r4 = this.A01;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0176KUa c0176KUa = new C0176KUa(this, this.A03, i, this.A04);
        Nc9 nc9 = 9Iu.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r4, mailboxNullableA0l, 0, 0, (NotificationScope) null, "CommunitySearchResults", c0176KUa);
    }
}
