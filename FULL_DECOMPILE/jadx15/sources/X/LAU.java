package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAU extends Drawable implements 66x {
    public int A00;
    public Paint A01;

    /* JADX INFO: renamed from: Dxr, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(66x r4) {
        csz.A0q(r4, 0);
        return (r4 instanceof LAU) && this.A00 == ((LAU) r4).A00;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), AbstractC1600L6t.A01(AbstractC1604L6x.A04(this)), this.A01);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
