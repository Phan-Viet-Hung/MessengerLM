package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.TypedValue;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAC extends Drawable {
    public final float A00;
    public final float A01;
    public final Context A02;
    public final Bitmap A03;
    public final Paint A04;
    public final Paint A05;
    public final TextPaint A06;
    public final String A07;

    public LAC(Context context, Bitmap bitmap, String str, float f, float f2, int i, int i2, boolean z) {
        float fA00;
        StringBuilder sbA0w;
        csz.A0g(str);
        this.A02 = context;
        this.A03 = bitmap;
        this.A01 = f;
        Paint paintA0E = AbstractC1600L6t.A0E();
        paintA0E.setAntiAlias(true);
        AbstractC1600L6t.A1K(paintA0E);
        paintA0E.setColor(i2);
        this.A04 = paintA0E;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(i);
        2RE r4 = AbstractC1600L6t.A0r().G1M(MGV.A0k);
        textPaint.setTypeface(Typeface.create(Typeface.create(((5b6) r4.A04).getValue(), 0), MQd.A00(r4.A03), false));
        textPaint.setTextSize(TypedValue.applyDimension(2, r4.A00, 7Bs.A0D(context)));
        textPaint.setLetterSpacing(r4.A01);
        this.A06 = textPaint;
        Paint paintA0E2 = AbstractC1600L6t.A0E();
        paintA0E2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        this.A05 = paintA0E2;
        if (str.length() > 16 && z) {
            int layoutDirection = 18l.A09(context).getLayoutDirection();
            String strSubstring = str.substring(0, 16);
            if (layoutDirection == 0) {
                sbA0w = 001.A0u(strSubstring);
                sbA0w.append("...");
            } else {
                sbA0w = 001.A0w("...", strSubstring);
            }
            str = sbA0w.toString();
        }
        this.A07 = str;
        csz.A0o(context);
        float fA01 = 12.0f * 18m.A00(context);
        this.A00 = fA01;
        int width = bitmap != null ? bitmap.getWidth() : 0;
        float fMeasureText = textPaint.measureText(str);
        if (width <= 0 || fMeasureText <= 0.0f) {
            fA00 = 0.0f;
        } else {
            csz.A0o(context);
            fA00 = 2.0f * 18m.A00(context);
        }
        csz.A0o(context);
        float fA02 = (f * 18m.A00(context) * 2.0f) + width + fA00 + fMeasureText;
        Rect rect = new Rect();
        int length = str.length();
        textPaint.getTextBounds(str, 0, length, rect);
        float fMax = Math.max(length == 0 ? 0.0f : rect.height(), bitmap == null ? 0.0f : fA01);
        csz.A0o(context);
        setBounds(0, 0, 20T.A01(fA02), 20T.A01(fMax + (2.0f * f2 * 18m.A00(context))));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        float fA02 = AbstractC1601L6u.A02(this);
        float fHeight = getBounds().height();
        float f = fHeight / 2.0f;
        canvas.drawRoundRect(0.0f, 0.0f, fA02, fHeight, f, f, this.A04);
        String str = this.A07;
        boolean zA0p = 002.A0p(str.length());
        float f2 = this.A01;
        Context context = this.A02;
        csz.A0o(context);
        float fA00 = f2 * 18m.A00(context);
        int iSave = canvas.save();
        float fA01 = 0.0f;
        canvas.translate(fA00, 0.0f);
        try {
            Bitmap bitmap = this.A03;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, (fHeight - this.A00) / 2.0f, this.A05);
                float width = bitmap.getWidth();
                if (zA0p) {
                    csz.A0o(context);
                    fA01 = (2.0f * 18m.A00(context)) + width;
                    TextPaint textPaint = this.A06;
                    canvas.drawText(str, fA01, f - ((textPaint.getFontMetrics().ascent + textPaint.getFontMetrics().descent) / 2.0f), textPaint);
                }
            } else if (zA0p) {
                TextPaint textPaint2 = this.A06;
                canvas.drawText(str, fA01, f - ((textPaint2.getFontMetrics().ascent + textPaint2.getFontMetrics().descent) / 2.0f), textPaint2);
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
