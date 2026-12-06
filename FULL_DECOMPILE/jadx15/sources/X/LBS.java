package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBS extends View {
    public float A00;
    public int A01;
    public LinearGradient A02;
    public Matrix A03;
    public Paint A04;
    public Drawable A05;
    public Integer A06;
    public boolean A07;
    public int[] A08;

    public final void A00() {
        Drawable drawable = this.A05;
        if (drawable != null) {
            drawable.setColorFilter(null);
        }
        this.A05 = null;
        this.A01 = 0;
        this.A08 = new int[0];
        this.A06 = null;
        this.A07 = false;
        this.A00 = 0.0f;
        this.A02 = null;
        this.A04.setShader(null);
        invalidate();
    }

    public final void A01() {
        this.A07 = true;
        Integer num = this.A06;
        if (num != null) {
            int iIntValue = num.intValue();
            Drawable drawable = this.A05;
            if (drawable != null) {
                AbstractC1602L6v.A1A(drawable, iIntValue);
            }
        }
        this.A00 = 0.0f;
        this.A02 = null;
        this.A04.setShader(null);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        csz.A0n(canvas);
        super.onDraw(canvas);
        Drawable drawable = this.A05;
        if (drawable != null) {
            if (this.A07) {
                drawable.draw(canvas);
                return;
            }
            if (this.A02 == null && (i = this.A01) > 0) {
                int[] iArr = this.A08;
                if (iArr.length != 0) {
                    this.A02 = new LinearGradient(0.0f, 0.0f, i, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
                }
            }
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, AbstractC1600L6t.A02(this), AbstractC1600L6t.A03(this), null);
            drawable.draw(canvas);
            Matrix matrix = this.A03;
            matrix.setTranslate(this.A00 - this.A01, 0.0f);
            LinearGradient linearGradient = this.A02;
            if (linearGradient != null) {
                linearGradient.setLocalMatrix(matrix);
            }
            Paint paint = this.A04;
            paint.setShader(this.A02);
            canvas.drawRect(0.0f, 0.0f, AbstractC1600L6t.A02(this), AbstractC1600L6t.A03(this), paint);
            canvas.restoreToCount(iSaveLayer);
        }
    }
}
