package X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAQ extends Drawable {
    public ValueAnimator A00;
    public 7eu A01;
    public final ValueAnimator.AnimatorUpdateListener A02 = new L7F(this, 40);
    public final Paint A03;
    public final Matrix A04;
    public final Rect A05;

    public LAQ() {
        Paint paintA0E = AbstractC1600L6t.A0E();
        this.A03 = paintA0E;
        this.A05 = new Rect();
        this.A04 = new Matrix();
        paintA0E.setAntiAlias(true);
    }

    public static void A00(LAQ laq) {
        7eu r3;
        Shader radialGradient;
        Rect bounds = laq.getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (r3 = laq.A01) == null) {
            return;
        }
        int iRound = r3.A08;
        if (iRound <= 0) {
            iRound = Math.round(r3.A04 * iWidth);
        }
        int iRound2 = r3.A07;
        if (iRound2 <= 0) {
            iRound2 = Math.round(r3.A01 * iHeight);
        }
        if (r3.A0C != 1) {
            int i = r3.A06;
            if (i == 1 || i == 3) {
                iRound = 0;
            } else {
                iRound2 = 0;
            }
            radialGradient = new LinearGradient(0.0f, 0.0f, iRound, iRound2, r3.A0L, r3.A0K, Shader.TileMode.CLAMP);
        } else {
            radialGradient = new RadialGradient(iRound / 2.0f, iRound2 / 2.0f, (float) (((double) Math.max(iRound, iRound2)) / Math.sqrt(2.0d)), r3.A0L, r3.A0K, Shader.TileMode.CLAMP);
        }
        laq.A03.setShader(radialGradient);
    }

    public void A01() {
        7eu r0;
        ValueAnimator valueAnimator = this.A00;
        if (valueAnimator == null || valueAnimator.isStarted() || (r0 = this.A01) == null || !r0.A0H || getCallback() == null) {
            return;
        }
        0Hq.A00(this.A00);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fA00;
        if (this.A01 != null) {
            Paint paint = this.A03;
            if (paint.getShader() != null) {
                float fTan = (float) Math.tan(Math.toRadians(this.A01.A03));
                Rect rect = this.A05;
                float fHeight = rect.height() + (rect.width() * fTan);
                float fWidth = rect.width() + (fTan * rect.height());
                float fA01 = 0.0f;
                ValueAnimator valueAnimator = this.A00;
                float fA02 = valueAnimator != null ? 18k.A02(valueAnimator.getAnimatedValue()) : 0.0f;
                int i = this.A01.A06;
                if (i != 1) {
                    if (i == 2) {
                        fA01 = Dhj.A00(-fWidth, fWidth, fA02);
                    } else if (i != 3) {
                        fA01 = Dhj.A00(fWidth, -fWidth, fA02);
                    } else {
                        fA00 = Dhj.A00(-fHeight, fHeight, fA02);
                    }
                    fA00 = 0.0f;
                } else {
                    fA00 = Dhj.A00(fHeight, -fHeight, fA02);
                }
                Matrix matrix = this.A04;
                matrix.reset();
                matrix.setRotate(this.A01.A03, rect.width() / 2.0f, rect.height() / 2.0f);
                matrix.preTranslate(fA01, fA00);
                paint.getShader().setLocalMatrix(matrix);
                canvas.drawRect(rect, paint);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        7eu r1 = this.A01;
        if (r1 != null) {
            return (r1.A0I || r1.A0G) ? -3 : -1;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.A05.set(rect);
        A00(this);
        A01();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
