package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LA2 extends Drawable {
    public float A00;
    public int A01;
    public int A02;
    public Paint A03;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), AbstractC1600L6t.A01(AbstractC1604L6x.A04(this)) + this.A00, this.A03);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Drawable.getOpacity is deprecated, but the base class still declares it abstract.")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Paint paint;
        RadialGradient radialGradient;
        csz.A0q(rect, 0);
        float fA01 = AbstractC1600L6t.A01(Math.min(rect.width(), rect.height()));
        float f = fA01 + this.A00;
        if (f <= 0.0f) {
            paint = this.A03;
            radialGradient = null;
        } else {
            int i = this.A01;
            float f2 = fA01 / f;
            paint = this.A03;
            radialGradient = new RadialGradient(rect.exactCenterX(), rect.exactCenterY(), f, new int[]{i, i, 1xk.A06(this.A02, 20T.A01(7.6499996f)), 0}, new float[]{0.0f, f2, f2, 1.0f}, Shader.TileMode.CLAMP);
        }
        paint.setShader(radialGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A03.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A03.setColorFilter(colorFilter);
    }
}
