package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.TypedValue;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAB extends Drawable {
    public final float A00;
    public final Context A01;
    public final Paint A02;
    public final Rect A03;
    public final TextPaint A04;
    public final String A05;

    public LAB(Context context, String str, int i, int i2) {
        csz.A0q(context, 0);
        csz.A0g(str);
        this.A01 = context;
        this.A05 = str;
        Paint paintA0E = AbstractC1600L6t.A0E();
        paintA0E.setAntiAlias(true);
        AbstractC1600L6t.A1K(paintA0E);
        paintA0E.setColor(i2);
        this.A02 = paintA0E;
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTypeface(Typeface.create("sans-serif", 0));
        textPaint.setColor(i);
        textPaint.setTextSize(TypedValue.applyDimension(2, 12.0f, 7Bs.A0D(context)));
        this.A04 = textPaint;
        Rect rect = new Rect();
        this.A03 = rect;
        textPaint.getTextBounds(str, 0, str.length(), rect);
        this.A00 = textPaint.measureText(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        canvas.drawCircle(AbstractC1601L6u.A02(this) / 2.0f, getBounds().height() / 2.0f, AbstractC1601L6u.A02(this) / 2.0f, this.A02);
        canvas.drawText(this.A05, (AbstractC1601L6u.A02(this) / 2.0f) - (this.A00 / 2.0f), (getBounds().height() / 2.0f) + (this.A03.height() / 2.0f), this.A04);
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
