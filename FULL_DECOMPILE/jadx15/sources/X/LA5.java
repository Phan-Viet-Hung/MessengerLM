package X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LA5 extends Drawable {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public Paint A09;
    public RectF A0A;
    public List A0B;
    public List A0C;
    public boolean A0D;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws 0S4 {
        csz.A0n(canvas);
        float fExactCenterY = getBounds().exactCenterY();
        float f = this.A01;
        float f2 = f / 2.0f;
        int i = 0;
        for (Object obj : this.A0C) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            float fA02 = 18k.A02(obj);
            float f3 = i * (this.A00 + f);
            boolean z = this.A0D;
            Rect bounds = getBounds();
            float f4 = z ? (bounds.right - f3) - f : bounds.left + f3;
            float f5 = this.A03;
            float f6 = (f5 + (fA02 * (this.A02 - f5))) / 2.0f;
            RectF rectF = this.A0A;
            rectF.set(f4, fExactCenterY - f6, f + f4, f6 + fExactCenterY);
            int i3 = i < this.A07 ? this.A06 : this.A08;
            Paint paint = this.A09;
            paint.setColor(i3);
            paint.setAlpha((Color.alpha(i3) * this.A04) / 255);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            i = i2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0q(rect, 0);
        super.onBoundsChange(rect);
        List list = this.A0B;
        float fWidth = rect.width();
        float f = this.A01;
        float f2 = this.A00;
        List listA03 = list;
        csz.A0q(list, 0);
        int i = (int) (((fWidth + f2) + 1.0f) / (f + f2));
        if (list.size() > i) {
            if (i < 0) {
                i = 0;
            }
            listA03 = C3587LvU.A03(list, i);
        }
        this.A0C = listA03;
        this.A07 = list.isEmpty() ? 0 : AbstractC1600L6t.A05((this.A05 * this.A0C.size()) / list.size());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A04 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A09.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
