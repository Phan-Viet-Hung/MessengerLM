package X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAO extends Drawable {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public Paint A05;
    public Path A06;
    public List A07;

    private final int A00(float f) {
        int i = this.A04;
        float fAlpha = Color.alpha(i);
        float f2 = (-f) / this.A03;
        float fAbs = Math.abs(f2) / ((float) Math.sqrt(2.0d));
        float f3 = 1.0f / ((0.3275911f * fAbs) + 1.0f);
        float fExp = 1.0f - ((((((((((1.0614054f * f3) - 1.4531521f) * f3) + 1.4214138f) * f3) - 0.28449672f) * f3) + 0.2548296f) * f3) * ((float) Math.exp((-fAbs) * fAbs)));
        return 1xk.A06(i, Dhg.A02(fAlpha, (f2 >= 0.0f ? fExp + 1.0f : 1.0f - fExp) / 2.0f));
    }

    public static final void A01(RectF rectF, List list, int[] iArr, float f, float f2, float f3, float f4) {
        if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            return;
        }
        LinearGradient linearGradient = new LinearGradient(f, f2, f3, f4, iArr, MV9.A00, Shader.TileMode.CLAMP);
        C4312MKj c4312MKj = new C4312MKj();
        c4312MKj.A01 = rectF;
        c4312MKj.A02 = linearGradient;
        c4312MKj.A00 = -16777216;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c4312MKj);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        if (this.A07.isEmpty()) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.A06, Region.Op.DIFFERENCE);
        for (C4312MKj c4312MKj : this.A07) {
            Paint paint = this.A05;
            paint.setShader(c4312MKj.A02);
            paint.setColor(c4312MKj.A00);
            canvas.drawRect(c4312MKj.A01, paint);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        QJa qJaA0z;
        csz.A0q(rect, 0);
        super.onBoundsChange(rect);
        if (rect.isEmpty()) {
            qJaA0z = QJa.A00;
        } else {
            RectF rectF = new RectF(rect);
            RectF rectF2 = new RectF(rectF);
            float f = this.A01;
            rectF2.inset(f, f);
            float fMin = Math.min(this.A00, Math.min(rectF2.width(), rectF2.height()) / 2.0f);
            if (fMin < 0.0f) {
                fMin = 0.0f;
            }
            float f2 = rectF2.left + fMin;
            float f3 = rectF2.top + fMin;
            float f4 = rectF2.right - fMin;
            float f5 = rectF2.bottom - fMin;
            Path path = this.A06;
            path.reset();
            RectF rectF3 = new RectF(rectF2);
            rectF3.offset(0.0f, -this.A02);
            path.addRoundRect(rectF3, fMin, fMin, Path.Direction.CW);
            qJaA0z = 001.A0z();
            Boolean boolA0M = 001.A0M();
            int i = 0;
            Iterator it = Arrays.asList(new 02y(boolA0M, boolA0M), 02y.A00(false, boolA0M), 02y.A00(boolA0M, false), new 02y(false, false)).iterator();
            while (it.hasNext()) {
                02y r2 = 18k.A1B(it);
                boolean zA1V = 001.A1V(r2.first);
                boolean zA1V2 = 001.A1V(r2.second);
                float f6 = f4;
                if (zA1V) {
                    f6 = f2;
                }
                float f7 = f5;
                if (zA1V2) {
                    f7 = f3;
                }
                float f8 = zA1V ? rectF.left : rectF.right;
                float f9 = zA1V2 ? rectF.top : rectF.bottom;
                float f10 = fMin + f;
                float[] fArr = MV9.A00;
                int[] iArr = new int[16];
                do {
                    iArr[i] = A00((fArr[i] * f10) - fMin);
                    i++;
                } while (i < 16);
                RectF rectF4 = new RectF(Math.min(f6, f8), Math.min(f7, f9), Math.max(f6, f8), Math.max(f7, f9));
                RadialGradient radialGradient = new RadialGradient(f6, f7, f10, iArr, fArr, Shader.TileMode.CLAMP);
                C4312MKj c4312MKj = new C4312MKj();
                c4312MKj.A01 = rectF4;
                c4312MKj.A02 = radialGradient;
                c4312MKj.A00 = -16777216;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                qJaA0z.add(c4312MKj);
                i = 0;
            }
            float f11 = f + fMin;
            float[] fArr2 = MV9.A00;
            int[] iArr2 = new int[16];
            do {
                iArr2[i] = A00(f - (fArr2[i] * f11));
                i++;
            } while (i < 16);
            A01(new RectF(f2, rectF.top, f4, f3), qJaA0z, iArr2, 0.0f, rectF.top, 0.0f, f3);
            A01(new RectF(f2, f5, f4, rectF.bottom), qJaA0z, iArr2, 0.0f, rectF.bottom, 0.0f, f5);
            A01(new RectF(rectF.left, f3, f2, f5), qJaA0z, iArr2, rectF.left, 0.0f, f2, 0.0f);
            A01(new RectF(f4, f3, rectF.right, f5), qJaA0z, iArr2, rectF.right, 0.0f, f4, 0.0f);
            if (f4 > f2 && f5 > f3) {
                RectF rectF5 = new RectF(f2, f3, f4, f5);
                int iA00 = A00(-fMin);
                C4312MKj c4312MKj2 = new C4312MKj();
                c4312MKj2.A01 = rectF5;
                c4312MKj2.A02 = null;
                c4312MKj2.A00 = iA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                qJaA0z.add(c4312MKj2);
            }
        }
        this.A07 = qJaA0z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
