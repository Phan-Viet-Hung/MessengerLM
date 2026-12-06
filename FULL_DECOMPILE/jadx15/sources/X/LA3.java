package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LA3 extends Drawable {
    public float A00;
    public float A01;
    public Paint A02;
    public Path A03;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        canvas.drawPath(this.A03, this.A02);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Drawable, but still abstract")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0q(rect, 0);
        float f = this.A00 / 2.0f;
        float f2 = rect.left + f;
        float f3 = rect.top + f;
        float f4 = rect.right - f;
        float f5 = rect.bottom;
        float fMin = Math.min((f4 - f2) / 2.0f, f5 - f3);
        if (fMin < 0.0f) {
            fMin = 0.0f;
        }
        float fA03 = 1Zw.A03(this.A01, 0.0f, fMin);
        Path path = this.A03;
        path.reset();
        path.moveTo(f2, f5);
        if (fA03 > 0.0f) {
            float f6 = fA03 * 2.0f;
            float f7 = f3 + f6;
            path.arcTo(f2, f3, f2 + f6, f7, 180.0f, 90.0f, false);
            path.arcTo(f4 - f6, f3, f4, f7, 270.0f, 90.0f, false);
        } else {
            path.lineTo(f2, f3);
            path.lineTo(f4, f3);
        }
        path.lineTo(f4, f5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.setColorFilter(colorFilter);
    }
}
