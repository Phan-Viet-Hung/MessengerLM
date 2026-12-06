package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.shapes.Shape;

/* JADX INFO: renamed from: X.LAl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1695LAl extends Shape {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Paint A04;
    public RectF A05;

    @Override // android.graphics.drawable.shapes.Shape
    public void draw(Canvas canvas, Paint paint) {
        csz.A0q(canvas, 0);
        float fMin = (Math.min(getWidth(), getHeight()) - this.A01) / 2.0f;
        if (fMin > 0.0f) {
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            RectF rectF = this.A05;
            rectF.set(width - fMin, height - fMin, width + fMin, height + fMin);
            Paint paint2 = this.A04;
            paint2.setColor(this.A03);
            canvas.drawArc(rectF, 135.0f, 270.0f, false, paint2);
            float fA02 = 1Zw.A02(this.A00) * 270.0f;
            if (fA02 > 0.0f) {
                paint2.setColor(this.A02);
                canvas.drawArc(rectF, 135.0f, fA02, false, paint2);
            }
        }
    }
}
