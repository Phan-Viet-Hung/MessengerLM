package X;

import android.animation.ValueAnimator;
import android.os.Build;
import com.facebook.messaging.msys.thread.aibot.nullstate.view.AiBotNullStateSpaceView;

/* JADX INFO: renamed from: X.Mz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5993Mz0 implements 4xq {
    public final /* synthetic */ AiBotNullStateSpaceView A00;

    public C5993Mz0(AiBotNullStateSpaceView aiBotNullStateSpaceView) {
        this.A00 = aiBotNullStateSpaceView;
    }

    public void Ekr(int i) {
    }

    public void Eky(boolean z, int i) {
    }

    public void Ewv(boolean z) {
        int i;
        int i2;
        boolean zA1R = ANS.A1R(Build.VERSION.SDK_INT, 30);
        AiBotNullStateSpaceView aiBotNullStateSpaceView = this.A00;
        aiBotNullStateSpaceView.clearAnimation();
        C5026Mfd c5026Mfd = aiBotNullStateSpaceView.A01;
        if (z) {
            i = c5026Mfd.A00;
            i2 = c5026Mfd.A01;
        } else {
            i = c5026Mfd.A01;
            i2 = c5026Mfd.A00;
        }
        if (!zA1R) {
            aiBotNullStateSpaceView.A00 = i2;
            aiBotNullStateSpaceView.requestLayout();
        } else {
            ValueAnimator valueAnimatorA08 = AbstractC1601L6u.A08(i, i2);
            valueAnimatorA08.addUpdateListener(new C5352Mmw(aiBotNullStateSpaceView, valueAnimatorA08, 5));
            0Hq.A00(valueAnimatorA08);
        }
    }
}
