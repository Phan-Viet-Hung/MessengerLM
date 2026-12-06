package X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.Choreographer;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LBd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1711LBd extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public float A0E;
    public int A0F;
    public LinearGradient A0G;
    public Matrix A0H;
    public Matrix A0I;
    public Paint A0J;
    public Path A0K;
    public Path A0L;
    public RadialGradient A0M;
    public RadialGradient A0N;
    public iUE A0O;
    public C5156Mhv A0P;
    public C5156Mhv A0Q;
    public Integer A0R;
    public LinkedList A0S;
    public boolean A0T;
    public float[] A0U;
    public float[] A0V;
    public float A0W;
    public float A0X;
    public int A0Y;
    public long A0Z;
    public static final int[] A0e = {Color.rgb(1, 126, 221), Color.rgb(95, 250, 193), Color.rgb(95, 250, 193), Color.rgb(8, 167, 242), Color.rgb(0, 95, 227), Color.rgb(236, 125, 217), Color.rgb(252, 145, 217), Color.rgb(228, 120, 216), Color.rgb(68, 109, 223), Color.rgb(1, 85, 221)};
    public static final float[] A0b = {0.03f, 0.31f, 0.36f, 0.41f, 0.57f, 0.64f, 0.66f, 0.7f, 0.84f, 0.95f};
    public static final int[] A0d = {0, 0, Color.argb(100, 255, 255, 255), 0, Color.argb(100, 255, 255, 255)};
    public static final float[] A0a = {0.0f, 0.7f, 0.7f, 0.85f, 1.0f};
    public static final int[] A0f = {0, 0, Color.argb(65, 0, 97, 229), 0};
    public static final float[] A0c = {0.0f, 0.7f, 0.85f, 1.0f};

    public static final float A00(float f, float f2, float f3, long j) {
        float f4 = f - f2;
        if (Math.abs(f4) < 0.001f) {
            return f;
        }
        float f5 = (f3 * j) / 1.6666667E7f;
        return f2 + Math.max(Math.min(f4, f5), -f5);
    }

    public static final void A01(Canvas canvas, Function0 function0) {
        csz.A0n(canvas);
        canvas.save();
        function0.invoke();
        canvas.restore();
    }

    public static final void A02(AbstractC1711LBd abstractC1711LBd) {
        int[] iArr = A0e;
        float[] fArr = A0b;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        abstractC1711LBd.A0G = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, iArr, fArr, tileMode);
        abstractC1711LBd.A0M = new RadialGradient(0.0f, 0.0f, 50.0f, A0d, A0a, tileMode);
        abstractC1711LBd.A0N = new RadialGradient(0.0f, 0.0f, 50.0f, A0f, A0c, tileMode);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0125  */
    /* JADX WARN: Code duplicated, block: B:22:0x0130  */
    /* JADX WARN: Code duplicated, block: B:24:0x0154  */
    /* JADX WARN: Code duplicated, block: B:27:0x019c  */
    /* JADX WARN: Code duplicated, block: B:30:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:32:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:39:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:42:0x0201  */
    /* JADX WARN: Code duplicated, block: B:43:0x0206  */
    /* JADX WARN: Code duplicated, block: B:45:0x020b  */
    /* JADX WARN: Code duplicated, block: B:47:0x020f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0212  */
    /* JADX WARN: Code duplicated, block: B:49:0x0216  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x01e8, please report this as an issue */
    public static final void A03(AbstractC1711LBd abstractC1711LBd, long j) {
        int i;
        float f;
        Integer num;
        float fA00;
        float f2;
        float fMin;
        float f3;
        float f4;
        int iRint;
        float[] fArr;
        float f5;
        float f6;
        float fPow;
        long j2 = abstractC1711LBd.A0Z;
        if (j2 == 0) {
            abstractC1711LBd.A0Z = j;
            j2 = j;
        }
        long j3 = j - j2;
        abstractC1711LBd.A0Z = j;
        C5156Mhv c5156Mhv = abstractC1711LBd.A0P;
        C5156Mhv c5156Mhv2 = abstractC1711LBd.A0Q;
        c5156Mhv.A05 = A00(c5156Mhv2.A05, c5156Mhv.A05, 0.01f, j3);
        c5156Mhv.A00 = A00(c5156Mhv2.A00, c5156Mhv.A00, 0.01f, j3);
        c5156Mhv.A02 = A00(c5156Mhv2.A02, c5156Mhv.A02, 0.1f, j3);
        c5156Mhv.A03 = A00(c5156Mhv2.A03, c5156Mhv.A03, 0.01f, j3);
        c5156Mhv.A08 = A00(c5156Mhv2.A08, c5156Mhv.A08, 0.1f, j3);
        c5156Mhv.A01 = A00(c5156Mhv2.A01, c5156Mhv.A01, 0.1f, j3);
        c5156Mhv.A04 = A00(c5156Mhv2.A04, c5156Mhv.A04, 0.04f, j3);
        float fA01 = A00(c5156Mhv2.A06, c5156Mhv.A06, 0.01f, j3);
        c5156Mhv.A06 = fA01;
        float fA02 = A00(c5156Mhv2.A07, c5156Mhv.A07, 0.1f, j3);
        c5156Mhv.A07 = fA02;
        float f7 = abstractC1711LBd.A0B;
        if (f7 >= 12.0f) {
            abstractC1711LBd.A0C = -1.0f;
        } else if (f7 <= 0.01f) {
            abstractC1711LBd.A0C = 1.0f;
        }
        float f8 = j3;
        abstractC1711LBd.A0B = Math.min(Math.max((((f7 + (abstractC1711LBd.A0C * fA01)) * fA02) * f8) / 1.6666667E7f, 0.01f), 12.0f);
        abstractC1711LBd.A03 = A00(Math.min((abstractC1711LBd.A04 * 0.18f) + 0.82f + abstractC1711LBd.A0A, 1.0f), abstractC1711LBd.A03, 0.002f, j3);
        abstractC1711LBd.A00 = (abstractC1711LBd.A03 * ((AbstractC1600L6t.A02(abstractC1711LBd) / 2.0f) * 0.82f)) / 50.0f;
        float f9 = abstractC1711LBd.A0D + (((c5156Mhv.A08 + abstractC1711LBd.A0B) * f8) / 1.6666667E7f);
        abstractC1711LBd.A0D = f9;
        abstractC1711LBd.A01 += (c5156Mhv.A01 * f8) / 1.6666667E7f;
        float f10 = abstractC1711LBd.A06;
        if (f10 < 75.0f) {
            if (f10 <= -75.0f) {
                abstractC1711LBd.A07 = 1.0f;
            }
            i = abstractC1711LBd.A0Y;
            if (i >= 2 && ((int) (f9 / 180.0f)) != ((int) (abstractC1711LBd.A0X / 180.0f))) {
                i++;
                abstractC1711LBd.A0Y = i;
            }
            abstractC1711LBd.A0X = f9;
            if (i > 4) {
                abstractC1711LBd.A0Y = 0;
                i = 0;
            }
            f = c5156Mhv.A02;
            num = abstractC1711LBd.A0R;
            if (num == 0Rv.A0N) {
                fPow = ((float) Math.pow((float) Math.sin((float) ((((double) f10) * 3.141592653589793d) / 75.0d)), 2.0d)) + 0.5f;
                if (i >= 2) {
                    fA00 = A00(0.0f, f10, Math.max(f * fPow, 1.0f), j3);
                } else {
                    f2 = abstractC1711LBd.A07 * fPow;
                    fA00 = Math.max(Math.min(f10 + (((f2 * f) * f8) / 1.6666667E7f), 75.0f), -75.0f);
                }
            } else if (num != 0Rv.A0j || f == 0.0f) {
                fA00 = A00(0.0f, f10, Math.max(f, 1.0f), j3);
            } else {
                f2 = abstractC1711LBd.A07;
                fA00 = Math.max(Math.min(f10 + (((f2 * f) * f8) / 1.6666667E7f), 75.0f), -75.0f);
            }
            abstractC1711LBd.A06 = fA00;
            Path path = abstractC1711LBd.A0L;
            path.reset();
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(0.0f, 0.0f, 35.0f, direction);
            Path path2 = abstractC1711LBd.A0K;
            path2.reset();
            path2.addCircle(0.0f, 0.0f, 50.0f, direction);
            float f11 = (abstractC1711LBd.A04 * 0.25f * 0.4f) + (abstractC1711LBd.A0E * 0.25f * 16.0f);
            float f12 = c5156Mhv.A04;
            fMin = Math.min((f11 * f12) + 1.0f, 1.25f);
            f3 = (f12 * 0.14999998f) + 1.0f;
            f4 = abstractC1711LBd.A0W;
            if (f4 >= 2.0f) {
                abstractC1711LBd.A02 = -1.0f;
            } else if (f4 <= 0.0f) {
                abstractC1711LBd.A02 = 1.0f;
            }
            float f13 = f4 + (abstractC1711LBd.A02 * 0.01f);
            abstractC1711LBd.A0W = f13;
            iRint = (int) Math.rint(f13);
            fArr = abstractC1711LBd.A0V;
            if (iRint != 0) {
                fArr[0] = f3;
                if (iRint != 1) {
                    fArr[1] = f3;
                    fArr[2] = fMin;
                } else {
                    fArr[1] = fMin;
                }
                float[] fArr2 = abstractC1711LBd.A0U;
                fArr2[0] = A00(fArr[0], fArr2[0], 0.01f, j3);
                fArr2[1] = A00(fArr[1], fArr2[1], 0.01f, j3);
                fArr2[2] = A00(fArr[2], fArr2[2], 0.01f, j3);
                f5 = abstractC1711LBd.A0A;
                if (f5 > abstractC1711LBd.A08) {
                    f6 = f5 <= 0.001f ? 1.0f : -1.0f;
                    abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
                }
                abstractC1711LBd.A09 = f6;
                abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
            }
            fArr[0] = fMin;
            fArr[1] = f3;
            fArr[2] = f3;
            float[] fArr3 = abstractC1711LBd.A0U;
            fArr3[0] = A00(fArr[0], fArr3[0], 0.01f, j3);
            fArr3[1] = A00(fArr[1], fArr3[1], 0.01f, j3);
            fArr3[2] = A00(fArr[2], fArr3[2], 0.01f, j3);
            f5 = abstractC1711LBd.A0A;
            if (f5 > abstractC1711LBd.A08) {
                if (f5 <= 0.001f) {
                }
                abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
            }
            abstractC1711LBd.A09 = f6;
            abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
        }
        abstractC1711LBd.A07 = -1.0f;
        abstractC1711LBd.A0Y++;
        i = abstractC1711LBd.A0Y;
        if (i >= 2) {
            i++;
            abstractC1711LBd.A0Y = i;
        }
        abstractC1711LBd.A0X = f9;
        if (i > 4) {
            abstractC1711LBd.A0Y = 0;
            i = 0;
        }
        f = c5156Mhv.A02;
        num = abstractC1711LBd.A0R;
        if (num == 0Rv.A0N) {
            fPow = ((float) Math.pow((float) Math.sin((float) ((((double) f10) * 3.141592653589793d) / 75.0d)), 2.0d)) + 0.5f;
            if (i >= 2) {
                fA00 = A00(0.0f, f10, Math.max(f * fPow, 1.0f), j3);
            } else {
                f2 = abstractC1711LBd.A07 * fPow;
                fA00 = Math.max(Math.min(f10 + (((f2 * f) * f8) / 1.6666667E7f), 75.0f), -75.0f);
            }
        } else {
            if (num != 0Rv.A0j) {
            }
            fA00 = A00(0.0f, f10, Math.max(f, 1.0f), j3);
        }
        abstractC1711LBd.A06 = fA00;
        Path path3 = abstractC1711LBd.A0L;
        path3.reset();
        Path.Direction direction2 = Path.Direction.CW;
        path3.addCircle(0.0f, 0.0f, 35.0f, direction2);
        Path path4 = abstractC1711LBd.A0K;
        path4.reset();
        path4.addCircle(0.0f, 0.0f, 50.0f, direction2);
        float f14 = (abstractC1711LBd.A04 * 0.25f * 0.4f) + (abstractC1711LBd.A0E * 0.25f * 16.0f);
        float f15 = c5156Mhv.A04;
        fMin = Math.min((f14 * f15) + 1.0f, 1.25f);
        f3 = (f15 * 0.14999998f) + 1.0f;
        f4 = abstractC1711LBd.A0W;
        if (f4 >= 2.0f) {
            abstractC1711LBd.A02 = -1.0f;
        } else if (f4 <= 0.0f) {
            abstractC1711LBd.A02 = 1.0f;
        }
        float f16 = f4 + (abstractC1711LBd.A02 * 0.01f);
        abstractC1711LBd.A0W = f16;
        iRint = (int) Math.rint(f16);
        fArr = abstractC1711LBd.A0V;
        if (iRint != 0) {
            fArr[0] = f3;
            if (iRint != 1) {
                fArr[1] = f3;
                fArr[2] = fMin;
            } else {
                fArr[1] = fMin;
            }
            float[] fArr4 = abstractC1711LBd.A0U;
            fArr4[0] = A00(fArr[0], fArr4[0], 0.01f, j3);
            fArr4[1] = A00(fArr[1], fArr4[1], 0.01f, j3);
            fArr4[2] = A00(fArr[2], fArr4[2], 0.01f, j3);
            f5 = abstractC1711LBd.A0A;
            if (f5 > abstractC1711LBd.A08) {
                if (f5 <= 0.001f) {
                }
                abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
            }
            abstractC1711LBd.A09 = f6;
            abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
        }
        fArr[0] = fMin;
        fArr[1] = f3;
        fArr[2] = f3;
        float[] fArr5 = abstractC1711LBd.A0U;
        fArr5[0] = A00(fArr[0], fArr5[0], 0.01f, j3);
        fArr5[1] = A00(fArr[1], fArr5[1], 0.01f, j3);
        fArr5[2] = A00(fArr[2], fArr5[2], 0.01f, j3);
        f5 = abstractC1711LBd.A0A;
        if (f5 > abstractC1711LBd.A08) {
            if (f5 <= 0.001f) {
            }
            abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
        }
        abstractC1711LBd.A09 = f6;
        abstractC1711LBd.A0A = f5 + (abstractC1711LBd.A09 * abstractC1711LBd.A0P.A03);
    }

    public static final void A04(AbstractC1711LBd abstractC1711LBd, Integer num) {
        C5156Mhv c5156Mhv;
        if (abstractC1711LBd.A0R != num) {
            abstractC1711LBd.A0R = num;
            switch (num.intValue()) {
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    c5156Mhv = new C5156Mhv(1.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0013f, 0.0f, 1.0f);
                    break;
                case 3:
                    c5156Mhv = new C5156Mhv(1.0f, 0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.25f);
                    break;
                case 4:
                    c5156Mhv = new C5156Mhv(1.0f, 0.3f, 2.0f, 0.0f, 0.0f, 3.0f, 0.001f, 1.0f, 1.0f);
                    break;
                case 5:
                    c5156Mhv = new C5156Mhv(1.0f, 0.0f, 4.0f, 0.3f, 1.0f, 0.0f, 0.001f, 0.0f, 1.0f);
                    break;
                default:
                    c5156Mhv = new C5156Mhv(0.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
                    break;
            }
            abstractC1711LBd.A0Q = c5156Mhv;
        }
    }

    public final void A05() {
        if (this.A0T) {
            Choreographer.getInstance().removeFrameCallback(this.A0O);
            this.A0T = false;
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(1297412515);
        super.onDetachedFromWindow();
        A05();
        05s.A0C(-1665155838, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        super.onDraw(canvas);
        A01(canvas, new NL1(canvas, this, AbstractC1600L6t.A02(this) / 2.0f, AbstractC1600L6t.A03(this) / 2.0f, (this.A0P.A04 * 0.05f) + 1.0f));
        this.A0I.reset();
        this.A0H.reset();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(1428374511);
        super.onSizeChanged(i, i2, i3, i4);
        A03(this, this.A0Z);
        A02(this);
        invalidate();
        05s.A0C(-1743219331, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        csz.A0n(view);
        super.onVisibilityChanged(view, i);
        if (!isShown()) {
            A05();
        } else {
            if (this.A0T) {
                return;
            }
            Choreographer.getInstance().postFrameCallback(this.A0O);
            this.A0T = true;
        }
    }
}
