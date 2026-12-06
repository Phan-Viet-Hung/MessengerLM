package X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* JADX INFO: renamed from: X.N8v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6268N8v implements Runnable {
    public static final String __redex_internal_original_name = "StatusAuraAnimationComponent$render$2$1$1";
    public final /* synthetic */ C4662MYk A00;

    public RunnableC6268N8v(C4662MYk c4662MYk) {
        this.A00 = c4662MYk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        do {
            C4662MYk c4662MYk = this.A00;
            AnimatorSet animatorSet = c4662MYk.A03[i];
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ValueAnimator valueAnimator = c4662MYk.A04[i];
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            i++;
        } while (i < 3);
    }
}
