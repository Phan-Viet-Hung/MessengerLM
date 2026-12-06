package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAM extends Drawable {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public Paint A0A;
    public Paint A0B;
    public Paint A0C;
    public Paint A0D;
    public Path A0E;
    public Path A0F;
    public Path A0G;
    public Path A0H;
    public 1PS A0I;
    public MigColorScheme A0J;
    public C2481Lcp A0K;
    public EnumC4146MDp A0L;
    public Integer A0M;
    public Integer A0N;
    public boolean A0O;
    public boolean A0P;

    private final void A00(Paint paint) {
        Context context = this.A0I.A0B;
        MigColorScheme migColorScheme = this.A0J;
        18m.A1A(paint, context, migColorScheme);
        paint.setShadowLayer(0AL.A00(context, 2.0f), 0AL.A00(context, 0.0f), 0AL.A00(context, 1.0f), migColorScheme.FZ9(MVE.A00));
    }

    public final void A01(float f) {
        float fA02 = 1Zw.A02(f);
        if (fA02 != this.A02) {
            this.A02 = fA02;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fA00;
        Paint paint;
        int iA00;
        csz.A0q(canvas, 0);
        boolean z = this.A0P;
        if (z) {
            float f = this.A02;
            fA00 = Dhj.A00(1.0f, 0.7f, f);
            Paint paint2 = this.A0B;
            if (f >= 1.0f) {
                A00(paint2);
            } else {
                paint2.clearShadowLayer();
            }
        } else {
            fA00 = 1.0f;
        }
        Paint paint3 = this.A0B;
        paint3.setAlpha(Dhl.A00((int) (this.A04 * fA00)));
        canvas.drawPath(this.A0G, paint3);
        if (z) {
            float fA01 = Dhj.A00(0.0f, 1.0f, this.A02);
            if (fA01 <= 0.0f) {
                return;
            }
            paint = this.A0A;
            iA00 = Dhl.A00((int) (this.A04 * fA01));
        } else {
            if (this.A0M == null) {
                return;
            }
            paint = this.A0A;
            iA00 = this.A04;
        }
        paint.setAlpha(iA00);
        canvas.drawPath(this.A0E, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.A0P || this.A02 >= 1.0f) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        csz.A0q(rect, 0);
        rect.set(0, 0, 0, this.A0L != null ? this.A03 : 0);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:36:0x011d A[PHI: r1
      0x011d: PHI (r1v14 float) = (r1v13 float), (r1v24 float) binds: [B:32:0x010c, B:35:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) throws 0Up {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        float f4;
        float f5;
        csz.A0q(rect, 0);
        super.onBoundsChange(rect);
        Paint paint = this.A0B;
        AbstractC1600L6t.A1K(paint);
        MigColorScheme migColorScheme = this.A0J;
        paint.setColor(migColorScheme.BEe());
        A00(paint);
        A00(this.A0C);
        Paint paint2 = this.A0A;
        paint2.setStrokeWidth(this.A00);
        Integer num = this.A0N;
        paint2.setColor((num == null && (num = this.A0M) == null) ? migColorScheme.CyV() : num.intValue());
        float f6 = (this.A0P ? 6.0f : 4.0f) * this.A01;
        paint2.setPathEffect(new DashPathEffect(new float[]{f6, f6}, 0.0f));
        this.A0D.setColor(this.A0J.BEe());
        Path path = this.A0G;
        path.reset();
        Path path2 = this.A0H;
        path2.reset();
        Path path3 = this.A0E;
        path3.reset();
        Path path4 = this.A0F;
        path4.reset();
        int i3 = this.A05;
        EnumC4146MDp enumC4146MDp = this.A0L;
        boolean zA1W = 001.A1W(enumC4146MDp != null ? enumC4146MDp.vertical : null, MBJ.START);
        int i4 = rect.top;
        if (enumC4146MDp == null) {
            f = i4;
            i = rect.bottom;
        } else if (zA1W) {
            i4 += this.A07;
            f = i4;
            i = rect.bottom;
        } else {
            f = i4;
            i = rect.bottom - this.A07;
        }
        float f7 = i;
        float f8 = rect.left;
        float f9 = rect.right;
        float f10 = i3;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(f8, f, f9, f7, f10, f10, direction);
        boolean z = this.A0O;
        if (z) {
            float f11 = this.A00 / 2.0f;
            float fMax = Math.max(f10 - f11, 0.0f);
            path3.addRoundRect(rect.left + f11, f + f11, rect.right - f11, f7 - f11, fMax, fMax, direction);
        }
        if (enumC4146MDp != null) {
            int i5 = rect.right;
            int i6 = rect.left;
            int i7 = i5 - i6;
            float f12 = i6;
            float f13 = f12 + (i7 / 2.0f);
            int iOrdinal = enumC4146MDp.horizontal.ordinal();
            if (iOrdinal == 0) {
                f2 = f12 + this.A08 + (this.A09 / 2);
                if (f2 < f13) {
                    f13 = f2;
                }
            } else if (iOrdinal == 2) {
                f2 = (i5 - this.A08) - (this.A09 / 2);
                if (f2 > f13) {
                    f13 = f2;
                }
            } else if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            if (zA1W) {
                int i8 = rect.top;
                i2 = this.A07;
                f3 = i8 + i2;
                f4 = i8;
                f5 = (i2 / 2) + f4;
            } else {
                int i9 = rect.bottom;
                i2 = this.A07;
                f3 = i9 - i2;
                f4 = i9;
                f5 = f4 - (i2 / 2);
            }
            float f14 = this.A06;
            int i10 = this.A09;
            float f15 = f13 + ((i10 * (-20)) / 100);
            float f16 = f13 + ((i10 * (-50)) / 100);
            float f17 = f15 - f16;
            float f18 = f5 - f3;
            float f19 = f18 * f18;
            float fSqrt = (float) Math.sqrt((f17 * f17) + f19);
            float f20 = f13 + ((i10 * 20) / 100);
            float f21 = f13 + ((i10 * 50) / 100);
            float f22 = f20 - f21;
            float fSqrt2 = (float) Math.sqrt((f22 * f22) + f19);
            float f23 = f18 * f14;
            path2.moveTo(f16 - f14, f3);
            path2.quadTo(f16, f3, f16 + ((f17 * f14) / fSqrt), (f23 / fSqrt) + f3);
            path2.lineTo(f15, f5);
            path2.quadTo(f13, f4, f20, f5);
            path2.lineTo(f21 + ((f22 * f14) / fSqrt2), (f23 / fSqrt2) + f3);
            path2.quadTo(f21, f3, f21 + f14, f3);
            path2.close();
            Path.Op op = Path.Op.UNION;
            path.op(path2, op);
            if (z) {
                float f24 = this.A00 / 2.0f;
                float f25 = zA1W ? 1.0f : -1.0f;
                float f26 = f25 * f24;
                float f27 = f3 + f26;
                float f28 = f4 + f26;
                float f29 = ((f25 * i2) / 2.0f) + f28;
                float f30 = this.A09 - (f24 * 2.0f);
                float f31 = f13 + (((-20.0f) * f30) / 100.0f);
                float f32 = f13 + (((-50.0f) * f30) / 100.0f);
                float f33 = f31 - f32;
                float f34 = f29 - f27;
                float f35 = f34 * f34;
                float fSqrt3 = (float) Math.sqrt((f33 * f33) + f35);
                float f36 = f13 + ((20.0f * f30) / 100.0f);
                float f37 = ((f30 * 50.0f) / 100.0f) + f13;
                float f38 = f36 - f37;
                float fSqrt4 = (float) Math.sqrt((f38 * f38) + f35);
                float f39 = f34 * f14;
                path4.moveTo(f32 - f14, f27);
                path4.quadTo(f32, f27, f32 + ((f33 * f14) / fSqrt3), (f39 / fSqrt3) + f27);
                path4.lineTo(f31, f29);
                path4.quadTo(f13, f28, f36, f29);
                path4.lineTo(f37 + ((f38 * f14) / fSqrt4), (f39 / fSqrt4) + f27);
                path4.quadTo(f37, f27, f37 + f14, f27);
                path4.close();
                path3.op(path4, op);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A04 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
