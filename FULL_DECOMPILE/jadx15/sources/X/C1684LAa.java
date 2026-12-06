package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.LAa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1684LAa extends Drawable implements 66x {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public final Paint A05;
    public final Paint A06;

    public C1684LAa() {
        Paint paintA0F = AbstractC1600L6t.A0F(1);
        Paint.Style style = Paint.Style.FILL;
        paintA0F.setStyle(style);
        this.A05 = paintA0F;
        this.A06 = AbstractC1601L6u.A0B(style, 1);
    }

    private final void A00(Canvas canvas, float f) {
        int i = this.A04;
        float f2 = 0.0f;
        int i2 = 0;
        while (i2 < i) {
            int i3 = this.A03;
            if (i2 == i3) {
                float f3 = this.A01;
                A01(canvas, this.A05, 1.0f, f, f2);
                A01(canvas, this.A06, f3, f, f2);
            } else {
                A01(canvas, i2 < i3 ? this.A06 : this.A05, 1.0f, f, f2);
            }
            f2 += this.A02 + f;
            i2++;
        }
    }

    private final void A01(Canvas canvas, Paint paint, float f, float f2, float f3) {
        float f4 = getBounds().left + f3;
        float f5 = getBounds().top;
        float f6 = getBounds().left + f3 + (f2 * f);
        float f7 = getBounds().bottom;
        float f8 = this.A00;
        canvas.drawRoundRect(f4, f5, f6, f7, f8, f8, paint);
    }

    /* JADX INFO: renamed from: Dxr, reason: merged with bridge method [inline-methods] */
    public boolean isEquivalentTo(66x r5) {
        csz.A0q(r5, 0);
        if (!equals(r5)) {
            if (r5 instanceof C1684LAa) {
                C1684LAa c1684LAa = (C1684LAa) r5;
                if (this.A05.getColor() != c1684LAa.A05.getColor() || this.A06.getColor() != c1684LAa.A06.getColor() || this.A00 != c1684LAa.A00 || this.A01 != c1684LAa.A01 || this.A04 != c1684LAa.A04 || this.A03 != c1684LAa.A03 || this.A02 != c1684LAa.A02 || getLayoutDirection() != c1684LAa.getLayoutDirection()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        csz.A0n(canvas);
        float fA02 = (AbstractC1601L6u.A02(this) - (this.A02 * (this.A04 - 1))) / this.A04;
        if (getLayoutDirection() != 1) {
            A00(canvas, fA02);
            return;
        }
        int iSave = canvas.save();
        try {
            canvas.scale(-1.0f, 1.0f, getBounds().exactCenterX(), getBounds().exactCenterY());
            A00(canvas, fA02);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A06.setAlpha(i);
        this.A05.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A06.setColorFilter(colorFilter);
        this.A05.setColorFilter(colorFilter);
    }
}
