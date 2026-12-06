package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;

/* JADX INFO: renamed from: X.LaT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2344LaT extends 4sI {
    public static final Paint A03;
    public int A00;
    public int A01;
    public boolean A02;

    static {
        Paint paintA0A = AbstractC1601L6u.A0A();
        7Bs.A1B(paintA0A, PorterDuff.Mode.CLEAR);
        A03 = paintA0A;
    }

    public void A01(Bitmap bitmap) {
        float f;
        float f2;
        csz.A0n(bitmap);
        Canvas canvas = new Canvas(bitmap);
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A02;
        boolean zA0p = 002.A0p((height > width ? 1 : (height == width ? 0 : -1)));
        if (zA0p) {
            f = width / 2.0f;
            f2 = height - width;
        } else {
            f = height / 2.0f;
            f2 = width - height;
        }
        float f3 = f2 / 2.0f;
        float f4 = i2 * ((2.0f * f) / i);
        float f5 = f4 - f;
        if (!zA0p) {
            f5 += f3;
        }
        float f6 = 3.0f * f;
        if (!zA0p) {
            f6 += f3;
        }
        float f7 = f6 - f4;
        float f8 = zA0p ? f3 + f : f;
        if (z) {
            f5 = f7;
        }
        Path pathA0G = AbstractC1600L6t.A0G();
        pathA0G.addCircle(f5, f8, f, Path.Direction.CW);
        canvas.drawPath(pathA0G, A03);
    }

    public String getName() {
        return "FacepilePhotoPostprocessor";
    }
}
