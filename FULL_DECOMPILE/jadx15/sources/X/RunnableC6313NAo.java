package X;

import android.graphics.Bitmap;
import android.graphics.Color;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NAo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6313NAo implements Runnable {
    public static final String __redex_internal_original_name = "BlackscreenPixelVerificationProbe$probe$1$1";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ Function1 A01;

    public RunnableC6313NAo(Bitmap bitmap, Function1 function1) {
        this.A00 = bitmap;
        this.A01 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Bitmap bitmap = this.A00;
            boolean z = false;
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            if (i != 0) {
                int[] iArr = new int[i];
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    int i4 = iArr[i3];
                    if (Color.red(i4) <= 10 && Color.green(i4) <= 10 && Color.blue(i4) <= 10) {
                        i2++;
                    }
                }
                if (i2 / i >= 0.95f) {
                    z = true;
                }
            }
            18l.A1V(z, this.A01);
        } finally {
            this.A00.recycle();
        }
    }
}
