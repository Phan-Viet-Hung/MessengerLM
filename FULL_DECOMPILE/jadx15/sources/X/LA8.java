package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LA8 extends Drawable {
    public final Paint A00;
    public final Path A01;
    public final RectF A02;
    public final Float A03;

    public LA8(Float f, float f2, int i) {
        this.A03 = f;
        Paint paintA0E = AbstractC1600L6t.A0E();
        paintA0E.setAntiAlias(true);
        AbstractC1601L6u.A1A(i, paintA0E);
        paintA0E.setStrokeWidth(f2);
        this.A00 = paintA0E;
        this.A01 = AbstractC1600L6t.A0G();
        this.A02 = AbstractC1600L6t.A0H();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Integer numValueOf;
        csz.A0n(canvas);
        Rect rectA0L = 18k.A0L(this);
        Float f = this.A03;
        if (f != null) {
            float fFloatValue = f.floatValue();
            RectF rectF = this.A02;
            rectF.set(rectA0L);
            Path path = this.A01;
            path.reset();
            path.addRoundRect(rectF, fFloatValue, fFloatValue, Path.Direction.CW);
            int iSave = canvas.save();
            canvas.clipPath(path);
            numValueOf = Integer.valueOf(iSave);
        } else {
            numValueOf = null;
        }
        canvas.drawLine(rectA0L.left, rectA0L.top, rectA0L.right, rectA0L.bottom, this.A00);
        if (numValueOf != null) {
            canvas.restoreToCount(numValueOf.intValue());
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Drawable")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A00.setColorFilter(colorFilter);
    }
}
