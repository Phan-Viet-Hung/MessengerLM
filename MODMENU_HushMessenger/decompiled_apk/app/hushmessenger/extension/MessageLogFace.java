package app.hushmessenger.extension;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogFace extends Drawable {
    private final int face;
    private final int figure;
    private final boolean group;
    private Bitmap picture;
    private final int ring;
    private BitmapShader shader;
    private final Paint paint = new Paint(3);
    private final Path round = new Path();
    private final Matrix fit = new Matrix();

    MessageLogFace(int i, int i2, int i3, boolean z) {
        this.face = i;
        this.figure = i2;
        this.ring = i3;
        this.group = z;
    }

    boolean group() {
        return this.group;
    }

    boolean hasPicture() {
        return this.picture != null;
    }

    void setPicture(Bitmap bitmap) {
        this.picture = bitmap;
        this.shader = bitmap == null ? null : new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float fMin = Math.min(bounds.width(), bounds.height());
        if (fMin <= 0.0f) {
            return;
        }
        float fExactCenterX = bounds.exactCenterX();
        float fExactCenterY = bounds.exactCenterY();
        float f = fMin / 2.0f;
        if (this.shader != null) {
            float fMin2 = fMin / Math.min(this.picture.getWidth(), this.picture.getHeight());
            this.fit.setScale(fMin2, fMin2);
            this.fit.postTranslate(fExactCenterX - ((this.picture.getWidth() * fMin2) / 2.0f), fExactCenterY - ((this.picture.getHeight() * fMin2) / 2.0f));
            this.shader.setLocalMatrix(this.fit);
            this.paint.setShader(this.shader);
            canvas.drawCircle(fExactCenterX, fExactCenterY, f, this.paint);
            this.paint.setShader(null);
            return;
        }
        if (!this.group) {
            blank(canvas, fExactCenterX, fExactCenterY, f);
            return;
        }
        float f2 = 0.34f * fMin;
        float f3 = fExactCenterX - f;
        float f4 = fExactCenterY - f;
        blank(canvas, (f3 + fMin) - f2, f4 + f2, f2);
        this.paint.setColor(this.ring);
        float f5 = f3 + f2;
        float f6 = (f4 + fMin) - f2;
        canvas.drawCircle(f5, f6, (fMin * 0.045f) + f2, this.paint);
        blank(canvas, f5, f6, f2);
    }

    private void blank(Canvas canvas, float f, float f2, float f3) {
        this.paint.setColor(this.face);
        canvas.drawCircle(f, f2, f3, this.paint);
        int iSave = canvas.save();
        this.round.reset();
        this.round.addCircle(f, f2, f3, Path.Direction.CW);
        canvas.clipPath(this.round);
        this.paint.setColor(this.figure);
        canvas.drawCircle(f, f2 - (0.22f * f3), 0.36f * f3, this.paint);
        float f4 = 0.66f * f3;
        canvas.drawOval(f - f4, f2 + (0.26f * f3), f + f4, f2 + (f3 * 1.5f), this.paint);
        canvas.restoreToCount(iSave);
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
