package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBQ extends View {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public Paint A05;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        super.onDraw(canvas);
        float fA02 = AbstractC1600L6t.A02(this) / 2.0f;
        float fA03 = AbstractC1600L6t.A03(this) / 2.0f;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = f2 * 2.0f;
        float f4 = f - f3;
        float f5 = this.A01 - f3;
        Path pathA0G = AbstractC1600L6t.A0G();
        float f6 = f2 + (fA02 - (f / 2.0f));
        pathA0G.moveTo(f6, (0.07f * f5) + fA03);
        float f7 = f5 * 0.5f;
        pathA0G.lineTo(f6 + (0.317f * f4), fA03 + f7);
        pathA0G.lineTo(f6 + f4, fA03 - f7);
        canvas.drawPath(pathA0G, this.A05);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(-805702216);
        super.onSizeChanged(i, i2, i3, i4);
        float f = i / 2.0f;
        float f2 = i2 / 2.0f;
        Paint paint = this.A05;
        float f3 = this.A02 / 2.0f;
        float f4 = this.A01 / 2.0f;
        paint.setShader(new LinearGradient(f - f3, f2 - f4, f + f3, f2 + f4, this.A04, this.A03, Shader.TileMode.CLAMP));
        05s.A0C(-1143216257, iA06);
    }
}
