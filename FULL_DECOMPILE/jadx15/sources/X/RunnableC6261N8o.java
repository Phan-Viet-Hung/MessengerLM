package X;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.N8o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6261N8o implements Runnable {
    public static final String __redex_internal_original_name = "NoteChainedViewerProgressBarComponent$ChainedViewerProgressUpdater$resumeProgress$1";
    public final /* synthetic */ C4336MLh A00;

    public RunnableC6261N8o(C4336MLh c4336MLh) {
        this.A00 = c4336MLh;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C4336MLh c4336MLh = this.A00;
        float fA02 = 1Zw.A02((c4336MLh.A00 + (jElapsedRealtime - c4336MLh.A02)) / c4336MLh.A01);
        C4352MLz c4352MLz = c4336MLh.A04;
        if (c4352MLz != null) {
            c4352MLz.A00(fA02);
        }
        if (fA02 < 1.0f) {
            c4336MLh.A03.postDelayed(this, 50L);
            return;
        }
        Function0 function0 = c4336MLh.A06;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
