package X;

import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: X.MfA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5001MfA {
    public static final float[] A00 = {0.0f, 18.0f, 29.8f, 39.4f, 47.1f, 53.3f, 58.4f, 62.6f, 66.2f, 69.8f, 73.4f, 77.6f, 82.7f, 88.9f, 96.6f, 106.2f, 118.0f};
    public static final float[] A01 = {1.0f, 1.0f, 0.926f, 0.846f, 0.762f, 0.674f, 0.585f, 0.497f, 0.411f, 0.328f, 0.251f, 0.181f, 0.121f, 0.07f, 0.032f, 0.008f, 0.0f};

    public static final void A00(FrameLayout frameLayout, Integer num) {
        float fA02 = AbstractC1602L6v.A02(frameLayout);
        int iIntValue = num.intValue();
        float f = iIntValue != 0 ? 34.0f : 0.0f;
        int iA02 = Dhg.A02(118.0f - f, fA02);
        View view = new View(frameLayout.getContext());
        float f2 = f * fA02;
        float[] fArr = A00;
        float[] fArr2 = new float[17];
        int i = 0;
        int i2 = 0;
        do {
            fArr2[i2] = fArr[i2] / 118.0f;
            i2++;
        } while (i2 < 17);
        int[] iArr = new int[17];
        do {
            iArr[i] = Color.argb(Dhg.A02(1.0f - ((float) Math.pow(1.0f - (A01[i] * 0.35f), iIntValue != 0 ? 5 : 4)), 255.0f), 0, 0, 0);
            i++;
        } while (i < 17);
        ShapeDrawable shapeDrawableA0O = AbstractC1602L6v.A0O();
        shapeDrawableA0O.setShaderFactory(new C1690LAg(num, fArr2, iArr, f2));
        view.setBackground(shapeDrawableA0O);
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, iA02, iIntValue != 0 ? 80 : 48));
    }
}
