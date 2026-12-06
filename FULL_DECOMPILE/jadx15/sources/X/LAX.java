package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAX extends Drawable implements 66x {
    public float A00;
    public int A01;
    public int A02;
    public Paint A03;
    public Paint A04;
    public float[] A05;
    public int[] A06;

    public boolean Dxr(66x r2) {
        csz.A0n(r2);
        return equals(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        Paint paint = this.A03;
        if (paint != null) {
            RectF rectF = new RectF(getBounds());
            float f = this.A00;
            float[] fArr = this.A05;
            int length = fArr.length - 1;
            for (int i = 0; i < length; i++) {
                f += fArr[i];
            }
            int i2 = this.A02;
            for (int i3 = 0; i3 < i2; i3++) {
                paint.setColor(this.A06[i3]);
                canvas.drawRoundRect(rectF, f, f, paint);
                float f2 = this.A05[i3];
                f -= f2;
                rectF.inset(f2, f2);
                canvas.drawRoundRect(rectF, f, f, this.A04);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LAX) {
                LAX lax = (LAX) obj;
                if (!Arrays.equals(this.A05, lax.A05) || !Arrays.equals(this.A06, lax.A06) || this.A01 != lax.A01 || this.A00 != lax.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int hashCode() {
        return (((4HW.A06(Integer.valueOf(this.A01), Integer.valueOf(this.A02), Float.valueOf(this.A00)) * 31) + Arrays.hashCode(this.A05)) * 31) + Arrays.hashCode(this.A06);
    }

    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        csz.A0n(obj);
        return equals(obj);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A03;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.A03;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }
}
