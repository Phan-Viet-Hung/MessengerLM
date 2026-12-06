package X;

import android.os.Handler;

/* JADX INFO: renamed from: X.NAv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6320NAv implements Runnable {
    public static final String __redex_internal_original_name = "VoiceCardCaptionDeckContainerComponent$render$postAfterLayout$1$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC6320NAv(Handler handler, Runnable runnable) {
        this.A00 = handler;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.post(this.A01);
    }
}
