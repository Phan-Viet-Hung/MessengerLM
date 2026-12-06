package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAA extends Drawable {
    public float A00;
    public int A01;
    public final Paint A03 = AbstractC1600L6t.A0F(5);
    public final Path A04 = AbstractC1600L6t.A0G();
    public boolean A02 = true;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave;
        csz.A0q(canvas, 0);
        if (this.A02) {
            Path path = this.A04;
            path.reset();
            float f = this.A00 * 2.0f;
            RectF rectF = new RectF(0.0f, 0.0f, f, f);
            path.setFillType(Path.FillType.EVEN_ODD);
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, this.A00);
            path.arcTo(rectF, 180.0f, 90.0f, true);
            path.lineTo(0.0f, 0.0f);
            path.close();
            this.A02 = false;
        }
        Rect rectA0L = 18k.A0L(this);
        if ((this.A01 & 1) == 0) {
            iSave = canvas.save();
            try {
                canvas.translate(rectA0L.left, rectA0L.top);
                canvas.drawPath(this.A04, this.A03);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
        if ((this.A01 & 8) == 0) {
            int iSave2 = canvas.save();
            canvas.translate(rectA0L.right, rectA0L.bottom);
            canvas.rotate(180.0f);
            canvas.drawPath(this.A04, this.A03);
            canvas.restoreToCount(iSave2);
        }
        if ((this.A01 & 4) == 0) {
            int iSave3 = canvas.save();
            canvas.translate(rectA0L.left, rectA0L.bottom);
            canvas.rotate(270.0f);
            canvas.drawPath(this.A04, this.A03);
            canvas.restoreToCount(iSave3);
        }
        if ((this.A01 & 2) == 0) {
            iSave = canvas.save();
            canvas.translate(rectA0L.right, rectA0L.top);
            canvas.rotate(90.0f);
            canvas.drawPath(this.A04, this.A03);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A03.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A03.setColorFilter(colorFilter);
    }
}
