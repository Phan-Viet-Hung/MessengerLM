package X;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLP extends Vuw implements Function0 {
    public final /* synthetic */ 1PX $colorPickerAlpha;
    public final /* synthetic */ 2np $colorPickerAnimator;
    public final /* synthetic */ float $colorPickerHiddenOffsetPx;
    public final /* synthetic */ 1PX $colorPickerTranslationY;
    public final /* synthetic */ 2np $didRenderColorPickerLastFrame;
    public final /* synthetic */ 2Vu $shouldRenderColorPicker;
    public final /* synthetic */ C3605Lvm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLP(1PX r2, 1PX r3, 2np r4, 2np r5, 2Vu r6, C3605Lvm c3605Lvm, float f) {
        super(0);
        this.$colorPickerAnimator = r4;
        this.$colorPickerHiddenOffsetPx = f;
        this.this$0 = c3605Lvm;
        this.$shouldRenderColorPicker = r6;
        this.$didRenderColorPickerLastFrame = r5;
        this.$colorPickerTranslationY = r2;
        this.$colorPickerAlpha = r3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        2np r6;
        ValueAnimator valueAnimatorOfFloat;
        Dhj.A14(this.$colorPickerAnimator);
        float f = this.$colorPickerHiddenOffsetPx;
        if (!this.this$0.A07.A0O) {
            if (Fv7.A1a(this.$didRenderColorPickerLastFrame)) {
                if (this.this$0.A07.A0C) {
                    r6 = this.$colorPickerAnimator;
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    1PX r4 = this.$colorPickerTranslationY;
                    1PX r3 = this.$colorPickerAlpha;
                    2Vu r2 = this.$shouldRenderColorPicker;
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.addUpdateListener(new RsX(r4, r3, f, 5));
                    C1677L9t.A00(valueAnimatorOfFloat, r2, 11);
                } else {
                    Fv4.A1G(this.$colorPickerTranslationY, f);
                    Fv4.A1G(this.$colorPickerAlpha, 0.0f);
                    L82.A02(this.$shouldRenderColorPicker, 25);
                }
            }
            AbstractC1601L6u.A1Q(this.$didRenderColorPickerLastFrame, this.this$0.A07.A0O);
            return C6559NMh.A00(this.$colorPickerAnimator, 124);
        }
        L82.A02(this.$shouldRenderColorPicker, 24);
        r6 = this.$colorPickerAnimator;
        valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        1PX r5 = this.$colorPickerTranslationY;
        1PX r7 = this.$colorPickerAlpha;
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new RsX(r5, r7, f, 4));
        0Hq.A00(valueAnimatorOfFloat);
        r6.A03(valueAnimatorOfFloat);
        AbstractC1601L6u.A1Q(this.$didRenderColorPickerLastFrame, this.this$0.A07.A0O);
        return C6559NMh.A00(this.$colorPickerAnimator, 124);
    }
}
