package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBU extends View {
    public float A00;
    public float A01;
    public LinearGradient A02;
    public Matrix A03;
    public Paint A04;
    public String A05;
    public int[] A06;

    public static void A00(Object obj) {
        LBU lbu = (LBU) obj;
        lbu.A05 = "";
        lbu.A06 = new int[0];
        lbu.A00 = 0.0f;
        lbu.A02 = null;
        lbu.A01 = 0.0f;
        lbu.A04.setShader(null);
        lbu.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        super.onDraw(canvas);
        if (this.A02 == null) {
            float f = this.A01;
            if (f > 0.0f) {
                int[] iArr = this.A06;
                if (iArr.length != 0) {
                    this.A02 = new LinearGradient(0.0f, 0.0f, f, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
                }
            }
        }
        Matrix matrix = this.A03;
        matrix.setTranslate(this.A00 - this.A01, 0.0f);
        LinearGradient linearGradient = this.A02;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
        Paint paint = this.A04;
        paint.setShader(this.A02);
        canvas.drawText(this.A05, 0.0f, (AbstractC1600L6t.A03(this) / 2.0f) - ((paint.getFontMetrics().ascent + paint.getFontMetrics().descent) / 2.0f), paint);
    }
}
