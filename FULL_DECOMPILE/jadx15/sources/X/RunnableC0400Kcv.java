package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: X.Kcv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0400Kcv implements Runnable {
    public static final String __redex_internal_original_name = "SenderTileRendererConfigKt$resolveThreadKeyAndStartRtcCall$1$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ 78R A03;
    public final /* synthetic */ ListenableFuture A04;
    public final /* synthetic */ boolean A05;

    public RunnableC0400Kcv(Context context, FbUserSession fbUserSession, 78R r3, ListenableFuture listenableFuture, long j, boolean z) {
        this.A04 = listenableFuture;
        this.A03 = r3;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = j;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.Fvp(this.A01, this.A02, (ThreadKey) this.A04.get(), "sender_tile", (String) null, this.A00, this.A05);
    }
}
