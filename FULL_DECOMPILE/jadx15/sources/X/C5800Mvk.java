package X;

import android.os.Handler;
import com.facebook.messaging.arenamarket.logging.MsgrArenaLoggingContext;
import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: renamed from: X.Mvk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5800Mvk implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C5800Mvk(MsgrArenaLoggingContext msgrArenaLoggingContext, MYS mys, C5989Myq c5989Myq, 1xf r4, int i) {
        this.$t = i;
        if (i != 0) {
            this.A02 = r4;
            this.A03 = c5989Myq;
        } else {
            this.A03 = c5989Myq;
            this.A02 = r4;
        }
        this.A01 = msgrArenaLoggingContext;
        this.A00 = mys;
    }

    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.$t != 0) {
            1xf r5 = (1xf) this.A02;
            C5989Myq c5989Myq = (C5989Myq) this.A03;
            C5989Myq.A00(EnumC4226MHb.FAILED, (MsgrArenaLoggingContext) this.A01, (MYS) this.A00, c5989Myq, 0Rv.A05, r5);
            return;
        }
        C5989Myq c5989Myq2 = (C5989Myq) this.A03;
        Handler handler = c5989Myq2.A03;
        1xf r6 = (1xf) this.A02;
        handler.post(new RunnableC6337NBm((MsgrArenaLoggingContext) this.A01, (MYS) this.A00, c5989Myq2, (Boolean) obj, r6));
    }
}
