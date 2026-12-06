package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Choreographer;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBR extends View {
    public float A00;
    public float A01;
    public Paint A02;
    public Choreographer.FrameCallback A03;
    public int[] A04;

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-2024773579);
        super.onAttachedToWindow();
        Choreographer.getInstance().postFrameCallback(this.A03);
        05s.A0C(1779565451, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(621901588);
        Choreographer.getInstance().removeFrameCallback(this.A03);
        super.onDetachedFromWindow();
        05s.A0C(1309855078, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        if (this.A04.length >= 3) {
            float fA02 = AbstractC1600L6t.A02(this);
            float fA03 = AbstractC1600L6t.A03(this);
            float f = this.A00;
            canvas.drawRoundRect(0.0f, 0.0f, fA02, fA03, f, f, this.A02);
        }
    }
}
