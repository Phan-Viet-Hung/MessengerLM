package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KS3 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ 37V A02;
    public final /* synthetic */ 26A A03;
    public final /* synthetic */ String A04;

    public KS3(37V r1, 26A r2, String str, int i, long j) {
        this.A00 = i;
        this.A02 = r1;
        this.A01 = j;
        this.A04 = str;
        this.A03 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r2 = this.A02;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        Hqt hqt = new Hqt(this, this.A04, i, 3, this.A01);
        Nc9 nc9 = 26A.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, mailboxNullableA0l, 0, 0, (NotificationScope) null, "TamClientQueryCustomStickerCaskPath", hqt);
    }
}
