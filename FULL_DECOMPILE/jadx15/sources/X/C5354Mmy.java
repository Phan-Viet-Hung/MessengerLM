package X;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: X.Mmy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5354Mmy implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final Object A03;

    public C5354Mmy(Object obj, float f, float f2, float f3, int i) {
        this.$t = i;
        this.A00 = f;
        this.A03 = obj;
        this.A01 = f2;
        this.A02 = f3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.$t == 0) {
            csz.A0n(valueAnimator);
            float fA00 = AbstractC1603L6w.A00(valueAnimator);
            float f = ((this.A00 - 1.0f) * fA00) + 1.0f;
            View view = (View) this.A03;
            if (view != null) {
                view.setScaleX(f);
                view.setScaleY(f);
                view.setTranslationX(this.A01 * fA00);
                view.setTranslationY(this.A02 * fA00);
                return;
            }
            return;
        }
        csz.A0n(valueAnimator);
        LBT lbt = (LBT) this.A03;
        lbt.A02 = AbstractC1603L6w.A00(valueAnimator);
        float animatedFraction = valueAnimator.getAnimatedFraction();
        lbt.A06 = (int) (animatedFraction < 0.5f ? 255.0f * animatedFraction : (1.0f - animatedFraction) * 255.0f);
        int i = lbt.A07;
        if (i > 0 && lbt.A08 == i && valueAnimator.getAnimatedFraction() > 0.5f) {
            lbt.A06 = Math.max(lbt.A06, 32);
            lbt.A02 = Math.min(lbt.A02, this.A01);
        }
        float f2 = lbt.A02;
        float f3 = this.A00;
        float f4 = f3 - this.A02;
        float f5 = f2 - (f4 * 0.5f);
        lbt.A03 = f5;
        if (f5 <= f4) {
            float f6 = f5 + f4;
            lbt.A03 = f6;
            if (f6 > f3) {
                lbt.A03 = f6 - f4;
            }
        }
        float animatedFraction2 = valueAnimator.getAnimatedFraction() - 0.5f;
        if (animatedFraction2 <= 0.0f) {
            animatedFraction2 += 1.0f;
        }
        lbt.A09 = (int) (animatedFraction2 < 0.5f ? 255.0f * animatedFraction2 : 255.0f * (1.0f - animatedFraction2));
        lbt.invalidate();
    }
}
