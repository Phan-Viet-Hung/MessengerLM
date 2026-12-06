package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: renamed from: X.LzY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3834LzY extends AbstractC1620L7n {
    public Path A02;
    public int A01 = -1;
    public int A00 = -1;

    public C3834LzY(int i) {
        Paint paint = super.A02;
        paint.setColor(i);
        AbstractC1600L6t.A1K(paint);
        paint.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        int iA02 = AbstractC1601L6u.A02(this);
        int iHeight = getBounds().height();
        Path pathA0G = this.A02;
        if (pathA0G == null || this.A01 != iA02 || this.A00 != iHeight) {
            pathA0G = AbstractC1600L6t.A0G();
            pathA0G.addRect(0.0f, 0.0f, iA02, iHeight, Path.Direction.CW);
            pathA0G.op(A00(), Path.Op.DIFFERENCE);
            this.A02 = pathA0G;
            this.A01 = iA02;
            this.A00 = iHeight;
        }
        canvas.drawPath(pathA0G, super.A02);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }
}
