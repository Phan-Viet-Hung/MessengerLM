package X;

import android.os.Handler;
import com.facebook.smartcapture.components.RectDetectionVisualizerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9D implements Runnable {
    public static final String __redex_internal_original_name = "RectDetectionVisualizerView$iterateAnimation$1";
    public final /* synthetic */ RectDetectionVisualizerView A00;

    public N9D(RectDetectionVisualizerView rectDetectionVisualizerView) {
        this.A00 = rectDetectionVisualizerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RectDetectionVisualizerView rectDetectionVisualizerView = this.A00;
        int[] iArr = rectDetectionVisualizerView.A02;
        if (iArr != null) {
            int[] iArr2 = rectDetectionVisualizerView.A01;
            if (iArr2 == null) {
                iArr2 = new int[iArr.length];
                rectDetectionVisualizerView.A01 = iArr2;
            }
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArr2[i];
                iArr2[i] = (int) (i2 + (0.3f * (iArr[i] - i2)));
            }
        }
        if (rectDetectionVisualizerView.A01 != null) {
            rectDetectionVisualizerView.postInvalidate();
        }
        Handler handler = rectDetectionVisualizerView.A00;
        if (handler != null) {
            handler.postDelayed(this, 33L);
        }
    }
}
