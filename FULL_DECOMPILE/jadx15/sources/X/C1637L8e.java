package X;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: X.L8e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1637L8e {
    public static final ObjectAnimator A00(View view, float[] fArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(view);
        objectAnimator.setPropertyName("translationY");
        objectAnimator.setFloatValues(Arrays.copyOf(fArr, fArr.length));
        objectAnimator.setRepeatCount(-1);
        return objectAnimator;
    }
}
