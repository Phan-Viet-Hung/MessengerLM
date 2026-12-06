package X;

import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: X.L8x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1656L8x extends Drawable implements Animatable {
    public static final TimeInterpolator A08;
    public static final TimeInterpolator A09;
    public static final ArgbEvaluator A0A = new ArgbEvaluator();
    public static final C1627L7u A0B;
    public boolean A00;
    public final Paint A01;
    public final float A02;
    public final ValueAnimator.AnimatorUpdateListener A03;
    public final ValueAnimator A04;
    public final RectF A05;
    public final L96 A06;
    public final float[] A07;

    static {
        C1627L7u c1627L7uAB3 = AbstractC1652L8t.A00(1f1.A02).AB3(0Rv.A15);
        A0B = c1627L7uAB3;
        A08 = new C1657L8y();
        A09 = new PathInterpolator(c1627L7uAB3.A00, c1627L7uAB3.A01, c1627L7uAB3.A02, c1627L7uAB3.A03);
    }

    public C1656L8x(L98 l98, MKS mks, MKS mks2, L96 l96, float[] fArr, float f, int i, int i2, boolean z) {
        float f2;
        float f3;
        csz.A0q(l96, 1);
        this.A06 = l96;
        ValueAnimator.AnimatorUpdateListener sze = new Sze(this, i2, 2);
        this.A03 = sze;
        Paint paintA0E = AbstractC1600L6t.A0E();
        this.A01 = paintA0E;
        this.A05 = AbstractC1600L6t.A0H();
        AbstractC1600L6t.A1K(paintA0E);
        paintA0E.setAntiAlias(true);
        this.A02 = f;
        this.A07 = fArr;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.A04 = valueAnimator;
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(sze);
        valueAnimator.setStartDelay(l98 == L98.A02 ? ((long) (i % l98.orderedElementCount)) * 200 : ((long) 1Zw.A04(i, 0, l98.orderedElementCount - 1)) * l98.staggerIntervalMs);
        valueAnimator.setDuration(l98.totalDurationMs);
        valueAnimator.setInterpolator(l98.interpolator);
        valueAnimator.setEvaluator(A0A);
        if (z) {
            f2 = mks2.A00;
            f3 = mks2.A01;
        } else {
            f2 = mks.A00;
            f3 = mks.A01;
        }
        float[] fArrA1b = AbstractC1600L6t.A1b(f2, 2);
        fArrA1b[1] = f3;
        valueAnimator.setFloatValues(fArrA1b);
        paintA0E.setColor(AbstractC1650L8r.A00(i2, f2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws 0Up {
        csz.A0q(canvas, 0);
        int iOrdinal = this.A06.ordinal();
        if (iOrdinal == 0) {
            RectF rectF = this.A05;
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, this.A01);
            return;
        }
        if (iOrdinal != 1) {
            throw 18k.A1A();
        }
        float[] fArr = this.A07;
        if (fArr != null) {
            Path pathA0G = AbstractC1600L6t.A0G();
            pathA0G.addRoundRect(this.A05, fArr, Path.Direction.CW);
            canvas.drawPath(pathA0G, this.A01);
        } else {
            RectF rectF2 = this.A05;
            float f = this.A02;
            canvas.drawRoundRect(rectF2, f, f, this.A01);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A04.isStarted();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        super.onBoundsChange(rect);
        this.A05.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A01;
        if (paint.getAlpha() != i) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (!z) {
            this.A04.pause();
        } else if (this.A00) {
            ValueAnimator valueAnimator = this.A04;
            if (valueAnimator.isPaused()) {
                valueAnimator.resume();
            } else if (!valueAnimator.isStarted()) {
                0Hq.A00(valueAnimator);
            }
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (MVS.A00) {
            return;
        }
        0Hq.A00(this.A04);
        this.A00 = true;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.A04.cancel();
        this.A00 = false;
    }
}
