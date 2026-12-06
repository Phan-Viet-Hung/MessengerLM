package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAF extends Drawable {
    public final float A00;
    public final float A01;
    public final Paint A02;
    public final RectF A03;

    public LAF(int i, int i2, float f) {
        Paint paintA0A = AbstractC1601L6u.A0A();
        AbstractC1600L6t.A1K(paintA0A);
        paintA0A.setColor(i);
        paintA0A.setShadowLayer(8.0f * f, 0.0f, 2.0f * f, i2);
        this.A02 = paintA0A;
        this.A01 = 16.0f * f;
        this.A00 = 18.0f * f;
        this.A03 = AbstractC1600L6t.A0H();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        RectF rectF = this.A03;
        float f = this.A00;
        canvas.drawRoundRect(rectF, f, f, this.A02);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        super.onBoundsChange(rect);
        RectF rectF = this.A03;
        float f = rect.left;
        float f2 = this.A01;
        rectF.set(f + f2, rect.top + f2, rect.right - f2, rect.bottom - f2);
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
