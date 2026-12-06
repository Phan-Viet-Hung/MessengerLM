package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.L9y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1682L9y extends Drawable {
    public float A00;
    public float A01;
    public float A02;
    public Paint A03;
    public Paint A04;
    public int[] A05;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0q(canvas, 0);
        Rect rectA0L = 18k.A0L(this);
        int[] iArr = this.A05;
        int length = iArr.length;
        Paint paint = this.A04;
        if (length == 1) {
            paint.setColor(iArr[0]);
        } else {
            float f = this.A02;
            float f2 = f + (this.A01 * 2.0f);
            float[] fArr = new float[length];
            int i = length - 1;
            float f3 = 1.0f / i;
            for (int i2 = 0; i2 < i; i2++) {
                fArr[i2] = i2 * f3;
            }
            fArr[i] = 1.0f;
            paint.setShader(new LinearGradient(0.0f, f, 0.0f, f2, iArr, fArr, Shader.TileMode.CLAMP));
        }
        float f4 = this.A01;
        float f5 = f4 + this.A02;
        canvas.translate(rectA0L.left, rectA0L.top);
        canvas.drawCircle(f5, f5, f4, paint);
        canvas.drawCircle(f5, f5, this.A00, this.A03);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A04.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A04.setColorFilter(colorFilter);
    }
}
