package X;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: renamed from: X.L7o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1621L7o extends AbstractC1620L7n {
    public C1621L7o(int i, float f, int i2) {
        Paint paint = this.A02;
        AbstractC1601L6u.A1A(i, paint);
        paint.setStrokeWidth(f);
        paint.setAlpha(i2);
        paint.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        canvas.drawPath(A00(), this.A02);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }
}
