package X;

import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbF implements Runnable {
    public static final String __redex_internal_original_name = "StatusViewerStoryThumbnailComponentKt$useStoriesChangedVersion$1$listener$1$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ Runnable A01;

    public KbF(Handler handler, Runnable runnable) {
        this.A00 = handler;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = this.A00;
        Runnable runnable = this.A01;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 300L);
    }
}
