package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.Choreographer;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.util.Random;

/* JADX INFO: renamed from: X.LBe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1712LBe extends View implements LifecycleOwner {
    public static final RadialGradient A0L;
    public static final RadialGradient A0M;
    public static final RadialGradient A0N;
    public static final RadialGradient A0O;
    public static final RadialGradient A0P;
    public static final RadialGradient A0Q = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-16738616, 38600}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
    public static final RadialGradient A0R;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public long A07;
    public Paint A08;
    public RectF A09;
    public RectF A0A;
    public RectF A0B;
    public RectF A0C;
    public RectF A0D;
    public RectF A0E;
    public RectF A0F;
    public Lifecycle A0G;
    public LifecycleRegistry A0H;
    public iUD A0I;
    public Random A0J;
    public boolean A0K;

    static {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        A0P = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-5902106, 10875110}, new float[]{0.0f, 1.0f}, tileMode);
        A0R = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-14298266, 2478950}, new float[]{0.0f, 1.0f}, tileMode);
        A0L = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-9546271, 7230945}, new float[]{0.0f, 1.0f}, tileMode);
        A0O = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-7900161, 8877055}, new float[]{0.0f, 1.0f}, tileMode);
        A0N = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-353321, 16423895}, new float[]{0.0f, 1.0f}, tileMode);
        A0M = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{-7691, 1090511349, 16769525}, new float[]{0.0f, 0.4f, 1.0f}, tileMode);
    }

    public static final void A00(Canvas canvas, RadialGradient radialGradient, AbstractC1712LBe abstractC1712LBe, float f, float f2, float f3, float f4) {
        abstractC1712LBe.A08.setShader(radialGradient);
        int[] iArr = AbstractC1711LBd.A0d;
        AbstractC1711LBd.A01(canvas, new NLS(canvas, abstractC1712LBe, f, f2, f3, f4, 1));
    }

    public static void A01(RectF rectF, View view, float f, float f2) {
        float f3 = f2 / 2.0f;
        rectF.set((view.getWidth() / 2.0f) - f, view.getHeight() - f3, (view.getWidth() / 2.0f) + f, view.getHeight() + f3);
    }

    public Lifecycle getLifecycle() {
        return this.A0G;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        super.onDraw(canvas);
        int[] iArr = AbstractC1711LBd.A0d;
        AbstractC1711LBd.A01(canvas, C6570NMs.A00(canvas, this, 0));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = 05s.A06(1507169481);
        super.onSizeChanged(i, i2, i3, i4);
        float fA02 = (AbstractC1600L6t.A02(this) * 4.0f) / 5.0f;
        float fA03 = (AbstractC1600L6t.A03(this) * 0.5f) / 2.0f;
        float f = (fA02 * 2.0f) / 3.0f;
        this.A0E.set((-fA02) / 3.0f, AbstractC1600L6t.A03(this) - fA03, f, AbstractC1600L6t.A03(this) + fA03);
        float f2 = fA02 / 2.0f;
        this.A0D.set((AbstractC1600L6t.A02(this) / 2.0f) - f2, AbstractC1600L6t.A03(this) - fA03, (AbstractC1600L6t.A02(this) / 2.0f) + f2, AbstractC1600L6t.A03(this) + fA03);
        this.A0F.set(AbstractC1600L6t.A02(this) - f, AbstractC1600L6t.A03(this) - fA03, AbstractC1600L6t.A02(this) + ((fA02 * 1.0f) / 3.0f), AbstractC1600L6t.A03(this) + fA03);
        float fA04 = AbstractC1600L6t.A02(this) * 1.2f;
        float f3 = fA04 / 2.0f;
        float fA05 = ((AbstractC1600L6t.A03(this) * 5.0f) / 10.0f) / 2.0f;
        this.A09.set((AbstractC1600L6t.A02(this) / 2.0f) - f3, AbstractC1600L6t.A03(this) - fA05, (AbstractC1600L6t.A02(this) / 2.0f) + f3, AbstractC1600L6t.A03(this) + fA05);
        A01(this.A0C, this, f3, (AbstractC1600L6t.A03(this) * 4.0f) / 10.0f);
        A01(this.A0B, this, f3, AbstractC1600L6t.A03(this) * 0.18f);
        A01(this.A0A, this, f3, AbstractC1600L6t.A03(this) * 0.083f);
        05s.A0C(2081272947, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        boolean z = false;
        csz.A0q(view, 0);
        super.onVisibilityChanged(view, i);
        if (isShown()) {
            if (this.A0K) {
                return;
            }
            Choreographer.getInstance().postFrameCallback(this.A0I);
            z = true;
        } else if (!this.A0K) {
            return;
        } else {
            Choreographer.getInstance().removeFrameCallback(this.A0I);
        }
        this.A0K = z;
    }
}
