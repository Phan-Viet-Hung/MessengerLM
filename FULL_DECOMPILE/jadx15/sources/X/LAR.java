package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LAR extends Drawable {
    public Path A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final Bitmap A04;
    public final Bitmap A05;
    public final RectF A06;
    public final MEH A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final Paint[] A0D;
    public final Paint[] A0E;
    public final Path[] A0F;
    public final float A0G;
    public final Paint A0H;
    public final Paint A0I;
    public final RectF A0J;
    public final boolean A0K;
    public static final int[] A0M = {-15173646, -14298266, -668109, -37796, -6278145, -15173646};
    public static final float[] A0L = {0.0f, 0.317f, 0.453f, 0.542f, 0.85f, 1.0f};

    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    public LAR(Context context, MEH meh, Vlc vlc, int i, int i2) {
        boolean z;
        Bitmap bitmapCreateBitmap;
        boolean z2;
        float fA00 = T2h.A00(context, meh.shadowSizeDp);
        float fA01 = T2h.A00(context, meh.cornerRadiusDp);
        if (meh.hasFoaStroke) {
            z = Build.VERSION.SDK_INT < 29;
        }
        Bitmap bitmap = null;
        if (z) {
            int i3 = (int) (fA00 + fA01);
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(1, i3, config);
                bitmapCreateBitmap = Bitmap.createBitmap(1, i3, config);
                bitmap = bitmapCreateBitmap2;
            } catch (Throwable unused) {
                meh = MEH.A05;
                bitmapCreateBitmap = bitmap;
            }
        } else {
            bitmapCreateBitmap = bitmap;
        }
        this.A05 = bitmap;
        this.A04 = bitmapCreateBitmap;
        this.A07 = meh;
        this.A01 = Math.max(0.0f, T2h.A00(context, meh.cornerRadiusDp));
        this.A02 = Math.max(0.0f, T2h.A00(context, meh.shadowSizeDp));
        this.A0G = Math.max(0.0f, T2h.A00(context, meh.verticalOffsetDp));
        boolean zDwQ = vlc.DwQ();
        this.A0C = zDwQ;
        int i4 = zDwQ ? meh.shadowColorDark : meh.shadowColorLight;
        this.A03 = i4;
        boolean zA0q = 002.A0q(i2 & 1, 1);
        this.A0B = zA0q;
        boolean zA0q2 = 002.A0q(i2 & 2, 2);
        this.A09 = zA0q2;
        boolean zA0q3 = 002.A0q(i2 & 4, 4);
        this.A0A = zA0q3;
        boolean zA0q4 = 002.A0q(i2 & 8, 8);
        this.A08 = zA0q4;
        int i5 = 0;
        if (zA0q && zA0q2 && zA0q3) {
            z2 = zA0q4;
        }
        this.A0K = z2;
        Paint paintA0E = AbstractC1600L6t.A0E();
        this.A0I = paintA0E;
        Paint.Style style = Paint.Style.FILL;
        paintA0E.setStyle(style);
        paintA0E.setColor(i);
        paintA0E.setAntiAlias(true);
        Paint paintA0E2 = AbstractC1600L6t.A0E();
        this.A0H = paintA0E2;
        paintA0E2.setStyle(style);
        paintA0E2.setColor(i4);
        paintA0E2.setAlpha(Math.round((zDwQ ? meh.colorAlphaMultiplierDark : meh.colorAlphaMultiplierLight) * 0.3f * 255.0f));
        paintA0E2.setAntiAlias(true);
        int i6 = meh.hasFoaStroke ? 4 : 1;
        this.A0F = new Path[i6];
        this.A06 = AbstractC1600L6t.A0H();
        this.A0J = AbstractC1600L6t.A0H();
        Paint[] paintArr = new Paint[i6];
        int i7 = 0;
        do {
            Paint paintA0B = AbstractC1601L6u.A0B(style, 4);
            paintA0B.setAntiAlias(true);
            paintArr[i7] = paintA0B;
            i7++;
        } while (i7 < i6);
        this.A0D = paintArr;
        Paint[] paintArr2 = new Paint[i6];
        int i8 = 0;
        do {
            paintArr2[i8] = AbstractC1601L6u.A0B(style, 4);
            i8++;
        } while (i8 < i6);
        this.A0E = paintArr2;
        do {
            this.A0F[i5] = AbstractC1600L6t.A0G();
            i5++;
        } while (i5 < i6);
    }

    public static void A00(Canvas canvas, LAR lar, int i) {
        Path path = lar.A0F[i];
        csz.A0p(path);
        canvas.drawPath(path, lar.A0D[i]);
    }

    public static final void A01(int[] iArr) {
        int iA00 = AbstractC1650L8r.A00(1ez.A06(3IL.A0J).A00, 0.2f);
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            int iAlpha = Color.alpha(i2);
            int iAlpha2 = Color.alpha(iA00);
            int i3 = (255 - iAlpha2) * iAlpha;
            int i4 = i3 + iAlpha2;
            iArr[i] = Color.argb(Math.min(255, i4), ((Color.red(i2) * i3) + (Color.red(iA00) * iAlpha2)) / i4, ((Color.green(i2) * i3) + (Color.green(iA00) * iAlpha2)) / i4, ((i3 * Color.blue(i2)) + (Color.blue(iA00) * iAlpha2)) / i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00df  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:57:0x019f  */
    /* JADX WARN: Code duplicated, block: B:60:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x0204  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0106, code lost:
    
        if (r19.A09 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0206, code lost:
    
        if (r19.A09 != false) goto L58;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instruction units count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.LAR.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        float f;
        csz.A0n(rect);
        float f2 = 0.0f;
        float f3 = this.A09 ? this.A02 : 0.0f;
        float f4 = this.A0A ? this.A02 : 0.0f;
        boolean z = this.A0B;
        if (z) {
            f = this.A02 + (this.A0K ? 0.0f : this.A01);
        } else {
            f = 0.0f;
        }
        if (this.A08) {
            f2 = (this.A0K ? 0.0f : this.A01) + this.A02;
            if (z) {
                float f5 = this.A0G;
                f -= f5;
                f2 += f5;
            }
        }
        rect.set((int) f3, (int) f, (int) f4, (int) f2);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0120  */
    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        float[] fArr;
        LinearGradient linearGradient;
        boolean z;
        Shader linearGradient2;
        Bitmap bitmap;
        Paint paintA0E;
        Canvas canvas;
        float f;
        float f2;
        csz.A0q(rect, 0);
        super.onBoundsChange(rect);
        RectF rectF = this.A06;
        float f3 = rect.left;
        float f4 = this.A02;
        float f5 = f3 + f4;
        boolean z2 = this.A0B;
        float f6 = rect.top;
        if (z2) {
            f6 += f4;
        }
        float f7 = rect.right - f4;
        boolean z3 = this.A08;
        float f8 = rect.bottom;
        if (z3) {
            f8 -= f4;
        }
        rectF.set(f5, f6, f7, f8);
        RectF rectF2 = this.A0J;
        float f9 = rect.left + f4;
        float f10 = rect.top;
        if (z2) {
            f10 = (f10 + f4) - this.A0G;
        }
        float f11 = rect.right - f4;
        float f12 = rect.bottom;
        if (z3) {
            f12 = (f12 - f4) - this.A0G;
        }
        rectF2.set(f9, f10, f11, f12);
        if (this.A09 && z2 && this.A0A && z3) {
            this.A00 = null;
        } else {
            Path pathA0G = this.A00;
            if (pathA0G == null) {
                pathA0G = AbstractC1600L6t.A0G();
                this.A00 = pathA0G;
            }
            pathA0G.reset();
            float f13 = z2 ? this.A01 : 0.0f;
            float f14 = z3 ? this.A01 : 0.0f;
            float[] fArr2 = new float[8];
            Fv8.A1S(fArr2, f13);
            Fv8.A1T(fArr2, f14);
            Path path = this.A00;
            csz.A0p(path);
            path.addRoundRect(rectF, fArr2, Path.Direction.CW);
            Path path2 = this.A00;
            csz.A0p(path2);
            path2.close();
        }
        float f15 = this.A01;
        float f16 = -f15;
        RectF rectF3 = new RectF(f16, f16, f15, f15);
        RectF rectF4 = new RectF(rectF3);
        float f17 = -f4;
        rectF4.inset(f17, f17);
        MEH meh = this.A07;
        boolean z4 = this.A0C;
        float f18 = z4 ? meh.colorAlphaMultiplierDark : meh.colorAlphaMultiplierLight;
        int[] iArrCopyOf = Arrays.copyOf(A0M, 6);
        csz.A0a(iArrCopyOf);
        int[] iArr = {-15173646, -15173646, -15173646};
        if (z4 && meh.hasFoaStroke) {
            A01(iArr);
            A01(iArrCopyOf);
        }
        float f19 = 0.3f * f18;
        float f20 = 0.1f * f18;
        int[] iArr2 = {AbstractC1650L8r.A00(iArr[0], f19), AbstractC1650L8r.A00(iArr[1], f20), AbstractC1650L8r.A00(iArr[2], 0.0f)};
        boolean z5 = meh.hasFoaStroke;
        int i = this.A03;
        int[] iArr3 = z5 ? new int[]{AbstractC1650L8r.A00(i, f19), AbstractC1650L8r.A00(i, f20), AbstractC1650L8r.A00(i, 0.0f)} : new int[]{AbstractC1650L8r.A00(i, f18 * 0.5f), AbstractC1650L8r.A00(i, f19), AbstractC1650L8r.A00(i, f20), AbstractC1650L8r.A00(i, 0.0f)};
        if (z5) {
            fArr = new float[]{0.0f, 0.5f, 1.0f};
            linearGradient = new LinearGradient(0.0f, 0.0f, AbstractC1601L6u.A02(this) - (2.0f * (f4 + f15)), 0.0f, iArrCopyOf, A0L, Shader.TileMode.REPEAT);
        } else {
            fArr = new float[]{0.0f, 0.25f, 0.75f, 1.0f};
            linearGradient = null;
        }
        float f21 = f15 + f4;
        int[] iArr4 = iArr3;
        if (meh.hasFoaStroke) {
            iArr4 = iArr2;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, f21, iArr4, fArr, tileMode);
        if (meh.hasFoaStroke) {
            z = Build.VERSION.SDK_INT < 29;
        }
        Path[] pathArr = this.A0F;
        int length = pathArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            Path path3 = pathArr[i3];
            csz.A0p(path3);
            path3.reset();
            path3.setFillType(Path.FillType.EVEN_ODD);
            this.A0D[i3].setShader(radialGradient);
            if (i2 == 90) {
                path3.moveTo(0.0f, f16);
                path3.rLineTo(0.0f, f17);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, f21, 0.0f, iArr2, fArr, tileMode);
            } else if (i2 == 180) {
                path3.moveTo(f15, 0.0f);
                path3.rLineTo(f4, 0.0f);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, f21, iArr3, fArr, tileMode);
                if (meh.hasFoaStroke && z && (bitmap = this.A04) != null) {
                    bitmap.eraseColor(0);
                    paintA0E = AbstractC1600L6t.A0E();
                    AbstractC1600L6t.A1K(paintA0E);
                    paintA0E.setDither(true);
                    paintA0E.setShader(linearGradient2);
                    canvas = new Canvas(bitmap);
                    f = 0.0f;
                    f2 = f21;
                    canvas.drawRect(0.0f, f, 1.0f, f2, paintA0E);
                    Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
                    linearGradient2 = new BitmapShader(bitmap, tileMode2, tileMode2);
                }
            } else if (i2 != 270) {
                path3.moveTo(f16, 0.0f);
                path3.rLineTo(f17, 0.0f);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, f17 - f15, iArr3, fArr, tileMode);
                if (meh.hasFoaStroke && z && (bitmap = this.A05) != null) {
                    bitmap.eraseColor(0);
                    paintA0E = AbstractC1600L6t.A0E();
                    AbstractC1600L6t.A1K(paintA0E);
                    paintA0E.setDither(true);
                    paintA0E.setShader(linearGradient2);
                    Canvas canvas2 = new Canvas(bitmap);
                    canvas2.translate(0.0f, f21);
                    canvas = canvas2;
                    f = -f21;
                    f2 = 0.0f;
                    canvas.drawRect(0.0f, f, 1.0f, f2, paintA0E);
                    Shader.TileMode tileMode3 = Shader.TileMode.REPEAT;
                    linearGradient2 = new BitmapShader(bitmap, tileMode3, tileMode3);
                }
            } else {
                path3.moveTo(0.0f, f15);
                path3.rLineTo(0.0f, f4);
                linearGradient2 = new LinearGradient(0.0f, 0.0f, f17 - f15, 0.0f, iArr2, fArr, tileMode);
            }
            float f22 = i2;
            path3.arcTo(rectF4, 180.0f + f22, 90.0f, false);
            path3.arcTo(rectF3, f22 + 270.0f, -90.0f, false);
            path3.close();
            if (meh.hasFoaStroke && linearGradient != null && (i2 == 180 || i2 == 0)) {
                linearGradient2 = new ComposeShader(linearGradient2, linearGradient, PorterDuff.Mode.SRC_IN);
            }
            this.A0E[i3].setShader(linearGradient2);
            i2 += 90;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        for (Paint paint : this.A0D) {
            paint.setAlpha(i);
        }
        for (Paint paint2 : this.A0E) {
            paint2.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        for (Paint paint : this.A0D) {
            paint.setColorFilter(colorFilter);
        }
        for (Paint paint2 : this.A0E) {
            paint2.setColorFilter(colorFilter);
        }
    }
}
