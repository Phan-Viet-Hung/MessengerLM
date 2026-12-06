package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO2 extends Vuw implements Function1 {
    public final /* synthetic */ 1PX $cardAlpha;
    public final /* synthetic */ 1PX $cardRotation;
    public final /* synthetic */ 1PX $cardScaleX;
    public final /* synthetic */ 1PX $cardScaleY;
    public final /* synthetic */ 1PX $cardTranslationX;
    public final /* synthetic */ 1PX $cardTranslationY;
    public final /* synthetic */ float $containerWidth;
    public final /* synthetic */ 2np $flight;
    public final /* synthetic */ 2Vu $isConsumed;
    public final /* synthetic */ float $previewSize;
    public final /* synthetic */ 1PX $profileAlpha;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3565Lv8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO2(2Gk r2, 1PX r3, 1PX r4, 1PX r5, 1PX r6, 1PX r7, 1PX r8, 1PX r9, 2np r10, 2Vu r11, C3565Lv8 c3565Lv8, float f, float f2) {
        super(1);
        this.$flight = r10;
        this.this$0 = c3565Lv8;
        this.$profileAlpha = r3;
        this.$previewSize = f;
        this.$cardAlpha = r4;
        this.$this_render = r2;
        this.$containerWidth = f2;
        this.$isConsumed = r11;
        this.$cardTranslationX = r5;
        this.$cardTranslationY = r6;
        this.$cardRotation = r7;
        this.$cardScaleX = r8;
        this.$cardScaleY = r9;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1R7 r0 = Fv3.A0L(obj);
        2np r9 = this.$flight;
        C3565Lv8 c3565Lv8 = this.this$0;
        1PX r2 = this.$profileAlpha;
        float f = this.$previewSize;
        1PX r3 = this.$cardAlpha;
        2Gk r1 = this.$this_render;
        float f2 = this.$containerWidth;
        2Vu r10 = this.$isConsumed;
        C3565Lv8.A04(r0.A00(), r1, r2, r3, this.$cardTranslationX, this.$cardTranslationY, this.$cardRotation, this.$cardScaleX, this.$cardScaleY, r9, r10, c3565Lv8, f, f2, true);
        return Unit.INSTANCE;
    }
}
