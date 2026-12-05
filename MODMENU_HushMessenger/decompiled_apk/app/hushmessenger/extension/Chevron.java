package app.hushmessenger.extension;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class Chevron extends Drawable {
    final int color;
    private final ColorStateList colors;
    final int direction;
    private final Paint paint;
    private final Path path;

    Chevron(int i, float f) {
        this(i, f, 0);
    }

    Chevron(int i, float f, int i2) {
        this.paint = new Paint(1);
        this.path = new Path();
        this.color = i;
        this.direction = i2;
        this.colors = SettingsUi.dimmedWhenDisabled(i);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(f);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint.setStrokeJoin(Paint.Join.ROUND);
        this.paint.setColor(i);
    }

    float[] points() {
        Rect bounds = getBounds();
        float fHeight = bounds.height() * 0.19f;
        float f = getLayoutDirection() == 1 ? (-fHeight) / 2.0f : fHeight / 2.0f;
        float fExactCenterX = bounds.exactCenterX();
        float fExactCenterY = bounds.exactCenterY();
        if (this.direction != 0) {
            float f2 = (fHeight / 2.0f) * this.direction;
            float f3 = fExactCenterY - f2;
            return new float[]{fExactCenterX - fHeight, f3, fExactCenterX, fExactCenterY + f2, fHeight + fExactCenterX, f3};
        }
        float f4 = fExactCenterX - f;
        return new float[]{f4, fExactCenterY - fHeight, fExactCenterX + f, fExactCenterY, f4, fHeight + fExactCenterY};
    }

    int currentColor() {
        return this.paint.getColor();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float[] fArrPoints = points();
        this.path.rewind();
        this.path.moveTo(fArrPoints[0], fArrPoints[1]);
        this.path.lineTo(fArrPoints[2], fArrPoints[3]);
        this.path.lineTo(fArrPoints[4], fArrPoints[5]);
        canvas.drawPath(this.path, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState = this.colors.getColorForState(iArr, this.color);
        if (colorForState == this.paint.getColor()) {
            return false;
        }
        this.paint.setColor(colorForState);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.paint.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }
}
