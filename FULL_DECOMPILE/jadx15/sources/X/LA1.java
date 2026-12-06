package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LA1 extends Drawable {
    public Paint A00;
    public Path A01;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        Path pathA0G = this.A01;
        if (pathA0G == null) {
            pathA0G = AbstractC1600L6t.A0G();
            this.A01 = pathA0G;
            float fCenterY = getBounds().centerY();
            float strokeWidth = this.A00.getStrokeWidth() / 2.0f;
            pathA0G.moveTo(getBounds().left + strokeWidth, fCenterY);
            pathA0G.lineTo(getBounds().right - strokeWidth, fCenterY);
        }
        canvas.drawPath(pathA0G, this.A00);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Drawable")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.A01 = null;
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
