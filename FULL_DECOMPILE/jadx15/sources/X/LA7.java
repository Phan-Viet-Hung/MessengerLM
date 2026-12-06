package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LA7 extends Drawable {
    public int A00;
    public int A01;
    public int A02;
    public Paint A03;
    public Path A04;
    public boolean A05;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        if (getBounds().isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipOutPath(this.A04);
        canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), AbstractC1600L6t.A01(AbstractC1604L6x.A04(this)), this.A03);
        canvas.restoreToCount(iSave);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LA7) {
                LA7 la7 = (LA7) obj;
                if (this.A02 != la7.A02 || this.A00 != la7.A00 || this.A01 != la7.A01 || this.A05 != la7.A05) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, ((((this.A02 * 31) + this.A00) * 31) + this.A01) * 31);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        float f;
        float f2;
        csz.A0n(rect);
        float fWidth = rect.width();
        float fHeight = rect.height();
        int i = this.A02;
        int i2 = this.A00;
        boolean z = this.A05;
        boolean zA0p = 002.A0p((fHeight > fWidth ? 1 : (fHeight == fWidth ? 0 : -1)));
        if (zA0p) {
            f = fWidth / 2.0f;
            f2 = fHeight - fWidth;
        } else {
            f = fHeight / 2.0f;
            f2 = fWidth - fHeight;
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
        Path path = this.A04;
        path.reset();
        path.addCircle(rect.left + f5, rect.top + f8, f, Path.Direction.CW);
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
