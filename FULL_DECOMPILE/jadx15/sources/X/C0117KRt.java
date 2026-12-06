package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* JADX INFO: renamed from: X.KRt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0117KRt implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 37V A01;
    public final /* synthetic */ 269 A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;

    public C0117KRt(37V r1, 269 r2, List list, List list2, int i) {
        this.A00 = i;
        this.A01 = r1;
        this.A04 = list;
        this.A03 = list2;
        this.A02 = r2;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i = this.A00;
        4VB.A06(i);
        37V r2 = this.A01;
        MailboxNullable mailboxNullableA0l = Fv3.A0l((Object) null);
        C0186KUk c0186KUk = new C0186KUk(i, 1, this, this.A04, this.A03);
        Nc9 nc9 = 269.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, r2, mailboxNullableA0l, 0, 1, (NotificationScope) null, "OrcaEnsureAdvancedCryptoContacts", c0186KUk);
    }
}
