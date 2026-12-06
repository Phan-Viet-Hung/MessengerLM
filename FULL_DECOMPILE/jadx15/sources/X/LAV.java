package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAV extends Drawable implements 66x {
    public Bitmap A00;
    public Paint A01;
    public Rect A02;
    public C2423Lbk A03;

    /* JADX INFO: renamed from: Dxr, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(66x r4) {
        csz.A0q(r4, 0);
        return (r4 instanceof LAV) && csz.areEqual(this.A03, ((LAV) r4).A03);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        canvas.drawBitmap(this.A00, this.A02, getBounds(), this.A01);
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
