package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAG extends Drawable {
    public boolean A00;
    public Path A01;
    public final Paint A02;
    public final InterfaceC6733NTb A03;

    public LAG(int i) {
        Paint paintA0A = AbstractC1601L6u.A0A();
        paintA0A.setColor(i);
        this.A02 = paintA0A;
        this.A03 = new L8A(this, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path;
        csz.A0n(canvas);
        if (this.A00 || (path = this.A01) == null) {
            return;
        }
        canvas.drawPath(path, this.A02);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        this.A01 = RMG.A00(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
