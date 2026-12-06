package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: renamed from: X.Lz6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3809Lz6 extends 9A6 {
    public float A00;
    public boolean A01;
    public final Paint A02;
    public final Path A03;

    public C3809Lz6() {
        super(GradientDrawable.Orientation.TOP_BOTTOM, (int[]) null);
        this.A01 = true;
        Paint paintA0E = AbstractC1600L6t.A0E();
        AbstractC1600L6t.A1K(paintA0E);
        paintA0E.setAntiAlias(true);
        this.A02 = paintA0E;
        this.A03 = AbstractC1600L6t.A0G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void draw(Canvas canvas) {
        float f;
        float f2;
        csz.A0q(canvas, 0);
        super/*android.graphics.drawable.GradientDrawable*/.draw(canvas);
        float fA02 = AbstractC1601L6u.A02(this);
        float fHeight = getBounds().height();
        float f3 = this.A00 * fA02;
        boolean zA0q = 002.A0q(getLayoutDirection(), 1);
        if (this.A01) {
            this.A01 = false;
            float fMax = Math.max(f3, ((9A6) this).A00 * 2.0f);
            Path path = this.A03;
            path.reset();
            if (zA0q) {
                f2 = fA02 - fMax;
                fMax = fA02;
            } else {
                f2 = 0.0f;
            }
            float f4 = ((9A6) this).A00;
            path.addRoundRect(f2, 0.0f, fMax, fHeight, f4, f4, Path.Direction.CW);
        }
        int iSave = canvas.save();
        canvas.clipPath(this.A03);
        if (zA0q) {
            f = fA02 - f3;
        } else {
            f = 0.0f;
            fA02 = f3;
        }
        try {
            float f5 = ((9A6) this).A00;
            canvas.drawRoundRect(f, 0.0f, fA02, fHeight, f5, f5, this.A02);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.Lz6, android.graphics.drawable.Drawable] */
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof C3809Lz6)) {
            return false;
        }
        ?? r4 = (C3809Lz6) obj;
        return r4.A00 == this.A00 && r4.A02.getColor() == this.A02.getColor() && r4.getLayoutDirection() == getLayoutDirection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return Dhg.A03(super.hashCode(), this.A00) + this.A02.getColor() + getLayoutDirection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBoundsChange(Rect rect) {
        csz.A0n(rect);
        super/*android.graphics.drawable.GradientDrawable*/.onBoundsChange(rect);
        this.A01 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onLayoutDirectionChanged(int i) {
        this.A01 = true;
        invalidateSelf();
        return true;
    }
}
