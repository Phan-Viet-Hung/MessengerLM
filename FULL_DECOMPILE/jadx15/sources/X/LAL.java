package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAL extends Drawable {
    public final int A00;
    public final TextPaint A01;
    public final String A02;

    @NeverInline
    public LAL(String str, int i) {
        csz.A0n(str);
        this.A02 = str;
        this.A00 = i;
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(i);
        this.A01 = textPaint;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        float f = this.A00;
        TextPaint textPaint = this.A01;
        canvas.drawText(this.A02, 0.0f, AbstractC1600L6t.A00(f, textPaint.ascent() + textPaint.descent()), textPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A01.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
