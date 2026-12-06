package X;

import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import android.view.ViewGroup;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.msys.thread.aibot.nullstate.view.AiBotNullStateSpaceView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mmw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5352Mmw implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5352Mmw(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Number number;
        switch (this.$t) {
            case 0:
                csz.A0n(valueAnimator);
                number = (Number) AbstractC1602L6v.A11(valueAnimator);
                float fFloatValue = number.floatValue();
                C4629MXd c4629MXd = (C4629MXd) this.A00;
                c4629MXd.A00 = fFloatValue;
                LAZ laz = c4629MXd.A01;
                if (laz != null) {
                    laz.A01(fFloatValue);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(valueAnimator);
                number = (Number) AbstractC1602L6v.A11(valueAnimator);
                ((C4352MLz) Fv3.A0w(this.A00)).A00(number.floatValue());
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(valueAnimator);
                ((Function1) this.A00).invoke(AbstractC1602L6v.A11(valueAnimator));
                ((View) this.A01).invalidate();
                return;
            case 3:
                csz.A0q(valueAnimator, 0);
                float fA00 = AbstractC1603L6w.A00(valueAnimator);
                PathMeasure pathMeasure = new PathMeasure((Path) this.A00, false);
                float[] fArr = new float[2];
                pathMeasure.getPosTan(pathMeasure.getLength() * fA00, fArr, null);
                View view = (View) this.A01;
                view.setTranslationX(fArr[0]);
                view.setTranslationY(fArr[1]);
                return;
            case 4:
                int iA01 = 4HX.A01((ValueAnimator) this.A01);
                View view2 = (View) this.A00;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                layoutParams.height = iA01;
                view2.setLayoutParams(layoutParams);
                return;
            case 5:
                int iA02 = 4HX.A01((ValueAnimator) this.A00);
                AiBotNullStateSpaceView aiBotNullStateSpaceView = (AiBotNullStateSpaceView) this.A01;
                aiBotNullStateSpaceView.A00 = iA02;
                aiBotNullStateSpaceView.requestLayout();
                return;
            case 6:
                csz.A0q(valueAnimator, 0);
                1PX r2 = ((C4695Ma2) this.A01).A05;
                Object animatedValue = valueAnimator.getAnimatedValue();
                csz.A0t(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                r2.A00(animatedValue);
                fum fumVar = (fum) this.A00;
                if (fumVar != null) {
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    csz.A0t(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                    fumVar.invoke(animatedValue2, false);
                    return;
                }
                return;
            default:
                csz.A0n(valueAnimator);
                Number number2 = (Number) AbstractC1602L6v.A11(valueAnimator);
                float fFloatValue2 = number2.floatValue();
                ((1PX) this.A00).A00(number2);
                Fv4.A1G((1PX) this.A01, 1.0f - fFloatValue2);
                return;
        }
        AbstractC1600L6t.A1X(this.A01, number);
    }
}
