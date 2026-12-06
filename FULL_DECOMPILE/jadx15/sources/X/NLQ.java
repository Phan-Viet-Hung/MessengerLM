package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLQ extends Vuw implements Function0 {
    public final /* synthetic */ long $frameWidth;
    public final /* synthetic */ float $handleWidthInPx;
    public final /* synthetic */ 2Vu $leftHandlePositionPx$delegate;
    public final /* synthetic */ 2Vu $rightHandlePositionPx$delegate;
    public final /* synthetic */ 2Vu $scrollViewOffset$delegate;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3476Ltg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLQ(2Gk r2, 2Vu r3, 2Vu r4, 2Vu r5, C3476Ltg c3476Ltg, float f, long j) {
        super(0);
        this.this$0 = c3476Ltg;
        this.$this_render = r2;
        this.$frameWidth = j;
        this.$handleWidthInPx = f;
        this.$rightHandlePositionPx$delegate = r3;
        this.$scrollViewOffset$delegate = r4;
        this.$leftHandlePositionPx$delegate = r5;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        C3476Ltg c3476Ltg = this.this$0;
        Float f = c3476Ltg.A06;
        float fFloatValue = f != null ? f.floatValue() * c3476Ltg.A0B.size() * this.$this_render.Fzs(this.$frameWidth) : 0.0f;
        float fFloatValue2 = (AbstractC1602L6v.A0z(this.$rightHandlePositionPx$delegate).floatValue() + AbstractC1602L6v.A0z(this.$scrollViewOffset$delegate).intValue()) - (this.$handleWidthInPx * 2.0f);
        float fFloatValue3 = AbstractC1602L6v.A0z(this.$leftHandlePositionPx$delegate).floatValue() + AbstractC1602L6v.A0z(this.$scrollViewOffset$delegate).intValue();
        if (fFloatValue3 > fFloatValue2) {
            fFloatValue3 = fFloatValue2;
        }
        return Float.valueOf(1Zw.A03(fFloatValue, fFloatValue3, fFloatValue2));
    }
}
