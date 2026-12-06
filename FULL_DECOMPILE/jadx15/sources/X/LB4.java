package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LB4 extends ImageSpan {
    public Bitmap A00;
    public Paint A01;

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        csz.A0q(canvas, 0);
        csz.A0l(paint);
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int i6 = i4 + paint.getFontMetricsInt().ascent;
            canvas.save();
            canvas.translate(f, i6);
            canvas.drawBitmap(this.A00, (Rect) null, new Rect(0, 0, AbstractC1601L6u.A02(drawable), drawable.getBounds().height()), this.A01);
            canvas.restore();
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        csz.A0q(paint, 0);
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        int iA02 = Dhg.A02(fontMetricsInt2.bottom - fontMetricsInt2.ascent, getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight());
        getDrawable().setBounds(0, fontMetricsInt2.ascent, iA02, fontMetricsInt2.bottom);
        return iA02;
    }
}
