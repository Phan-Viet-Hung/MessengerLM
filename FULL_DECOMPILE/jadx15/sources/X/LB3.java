package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LB3 extends ImageSpan {
    public int A00;

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        csz.A0n(canvas);
        csz.A0l(paint);
        canvas.save();
        canvas.translate(f + this.A00, (((paint.getFontMetrics().ascent + paint.getFontMetrics().descent) / 2.0f) + i4) - getDrawable().getBounds().exactCenterY());
        getDrawable().draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        csz.A0n(paint);
        return getDrawable().getBounds().right + (this.A00 * 2);
    }
}
