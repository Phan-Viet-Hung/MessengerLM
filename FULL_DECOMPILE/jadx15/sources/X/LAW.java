package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAW extends Drawable implements 66x {
    public int A00;
    public Paint A01;
    public int[] A02;
    public Path[] A03;

    /* JADX INFO: renamed from: Dxr, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(66x r5) {
        if (this != r5) {
            if (r5 instanceof LAW) {
                LAW law = (LAW) r5;
                if (!Arrays.equals(this.A02, law.A02) || this.A00 != law.A00 || this.A01.getColor() != law.A01.getColor()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        Path[] pathArr = this.A03;
        AbstractC1605L6y.A08(canvas, this.A01, pathArr[0], bounds, pathArr);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int i = 0;
        while (true) {
            Path[] pathArr = this.A03;
            if (i >= pathArr.length) {
                return;
            }
            Path path = pathArr[i];
            int i2 = this.A02[i];
            float f = this.A00;
            path.reset();
            if (i2 > 0) {
                AbstractC1605L6y.A09(path, Math.min(rect.height(), rect.width()) / 2.0f, i2 + (f / 2.0f));
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A01.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A01.setColorFilter(colorFilter);
    }
}
