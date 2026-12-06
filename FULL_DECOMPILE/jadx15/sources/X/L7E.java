package X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class L7E extends Drawable {
    public Function0 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public float A04;
    public int A05;
    public ColorFilter A06;
    public final Paint A07;
    public final Paint A08;
    public final Paint A09;
    public final Paint A0A;
    public final Runnable A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final RectF A0G;
    public final boolean A0H;

    public L7E(1PW r6, boolean z) {
        csz.A0q(r6, 0);
        this.A0H = z;
        this.A0C = 2J6.A00(r6, 2J6.A0d(52));
        this.A0F = 2J6.A00(r6, Fv3.A04(z ? 48 : 36));
        int iA00 = 2J6.A00(r6, 2J6.A0d(3));
        this.A0E = 2J6.A00(r6, 2J6.A0I());
        this.A0D = 2J6.A00(r6, 2J6.A06());
        this.A0G = AbstractC1600L6t.A0H();
        this.A00 = L7B.A06(164);
        this.A0B = new B48(this);
        this.A05 = 255;
        Paint paintA0E = AbstractC1600L6t.A0E();
        paintA0E.setColor(Color.argb(97, 0, 0, 0));
        AbstractC1600L6t.A1K(paintA0E);
        this.A07 = paintA0E;
        Paint paintA0E2 = AbstractC1600L6t.A0E();
        paintA0E2.setColor(Color.argb(74, 255, 255, 255));
        Paint.Style style = Paint.Style.STROKE;
        paintA0E2.setStyle(style);
        float f = iA00;
        paintA0E2.setStrokeWidth(f);
        this.A0A = paintA0E2;
        Paint paintA0E3 = AbstractC1600L6t.A0E();
        paintA0E3.setColor(-1);
        paintA0E3.setStyle(style);
        paintA0E3.setStrokeWidth(f);
        paintA0E3.setStrokeCap(Paint.Cap.ROUND);
        this.A08 = paintA0E3;
        Paint paintA0E4 = AbstractC1600L6t.A0E();
        paintA0E4.setColor(-1);
        AbstractC1600L6t.A1K(paintA0E4);
        this.A09 = paintA0E4;
    }

    public float A00() {
        return this.A04;
    }

    public void A01(float f) {
        this.A04 = f;
    }

    public final void A02(boolean z) {
        if (this.A01 != z) {
            this.A01 = z;
            if (!z) {
                unscheduleSelf(this.A0B);
                this.A03 = false;
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0q(canvas, 0);
        float fCenterX = getBounds().centerX();
        float fCenterY = getBounds().centerY();
        canvas.drawCircle(fCenterX, fCenterY, this.A0C * 0.5f, this.A07);
        float f = this.A0F * 0.5f;
        if (this.A01) {
            canvas.drawCircle(fCenterX, fCenterY, f, this.A0A);
            RectF rectF = this.A0G;
            rectF.set(fCenterX - f, fCenterY - f, fCenterX + f, f + fCenterY);
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean zA1b = 18m.A1b(this.A00);
            canvas.drawArc(rectF, zA1b ? ((jUptimeMillis % 1000) / 1000.0f) * 360.0f : 270.0f, 90.0f, false, this.A08);
            if (zA1b && !this.A03) {
                this.A03 = true;
                scheduleSelf(this.A0B, jUptimeMillis + 16);
            }
        } else if (A00() >= 1.0f) {
            canvas.drawCircle(fCenterX, fCenterY, f, this.A08);
        } else {
            canvas.drawCircle(fCenterX, fCenterY, f, this.A0A);
            if (A00() >= 0.0f) {
                RectF rectF2 = this.A0G;
                rectF2.set(fCenterX - f, fCenterY - f, fCenterX + f, f + fCenterY);
                canvas.drawArc(rectF2, 270.0f, 360.0f * A00(), false, this.A08);
            }
        }
        if (this.A0H) {
            float f2 = this.A0E * 0.5f;
            float f3 = this.A0D;
            canvas.drawRoundRect(fCenterX - f2, fCenterY - f2, f2 + fCenterX, fCenterY + f2, f3, f3, this.A09);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A0C;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A0C;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.A02) {
            A02(002.A0o(i));
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.A05 != i) {
            this.A05 = i;
            Paint paint = this.A07;
            csz.A0n(paint);
            paint.setAlpha(i);
            Paint paint2 = this.A0A;
            csz.A0n(paint2);
            paint2.setAlpha(i);
            Paint paint3 = this.A08;
            csz.A0n(paint3);
            paint3.setAlpha(i);
            Paint paint4 = this.A09;
            csz.A0n(paint4);
            paint4.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (csz.areEqual(this.A06, colorFilter)) {
            return;
        }
        this.A06 = colorFilter;
        Paint paint = this.A07;
        csz.A0n(paint);
        paint.setColorFilter(colorFilter);
        Paint paint2 = this.A0A;
        csz.A0n(paint2);
        paint2.setColorFilter(colorFilter);
        Paint paint3 = this.A08;
        csz.A0n(paint3);
        paint3.setColorFilter(colorFilter);
        Paint paint4 = this.A09;
        csz.A0n(paint4);
        paint4.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
