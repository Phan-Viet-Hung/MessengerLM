package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAP extends Drawable {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Paint A03;
    public final Rect A04;

    public LAP(int i, int i2, int i3) {
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        Paint paintA0A = AbstractC1601L6u.A0A();
        AbstractC1600L6t.A1J(paintA0A);
        this.A03 = paintA0A;
        this.A04 = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        float f2;
        csz.A0n(canvas);
        Rect rect = this.A04;
        rect.set(getBounds());
        int i = this.A01;
        boolean zA0n = 002.A0n(i);
        int i2 = this.A00;
        boolean z = i2 != 0;
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f3 = iWidth / 2.0f;
        float f4 = iHeight / 2.0f;
        if (zA0n && z) {
            f2 = this.A02;
            f = f2 * 3.0f;
        } else {
            f = this.A02;
            f2 = f;
        }
        float f5 = f / 2.0f;
        if (iWidth > iHeight) {
            iWidth = iHeight;
        }
        float f6 = (iWidth / 2.0f) - f5;
        if (zA0n) {
            Paint paint = this.A03;
            paint.setColor(i);
            paint.setStrokeWidth(z ? f2 * 3.0f : f2);
            canvas.drawCircle(f3, f4, f6, paint);
        }
        if (z) {
            Paint paint2 = this.A03;
            paint2.setColor(i2);
            paint2.setStrokeWidth(f2);
            canvas.drawCircle(f3, f4, f6, paint2);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LAP) {
                LAP lap = (LAP) obj;
                if (this.A00 != lap.A00 || this.A02 != lap.A02 || this.A01 != lap.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int hashCode() {
        return (((this.A00 * 31) + this.A02) * 31) + this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A03.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A03.setColorFilter(colorFilter);
    }

    public LAP() {
        this(0, 0, 0);
    }
}
