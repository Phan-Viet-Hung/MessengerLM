package X;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6549NLx extends Vuw implements Function0 {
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
    public final /* synthetic */ 2np $tapView;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3565Lv8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6549NLx(2Gk r2, 1PX r3, 1PX r4, 1PX r5, 1PX r6, 1PX r7, 1PX r8, 1PX r9, 2np r10, 2np r11, 2Vu r12, C3565Lv8 c3565Lv8, float f, float f2) {
        super(0);
        this.this$0 = c3565Lv8;
        this.$tapView = r10;
        this.$flight = r11;
        this.$profileAlpha = r3;
        this.$previewSize = f;
        this.$cardAlpha = r4;
        this.$this_render = r2;
        this.$containerWidth = f2;
        this.$isConsumed = r12;
        this.$cardTranslationX = r5;
        this.$cardTranslationY = r6;
        this.$cardRotation = r7;
        this.$cardScaleX = r8;
        this.$cardScaleY = r9;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        C3565Lv8 c3565Lv8 = this.this$0;
        if (!c3565Lv8.A08) {
            return null;
        }
        2np r11 = this.$flight;
        1PX r4 = this.$profileAlpha;
        float f = this.$previewSize;
        1PX r5 = this.$cardAlpha;
        2Gk r3 = this.$this_render;
        float f2 = this.$containerWidth;
        2Vu r12 = this.$isConsumed;
        1PX r6 = this.$cardTranslationX;
        1PX r7 = this.$cardTranslationY;
        1PX r8 = this.$cardRotation;
        1PX r9 = this.$cardScaleX;
        1PX r10 = this.$cardScaleY;
        2np r0 = this.$tapView;
        C3565Lv8.A04(r0 != null ? (View) Fv3.A0u(r0) : null, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, c3565Lv8, f, f2, false);
        return null;
    }
}
