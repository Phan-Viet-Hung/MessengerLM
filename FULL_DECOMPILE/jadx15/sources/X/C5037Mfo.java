package X;

import android.animation.ValueAnimator;
import android.os.Handler;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mfo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5037Mfo {
    public int A00;
    public Handler A01 = 001.A07();
    public Runnable A02 = new RunnableC6248N8b(this);
    public Function0 A03;
    public boolean A04;

    public C5037Mfo() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(C5037Mfo c5037Mfo) {
        Handler handler = c5037Mfo.A01;
        Runnable runnable = c5037Mfo.A02;
        handler.removeCallbacks(runnable);
        if (c5037Mfo.A04 && c5037Mfo.A00 >= 2 && ValueAnimator.areAnimatorsEnabled()) {
            handler.postDelayed(runnable, 3000L);
        }
    }
}
