package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;

/* JADX INFO: renamed from: X.L9k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1668L9k extends Drawable {
    public boolean A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final Rect A04;
    public final Bitmap A05;
    public final Paint A06;
    public final Paint A07;

    public C1668L9k(Resources resources, Bitmap bitmap) {
        this.A05 = bitmap;
        Paint paintA0F = AbstractC1600L6t.A0F(6);
        this.A07 = paintA0F;
        this.A04 = new Rect();
        this.A00 = true;
        this.A01 = 255;
        7Bs.A1B(paintA0F, PorterDuff.Mode.DST_OUT);
        int i = resources.getDisplayMetrics().densityDpi;
        this.A03 = bitmap.getScaledWidth(i);
        this.A02 = bitmap.getScaledHeight(i);
        Paint paintA0F2 = AbstractC1600L6t.A0F(6);
        this.A06 = paintA0F2;
        paintA0F2.setAlpha(0);
        paintA0F2.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0q(canvas, 0);
        if (this.A00) {
            Gravity.apply(119, this.A03, this.A02, getBounds(), this.A04);
            this.A00 = false;
        }
        Bitmap bitmap = this.A05;
        Rect rect = this.A04;
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.A07);
        if (this.A01 != 255) {
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.A06);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.A00 = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.A01 != i) {
            this.A01 = i;
            this.A06.setAlpha(255 - i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
