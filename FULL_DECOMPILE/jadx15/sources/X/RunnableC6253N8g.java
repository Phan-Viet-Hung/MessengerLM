package X;

import android.media.MediaPlayer;
import java.util.Iterator;

/* JADX INFO: renamed from: X.N8g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6253N8g implements Runnable {
    public static final String __redex_internal_original_name = "SongClipPlayer$periodicCallbackRunnable$1";
    public final /* synthetic */ C5401Mnl A00;

    public RunnableC6253N8g(C5401Mnl c5401Mnl) {
        this.A00 = c5401Mnl;
    }

    @Override // java.lang.Runnable
    public void run() {
        C5401Mnl c5401Mnl = this.A00;
        MediaPlayer mediaPlayerA00 = C5401Mnl.A00(c5401Mnl);
        mediaPlayerA00.getDuration();
        mediaPlayerA00.getCurrentPosition();
        Iterator it = c5401Mnl.A09.iterator();
        while (it.hasNext()) {
            it.next();
        }
        C5401Mnl.A03(c5401Mnl, mediaPlayerA00.getDuration(), mediaPlayerA00.getCurrentPosition());
        c5401Mnl.A06.postDelayed(this, 200L);
    }
}
