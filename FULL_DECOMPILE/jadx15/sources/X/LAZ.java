package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAZ extends Drawable implements 66x {
    public float A00;
    public float A01;
    public Path A02;
    public final Paint A03;
    public final Paint A04;
    public final Path A05 = AbstractC1600L6t.A0G();
    public final PathMeasure A06 = new PathMeasure();

    public LAZ() {
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        Paint.Style style = Paint.Style.STROKE;
        paintA0F.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paintA0F.setStrokeCap(cap);
        this.A03 = paintA0F;
        Paint paintA0B = AbstractC1601L6u.A0B(style, 1);
        paintA0B.setStrokeCap(cap);
        this.A04 = paintA0B;
    }

    public static final void A00(Rect rect, LAZ laz) {
        float length;
        int iMin = Math.min(rect.width(), rect.height());
        float strokeWidth = laz.A03.getStrokeWidth();
        int i = (int) (iMin - strokeWidth);
        if (i <= 0) {
            laz.A02 = null;
            length = 0.0f;
        } else {
            Path pathA00 = Rln.A00(i);
            float f = strokeWidth / 2.0f;
            pathA00.offset(rect.left + f, rect.top + f);
            laz.A02 = pathA00;
            PathMeasure pathMeasure = laz.A06;
            pathMeasure.setPath(pathA00, true);
            length = pathMeasure.getLength();
        }
        laz.A00 = length;
    }

    public final void A01(float f) {
        float fA02 = 1Zw.A02(f);
        if (ANR.A00(fA02, this.A01) >= 0.001f || getBounds().isEmpty()) {
            this.A01 = fA02;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: Dxr, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(66x r7) {
        csz.A0q(r7, 0);
        if (this != r7) {
            if (r7 instanceof LAZ) {
                Paint paint = this.A03;
                int color = paint.getColor();
                LAZ laz = (LAZ) r7;
                Paint paint2 = laz.A03;
                if (color != paint2.getColor() || this.A04.getColor() != laz.A04.getColor() || paint.getStrokeWidth() != paint2.getStrokeWidth() || this.A01 != laz.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        Path path = this.A02;
        if (path != null) {
            canvas.drawPath(path, this.A04);
            if (this.A00 <= 0.0f || this.A01 <= 0.0f) {
                return;
            }
            Path path2 = this.A05;
            path2.reset();
            this.A06.getSegment(0.0f, this.A00 * this.A01, path2, true);
            canvas.drawPath(path2, this.A03);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        A00(rect, this);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A03.setAlpha(i);
        this.A04.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A03.setColorFilter(colorFilter);
        this.A04.setColorFilter(colorFilter);
    }
}
