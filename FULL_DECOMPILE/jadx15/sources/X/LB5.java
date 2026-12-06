package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.style.DynamicDrawableSpan;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LB5 extends ImageSpan {
    public final C5229Mk8 A00;
    public final 0V3 A01;
    public final int A02;
    public final Bitmap A03;
    public final Paint A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LB5(Context context, Bitmap bitmap, C5229Mk8 c5229Mk8, Integer num, float f, int i) {
        super(context, bitmap, 0);
        csz.A0n(context);
        csz.A0o(bitmap);
        this.A03 = bitmap;
        this.A02 = i;
        this.A00 = c5229Mk8;
        this.A01 = 0Uz.A01(C6563NMl.A03(context, 163));
        Paint paintA0F = AbstractC1600L6t.A0F(2);
        paintA0F.setColorFilter(iOS.A00(num, f));
        this.A04 = paintA0F;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        csz.A0n(canvas);
        csz.A0o(charSequence);
        csz.A0l(paint);
        C5229Mk8 c5229Mk8 = this.A00;
        if (c5229Mk8 != null) {
            RectF rectFA02 = C5229Mk8.A02(C5229Mk8.A01(paint, c5229Mk8, charSequence, i, i2), c5229Mk8);
            int iSave = canvas.save();
            try {
                canvas.translate(f, i4);
                canvas.drawBitmap(this.A03, (Rect) null, rectFA02, this.A04);
                return;
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        try {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int iHeight = i4 - getDrawable().getBounds().bottom;
            int i6 = ((DynamicDrawableSpan) this).mVerticalAlignment;
            if (i6 == 0) {
                iHeight += fontMetricsInt.bottom;
            } else if (i6 == 2) {
                int i7 = fontMetricsInt.top;
                int i8 = fontMetricsInt.bottom;
                iHeight = (((i7 - i8) / 2) + (i4 + i8)) - (getDrawable().getBounds().height() / 2);
            }
            canvas.translate(f, iHeight + this.A02);
            getDrawable().setColorFilter(this.A04.getColorFilter());
            getDrawable().draw(canvas);
        } finally {
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        csz.A0n(paint);
        C5229Mk8 c5229Mk8 = this.A00;
        if (c5229Mk8 != null) {
            return c5229Mk8.A03(paint, charSequence, i, i2, fontMetricsInt);
        }
        int size = super.getSize(paint, charSequence, i, i2, fontMetricsInt);
        if (fontMetricsInt == null || ((DynamicDrawableSpan) this).mVerticalAlignment != 0) {
            return size;
        }
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        fontMetricsInt.descent = Math.max(fontMetricsInt.descent, fontMetricsInt2.descent);
        fontMetricsInt.bottom = Math.max(fontMetricsInt.bottom, fontMetricsInt2.bottom);
        return size;
    }
}
