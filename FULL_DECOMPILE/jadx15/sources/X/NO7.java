package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO7 extends Vuw implements Function1 {
    public final /* synthetic */ Function0 $acknowledge;
    public final /* synthetic */ 1PX $alpha;
    public final /* synthetic */ 1PX $backRotation;
    public final /* synthetic */ 1PX $backScale;
    public final /* synthetic */ 1PX $backTranslationX;
    public final /* synthetic */ 1PX $backTranslationY;
    public final /* synthetic */ int $cardIndex;
    public final /* synthetic */ 2np $flyoutAnimator;
    public final /* synthetic */ boolean $reduceMotion;
    public final /* synthetic */ 1PX $rotation;
    public final /* synthetic */ 1PX $scale;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ int $tileLengthPx;
    public final /* synthetic */ 1PX $translationX;
    public final /* synthetic */ 1PX $translationY;
    public final /* synthetic */ C3538Luh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO7(2Gk r2, 1PX r3, 1PX r4, 1PX r5, 1PX r6, 1PX r7, 1PX r8, 1PX r9, 1PX r10, 1PX r11, 2np r12, C3538Luh c3538Luh, Function0 function0, int i, int i2, boolean z) {
        super(1);
        this.$acknowledge = function0;
        this.$flyoutAnimator = r12;
        this.this$0 = c3538Luh;
        this.$reduceMotion = z;
        this.$cardIndex = i;
        this.$this_render = r2;
        this.$tileLengthPx = i2;
        this.$backRotation = r3;
        this.$backScale = r4;
        this.$backTranslationX = r5;
        this.$backTranslationY = r6;
        this.$translationX = r7;
        this.$translationY = r8;
        this.$rotation = r9;
        this.$scale = r10;
        this.$alpha = r11;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        csz.A0n(obj);
        this.$acknowledge.invoke();
        2np r15 = this.$flyoutAnimator;
        C3538Luh c3538Luh = this.this$0;
        boolean z = this.$reduceMotion;
        int i = this.$cardIndex;
        C3538Luh.A03(this.$this_render, this.$backRotation, this.$backScale, this.$backTranslationX, this.$backTranslationY, this.$translationX, this.$translationY, this.$rotation, this.$scale, this.$alpha, r15, MC0.REACTION_PRACTICE, c3538Luh, i, this.$tileLengthPx, z);
        return Unit.INSTANCE;
    }
}
