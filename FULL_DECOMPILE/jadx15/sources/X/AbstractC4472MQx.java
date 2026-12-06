package X;

import android.graphics.Color;
import android.util.LruCache;

/* JADX INFO: renamed from: X.MQx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4472MQx {
    public static int A00(Integer num) {
        float f = 1 - num.intValue() != 0 ? 0.6f : 2.3f;
        float f2 = 1 - num.intValue() != 0 ? Float.MIN_VALUE : 1.4f;
        float f3 = 1 - num.intValue() != 0 ? Float.MAX_VALUE : 3.0f;
        LruCache lruCache = AbstractC4966Mea.A00;
        int iRed = Color.red(0);
        int iGreen = Color.green(0);
        int iBlue = Color.blue(0);
        float[] fArr = new float[3];
        1xk.A08(iRed, iGreen, fArr, iBlue);
        return 1xk.A07(new float[]{fArr[0], fArr[1], fArr[2] * ((float) Math.max(Math.min((((iRed / 255.0f) * 0.299f) + ((iGreen / 255.0f) * 0.587f) + ((iBlue / 255.0f) * 0.114f)) * f, f3), f2))});
    }
}
