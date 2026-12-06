package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAE extends Drawable {
    public Path A00;
    public final Paint A01;

    public LAE(float f) {
        Paint paintA0E = AbstractC1600L6t.A0E();
        this.A01 = paintA0E;
        AbstractC1601L6u.A1A(-16777216, paintA0E);
        paintA0E.setStrokeWidth(f);
        paintA0E.setAlpha(26);
        paintA0E.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        Path path = this.A00;
        if (path != null) {
            canvas.drawPath(path, this.A01);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        this.A00 = RMG.A00(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
