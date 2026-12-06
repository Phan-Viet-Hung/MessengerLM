package X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* JADX INFO: renamed from: X.KRx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0121KRx implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    public C0121KRx(Object obj, int i, Object obj2, int i2, int i3) {
        this.$t = i3;
        this.A03 = obj2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = obj;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.$t == 0) {
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A03, false, 0, 1, (NotificationScope) null, "FetchTrendingChannels", new Hqn(this, this.A01, this.A00, 0));
            return;
        }
        hMd.A00((hMd) this.A02).execute(new KcW((K5x) this.A03, (Boolean) obj, this.A00, this.A01));
    }
}
