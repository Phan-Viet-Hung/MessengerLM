package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* JADX INFO: renamed from: X.KQg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0079KQg implements Hn5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ 0YG A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ K1k A04;
    public final /* synthetic */ IqW A05;

    public C0079KQg(Context context, 0YG r2, FbUserSession fbUserSession, ThreadSummary threadSummary, K1k k1k, IqW iqW) {
        this.A04 = k1k;
        this.A05 = iqW;
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = r2;
        this.A03 = threadSummary;
    }

    public void EZj(boolean z) {
        if (z) {
            this.A04.A02(this.A05);
        }
    }

    public void F23() {
        new Jso(this.A00, this.A01, this.A02, this.A03).A00(this.A05);
    }
}
