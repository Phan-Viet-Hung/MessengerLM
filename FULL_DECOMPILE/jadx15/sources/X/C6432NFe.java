package X;

import android.os.Handler;
import java.util.TimerTask;

/* JADX INFO: renamed from: X.NFe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6432NFe extends TimerTask {
    public static final String __redex_internal_original_name = "FrescoVitoSlideshowComponentSpec$onMount$timerTask$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ Runnable A01;

    public C6432NFe(Handler handler, Runnable runnable) {
        this.A00 = handler;
        this.A01 = runnable;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.A00.post(this.A01);
    }
}
