package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: renamed from: X.L9x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1681L9x extends Drawable {
    public float A00;
    public float A01;
    public Paint A02;
    public RectF A03;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        Rect rectA0L = 18k.A0L(this);
        if (rectA0L.isEmpty()) {
            return;
        }
        float f = this.A00 / 2.0f;
        RectF rectF = this.A03;
        rectF.set(rectA0L.left + f, rectA0L.top + f, rectA0L.right - f, rectA0L.bottom - f);
        float f2 = this.A01;
        canvas.drawRoundRect(rectF, f2, f2, this.A02);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
