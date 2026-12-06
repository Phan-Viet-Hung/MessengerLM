package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAI extends Drawable {
    public final iMU[] A00;
    public final Paint A01;
    public final RectF A02;

    public LAI() {
        Paint paintA0E = AbstractC1600L6t.A0E();
        paintA0E.setAntiAlias(true);
        AbstractC1600L6t.A1K(paintA0E);
        this.A01 = paintA0E;
        this.A00 = new iMU[3];
        this.A02 = AbstractC1600L6t.A0H();
    }

    public final void A00(float f, float f2, float f3, float f4, int i, float f5, int i2, float f6) {
        float f7 = f6;
        if (i < 0 || i >= 3) {
            return;
        }
        iMU[] imuArr = this.A00;
        iMU imu = imuArr[i];
        if (imu != null) {
            if (f >= 0.0f) {
                imu.A02 = f;
            }
            if (f2 >= 0.0f) {
                imu.A03 = f2;
            }
            if (f3 >= 0.0f) {
                imu.A04 = f3;
            }
            imu.A06 = i2;
            imu.A00 = f4;
            if (f5 > 0.0f) {
                imu.A01 = f5;
            }
            if (f6 != -1.0f) {
                imu.A05 = f7;
                return;
            }
            return;
        }
        float f8 = f >= 0.0f ? f : 0.0f;
        float f9 = f2 >= 0.0f ? f2 : 0.0f;
        float f10 = f3 >= 0.0f ? f3 : 0.0f;
        float f11 = f5 > 0.0f ? f5 : 1.0f;
        if (f6 == -1.0f) {
            f7 = 0.0f;
        }
        iMU imu2 = new iMU();
        imu2.A02 = f8;
        imu2.A03 = f9;
        imu2.A04 = f10;
        imu2.A06 = i2;
        imu2.A00 = f4;
        imu2.A01 = f11;
        imu2.A05 = f7;
        imuArr[i] = imu2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0q(canvas, 0);
        for (iMU imu : this.A00) {
            if (imu != null) {
                Paint paint = this.A01;
                paint.setColor(imu.A06);
                paint.setAlpha(Dhl.A00((int) (imu.A00 * 255.0f)));
                float f = imu.A04;
                float f2 = f * imu.A01;
                float f3 = imu.A05;
                float f4 = imu.A02;
                float f5 = imu.A03;
                int iSave = canvas.save();
                canvas.rotate(f3, f4, f5);
                try {
                    RectF rectF = this.A02;
                    rectF.set(imu.A02 - f, imu.A03 - f2, imu.A02 + f, imu.A03 + f2);
                    canvas.drawOval(rectF, paint);
                    canvas.restoreToCount(iSave);
                } catch (Throwable th) {
                    canvas.restoreToCount(iSave);
                    throw th;
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "PixelFormat.TRANSLUCENT", imports = {"android.graphics.PixelFormat"}))
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        super.onBoundsChange(rect);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
    }
}
