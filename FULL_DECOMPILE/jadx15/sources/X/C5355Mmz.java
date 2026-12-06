package X;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mmz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5355Mmz implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C5355Mmz(Object obj, Object obj2, Object obj3, Object obj4, float f, int i) {
        this.$t = i;
        this.A02 = obj2;
        this.A04 = obj4;
        this.A00 = f;
        this.A03 = obj3;
        this.A01 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fA00;
        float f;
        float interpolation;
        1PX r1;
        float interpolation2;
        float interpolation3;
        switch (this.$t) {
            case 0:
                csz.A0n(valueAnimator);
                fA00 = AbstractC1603L6w.A00(valueAnimator);
                float interpolation4 = ((DecelerateInterpolator) this.A02).getInterpolation(fA00);
                C5046Mfx c5046Mfx = (C5046Mfx) this.A04;
                Fv4.A1G(c5046Mfx.A0C, c5046Mfx.A00 * interpolation4);
                Fv4.A1G(c5046Mfx.A0D, (-c5046Mfx.A04) * interpolation4);
                Fv4.A1G(c5046Mfx.A0A, c5046Mfx.A05 * interpolation4);
                1PX r3 = c5046Mfx.A0B;
                float f2 = this.A00;
                f = 1.0f;
                if (fA00 <= f2) {
                    interpolation3 = ((c5046Mfx.A01 - 0.3f) * ((OvershootInterpolator) this.A03).getInterpolation(fA00 / f2)) + 0.3f;
                } else {
                    interpolation3 = c5046Mfx.A01 * (1.0f - ((AccelerateDecelerateInterpolator) this.A01).getInterpolation((fA00 - f2) / (1.0f - f2)));
                }
                Fv4.A1G(r3, interpolation3);
                r1 = c5046Mfx.A09;
                interpolation2 = f - ((AccelerateDecelerateInterpolator) this.A01).getInterpolation(fA00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(valueAnimator);
                fA00 = AbstractC1603L6w.A00(valueAnimator);
                float interpolation5 = ((DecelerateInterpolator) this.A02).getInterpolation(fA00);
                eaK eak = (eaK) this.A04;
                Fv4.A1G(eak.A0A, eak.A00 * interpolation5);
                Fv4.A1G(eak.A0B, (-eak.A02) * interpolation5);
                Fv4.A1G(eak.A08, eak.A03 * interpolation5);
                1PX r4 = eak.A09;
                float f3 = this.A00;
                f = 1.0f;
                if (fA00 <= f3) {
                    interpolation = ((eak.A01 - 0.3f) * ((OvershootInterpolator) this.A03).getInterpolation(fA00 / f3)) + 0.3f;
                } else {
                    interpolation = eak.A01 * (1.0f - ((AccelerateDecelerateInterpolator) this.A01).getInterpolation((fA00 - f3) / (1.0f - f3)));
                }
                Fv4.A1G(r4, interpolation);
                r1 = eak.A07;
                interpolation2 = f - ((AccelerateDecelerateInterpolator) this.A01).getInterpolation(fA00);
                break;
            default:
                csz.A0n(valueAnimator);
                Number number = (Number) AbstractC1602L6v.A11(valueAnimator);
                float fFloatValue = number.floatValue();
                ((1PX) this.A01).A00(number);
                1PX r2 = (1PX) this.A02;
                float f4 = this.A00;
                float f5 = 1.0f - fFloatValue;
                Fv4.A1G(r2, f4 * f5);
                Fv4.A1G((1PX) this.A03, f5);
                r1 = (1PX) this.A04;
                interpolation2 = f4 * fFloatValue;
                break;
        }
        Fv4.A1G(r1, interpolation2);
    }
}
