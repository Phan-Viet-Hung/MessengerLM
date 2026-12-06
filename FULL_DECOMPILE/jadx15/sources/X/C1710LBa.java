package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.shared.litho.ui.particlering.ParticleRingView$updateToSparkleType$1;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LBa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1710LBa extends View {
    public float A00;
    public float A01;
    public Paint A02;
    public Paint A03;
    public Path A04;
    public RectF A05;
    public MB5 A06;
    public MC8 A07;
    public List A08;
    public List A09;
    public 5zU A0A;
    public 5Jf A0B;
    public 5Jf A0C;
    public boolean A0D;
    public float[] A0E;
    public int[] A0F;
    public PointF[] A0G;
    public iRz[][] A0H;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final 02y A00(MC8 mc8) throws 0Up {
        int i = 6;
        int i2 = 24;
        switch (mc8.ordinal()) {
            case 0:
                i = 12;
                return AbstractC1603L6w.A0s(i, i2);
            case TonePalette.NEUTRAL /* 1 */:
                i = 0;
                i2 = 12;
                return AbstractC1603L6w.A0s(i, i2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = 0;
                return AbstractC1603L6w.A0s(i, i2);
            case 3:
                i = -1;
                i2 = -1;
                return AbstractC1603L6w.A0s(i, i2);
            case 4:
                i = 0;
                i2 = 6;
                return AbstractC1603L6w.A0s(i, i2);
            case 5:
                i2 = 12;
                return AbstractC1603L6w.A0s(i, i2);
            case 6:
                i = 13;
                i2 = 18;
                return AbstractC1603L6w.A0s(i, i2);
            case 7:
                i = 19;
                return AbstractC1603L6w.A0s(i, i2);
            default:
                throw 18k.A1A();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    public static final void A01(PointF pointF, C1710LBa c1710LBa, int i, int i2, boolean z) {
        boolean z2;
        float f;
        iI7 ii7;
        1LE r8 = new 1LE(0, 3, 1);
        while (r8.hasNext()) {
            int iA00 = r8.A00();
            Iterator it = new 1L5(0, 24).iterator();
            while (it.hasNext()) {
                int iA06 = 18k.A06(it);
                iRz[][] irzArr = c1710LBa.A0H;
                iRz irz = irzArr[iA00][iA06];
                if (i <= iA06) {
                    z2 = iA06 <= i2;
                }
                if (z2 == irz.A02) {
                    f = irz.A00;
                } else {
                    f = c1710LBa.A00 + (iA00 * c1710LBa.A01 * (z2 ? pointF.x : pointF.y));
                }
                if (z2) {
                    ii7 = (iI7) ((List) c1710LBa.A09.get(iA00)).get(iA06);
                } else {
                    ii7 = z ? iI7.A02 : irz.A01;
                }
                iRz[] irzArr2 = irzArr[iA00];
                if (!z) {
                    z2 = irz.A02;
                }
                csz.A0q(ii7, 1);
                iRz irz2 = new iRz();
                irz2.A00 = f;
                irz2.A01 = ii7;
                irz2.A02 = z2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                irzArr2[iA06] = irz2;
            }
        }
        c1710LBa.invalidate();
    }

    public final void A02() {
        if (this.A0D) {
            this.A0D = false;
            Dhh.A1Q(this.A0C);
            A03(MB5.GRADIENT, MC8.NONE, 300L, false);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A03(MB5 mb5, MC8 mc8, long j, boolean z) throws 0Up {
        boolean zA1S = 18m.A1S(mc8, mb5);
        boolean z2 = false;
        if (this.A07 == mc8) {
            MB5 mb6 = this.A06;
            z2 = mb6 != mb5;
            if (mb6 == mb5) {
                return;
            }
        }
        5Jf r0 = this.A0B;
        if ((r0 != null && r0.Dta() == zA1S) || z2) {
            Dhh.A1Q(this.A0B);
            02y r1 = A00(this.A07);
            A01((PointF) 18r.A05(this.A0G), this, AbstractC1602L6v.A0E(r1), AbstractC1602L6v.A0D(r1), zA1S);
            if (z2) {
                this.A06 = mb5;
                return;
            }
        }
        this.A07 = mc8;
        this.A06 = mb5;
        02y r2 = A00(mc8);
        int iA0E = AbstractC1602L6v.A0E(r2);
        int iA0D = AbstractC1602L6v.A0D(r2);
        if (z) {
            this.A0B = 1G9.A05(new ParticleRingView$updateToSparkleType$1(this, null, iA0E, iA0D, j), this.A0A);
        } else {
            A01((PointF) 18r.A05(this.A0G), this, iA0E, iA0D, zA1S);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-167162208);
        super.onAttachedToWindow();
        3CK r0 = 1GE.A00;
        this.A0A = Dhh.A10(1vc.A00, new 1Eg((5Jf) null));
        05s.A0C(1528476605, iA06);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.view.View
    public void onDetachedFromWindow() throws 0Up {
        int iA06 = 05s.A06(932230716);
        super.onDetachedFromWindow();
        1F0.A04((CancellationException) null, this.A0A);
        5Jf r0 = this.A0B;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0B = null;
        A02();
        A02();
        A03(MB5.GRADIENT, MC8.NONE, 300L, false);
        05s.A0C(1460868931, iA06);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.view.View
    public void onDraw(Canvas canvas) throws 0S4 {
        csz.A0q(canvas, 0);
        super.onDraw(canvas);
        int i = 0;
        for (Object obj : this.A08) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            List list = (List) obj;
            Paint paint = this.A06 == MB5.GRAY ? this.A03 : this.A02;
            iRz[] irzArr = this.A0H[i];
            int length = irzArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                iRz irz = irzArr[i3];
                int i5 = i4 + 1;
                PointF pointF = (PointF) list.get(i4);
                float f = irz.A00;
                float f2 = pointF.x - f;
                float f3 = pointF.y - f;
                if (irz.A01 == iI7.A02) {
                    canvas.drawCircle(f2 + f, f3 + f, f, paint);
                } else {
                    RectF rectF = this.A05;
                    float f4 = 2.0f * f;
                    rectF.set(f2, f3, f2 + f4, f4 + f3);
                    float fWidth = rectF.width() / 8.0f;
                    float fWidth2 = rectF.width() / 6.0f;
                    Path path = this.A04;
                    path.reset();
                    float f5 = rectF.left;
                    float f6 = fWidth / 2.0f;
                    float fCenterY = rectF.centerY() - f6;
                    path.arcTo(f5, fCenterY, f5 + fWidth, fCenterY + fWidth, 180.0f, 45.0f, false);
                    float f7 = 2.0f * fWidth2;
                    path.lineTo(rectF.left + f7, rectF.top + f7);
                    float fCenterX = rectF.centerX() - f6;
                    path.lineTo(fCenterX, rectF.top + f6);
                    float f8 = rectF.top;
                    float f9 = fCenterX + fWidth;
                    float f10 = f8 + fWidth;
                    path.arcTo(fCenterX, f8, f9, f10, 225.0f, 45.0f, false);
                    path.arcTo(fCenterX, f8, f9, f10, 270.0f, 45.0f, false);
                    path.lineTo(rectF.centerX() + fWidth2, rectF.top + f7);
                    float f11 = rectF.right - f6;
                    float f12 = fWidth / 1.8f;
                    float fCenterY2 = rectF.centerY() - f12;
                    path.lineTo(f11, fCenterY2);
                    float f13 = rectF.right - fWidth;
                    float f14 = f13 + fWidth;
                    float f15 = fCenterY2 + fWidth;
                    path.arcTo(f13, fCenterY2, f14, f15, 315.0f, 45.0f, false);
                    path.arcTo(f13, fCenterY2, f14, f15, 0.0f, 45.0f, false);
                    path.lineTo(rectF.centerX() + fWidth2, rectF.bottom - f7);
                    path.lineTo(rectF.centerX() + f6, rectF.bottom - f6);
                    float fCenterX2 = rectF.centerX() - f6;
                    float f16 = rectF.bottom - fWidth;
                    float f17 = fCenterX2 + fWidth;
                    float f18 = f16 + fWidth;
                    path.arcTo(fCenterX2, f16, f17, f18, 45.0f, 45.0f, false);
                    path.arcTo(fCenterX2, f16, f17, f18, 90.0f, 45.0f, false);
                    path.lineTo(rectF.centerX() - fWidth2, rectF.bottom - f7);
                    path.lineTo(rectF.left + f6, rectF.centerY() + f6);
                    float f19 = rectF.left;
                    float fCenterY3 = rectF.centerY() - f12;
                    path.arcTo(f19, fCenterY3, f19 + fWidth, fCenterY3 + fWidth, 135.0f, 45.0f, false);
                    canvas.drawPath(path, paint);
                }
                i3++;
                i4 = i5;
            }
            i = i2;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(-844558817);
        super.onSizeChanged(i, i2, i3, i4);
        this.A00 = 20T.A01(AbstractC1600L6t.A02(this) / 150.0f);
        this.A01 = 20T.A01(AbstractC1600L6t.A02(this) / 200.0f);
        float height = (getHeight() * 3) / 4.0f;
        this.A02.setShader(new LinearGradient(height, AbstractC1600L6t.A03(this) - height, AbstractC1600L6t.A02(this) - height, height, this.A0F, this.A0E, Shader.TileMode.CLAMP));
        float fA03 = AbstractC1600L6t.A03(this) / 2.5f;
        float[] fArr = new float[8];
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        Fv8.A1T(fArr, 0.0f);
        List list = this.A08;
        list.clear();
        float fA02 = AbstractC1600L6t.A02(this) / 25.0f;
        1LE r9 = new 1LE(1, 4, 1);
        while (r9.hasNext()) {
            int iA00 = r9.A00();
            1LE r2 = new 1LE(0, 7, 1);
            while (r2.hasNext()) {
                fArr[r2.A00()] = fA03 - ((iA00 - 1) * fA02);
            }
            float f = iA00 * fA02;
            RectF rectF = new RectF(f, f, AbstractC1600L6t.A02(this) - f, AbstractC1600L6t.A03(this) - f);
            Path pathA0G = AbstractC1600L6t.A0G();
            pathA0G.addRoundRect(rectF, fArr, Path.Direction.CW);
            boolean zA0n = 002.A0n(iA00 % 2);
            PointF[] pointFArr = new PointF[25];
            PathMeasure pathMeasure = new PathMeasure(pathA0G, false);
            PathMeasure pathMeasure2 = new PathMeasure(pathA0G, false);
            RectF rectFA0H = AbstractC1600L6t.A0H();
            pathA0G.computeBounds(rectFA0H, false);
            float length = pathMeasure2.getLength() / 25.0f;
            float fCenterX = rectFA0H.centerX();
            if (!zA0n) {
                fCenterX += length / 2.0f;
            }
            PointF pointF = new PointF(fCenterX, rectFA0H.top);
            float[] fArr2 = {0.0f, 0.0f};
            float f2 = 0.0f;
            while (pointF.x > fArr2[0]) {
                pathMeasure2.getPosTan(f2, fArr2, null);
                f2 += 1.0f;
            }
            float length2 = pathMeasure.getLength();
            float f3 = length2 / 25.0f;
            float[] fArr3 = {0.0f, 0.0f};
            int i5 = 0;
            do {
                pathMeasure.getPosTan(f2, fArr3, null);
                pointFArr[i5] = new PointF(fArr3[0], fArr3[1]);
                i5++;
                f2 = (f2 + f3) % length2;
            } while (i5 < 25);
            list.add(18r.A0L(pointFArr));
        }
        05s.A0C(-1165878723, iA06);
    }
}
