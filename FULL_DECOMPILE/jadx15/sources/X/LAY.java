package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAY extends Drawable implements 66x {
    public final Paint A00;
    public final int[] A01;
    public final Path[] A02;

    public LAY(int[] iArr, int i) {
        Paint paintA0F = AbstractC1600L6t.A0F(5);
        this.A00 = paintA0F;
        this.A02 = new Path[]{AbstractC1600L6t.A0G(), AbstractC1600L6t.A0G(), AbstractC1600L6t.A0G(), AbstractC1600L6t.A0G()};
        paintA0F.setColor(i);
        this.A01 = iArr;
    }

    /* JADX INFO: renamed from: Dxr, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(66x r7) {
        csz.A0q(r7, 0);
        if (!equals(r7)) {
            if (r7 instanceof LAY) {
                int[] iArr = this.A01;
                int i = iArr[0];
                LAY lay = (LAY) r7;
                int[] iArr2 = lay.A01;
                if (i != iArr2[0] || iArr[1] != iArr2[1] || iArr[2] != iArr2[2] || iArr[3] != iArr2[3] || this.A00.getColor() != lay.A00.getColor()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0q(canvas, 0);
        Rect rectA0L = 18k.A0L(this);
        canvas.save();
        canvas.translate(rectA0L.left, rectA0L.top);
        Path[] pathArr = this.A02;
        AbstractC1605L6y.A08(canvas, this.A00, pathArr[0], rectA0L, pathArr);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        Path[] pathArr = this.A02;
        int length = pathArr.length;
        for (int i = 0; i < length; i++) {
            Path path = pathArr[i];
            int i2 = this.A01[i];
            path.reset();
            if (i2 > 0) {
                AbstractC1605L6y.A09(path, Math.min(rect.height(), rect.width()) / 2.0f, i2);
            }
        }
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
