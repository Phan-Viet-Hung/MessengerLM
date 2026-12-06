package X;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NM1 extends Vuw implements Function0 {
    public final /* synthetic */ 1PX $alpha;
    public final /* synthetic */ MLO $backPose;
    public final /* synthetic */ 1PX $backRotation;
    public final /* synthetic */ 1PX $backScale;
    public final /* synthetic */ 1PX $backTranslationX;
    public final /* synthetic */ 1PX $backTranslationY;
    public final /* synthetic */ 2np $fingerAnimator;
    public final /* synthetic */ 1PX $fingerTranslationY;
    public final /* synthetic */ 3su $mdsTheme;
    public final /* synthetic */ boolean $reduceMotion;
    public final /* synthetic */ 1PX $rotation;
    public final /* synthetic */ 1PX $scale;
    public final /* synthetic */ MC0 $step;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ 1PX $translationX;
    public final /* synthetic */ 1PX $translationY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NM1(3su r2, 2Gk r3, 1PX r4, 1PX r5, 1PX r6, 1PX r7, 1PX r8, 1PX r9, 1PX r10, 1PX r11, 1PX r12, 1PX r13, 2np r14, MC0 mc0, MLO mlo, boolean z) {
        super(0);
        this.$translationX = r4;
        this.$translationY = r5;
        this.$rotation = r6;
        this.$scale = r7;
        this.$alpha = r8;
        this.$fingerTranslationY = r9;
        this.$backRotation = r10;
        this.$backPose = mlo;
        this.$backScale = r11;
        this.$backTranslationX = r12;
        this.$this_render = r3;
        this.$backTranslationY = r13;
        this.$reduceMotion = z;
        this.$step = mc0;
        this.$fingerAnimator = r14;
        this.$mdsTheme = r2;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        1PX r0 = this.$translationX;
        Float fValueOf = Float.valueOf(0.0f);
        r0.A00(fValueOf);
        this.$translationY.A00(fValueOf);
        this.$rotation.A00(fValueOf);
        1PX r1 = this.$scale;
        Float fA0d = 7Bs.A0d();
        r1.A00(fA0d);
        this.$alpha.A00(fA0d);
        this.$fingerTranslationY.A00(fValueOf);
        Fv4.A1G(this.$backRotation, this.$backPose.A00);
        Fv4.A1G(this.$backScale, this.$backPose.A01);
        Fv4.A1G(this.$backTranslationX, AbstractC1602L6v.A03(this.$this_render, this.$backPose.A03));
        Fv4.A1G(this.$backTranslationY, AbstractC1602L6v.A03(this.$this_render, this.$backPose.A04));
        if (!this.$reduceMotion && this.$step == MC0.INTRO) {
            2np r5 = this.$fingerAnimator;
            ValueAnimator valueAnimatorA0J = AbstractC1602L6v.A0J(AbstractC1600L6t.A1b(0.0f, 2), -Fv5.A02(this.$this_render, 4.0d));
            1PX r2 = this.$fingerTranslationY;
            Fv7.A15(valueAnimatorA0J, 800L);
            valueAnimatorA0J.setRepeatCount(-1);
            valueAnimatorA0J.setRepeatMode(2);
            L7F.A01(valueAnimatorA0J, r2, 12);
            0Hq.A00(valueAnimatorA0J);
            r5.A03(valueAnimatorA0J);
        }
        return C1629L7w.A00(this.$fingerAnimator, 85);
    }
}
