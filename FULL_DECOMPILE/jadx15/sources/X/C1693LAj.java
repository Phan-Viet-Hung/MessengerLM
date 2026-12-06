package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;

/* JADX INFO: renamed from: X.LAj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1693LAj extends ShapeDrawable {
    public final int A00;
    public final Paint A01;

    public C1693LAj(int i, float f) {
        super(new OvalShape());
        this.A00 = i;
        Paint paintA0E = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1J(paintA0E);
        paintA0E.setStrokeWidth(f);
        paintA0E.setAntiAlias(true);
        this.A01 = paintA0E;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        Paint paint = this.A01;
        paint.setColor(this.A00);
        canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), (AbstractC1604L6x.A04(this) / 2) - (paint.getStrokeWidth() / 2.0f), paint);
    }
}
