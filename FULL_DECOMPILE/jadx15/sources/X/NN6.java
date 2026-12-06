package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN6 extends Vuw implements Function1 {
    public final /* synthetic */ int $compactWidthPx;
    public final /* synthetic */ int $expandedIconStartPaddingPx;
    public final /* synthetic */ int $iconWidthPx;
    public final /* synthetic */ C4326MKx $spec;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN6(C4326MKx c4326MKx, int i, int i2, int i3) {
        super(1);
        this.$spec = c4326MKx;
        this.$compactWidthPx = i;
        this.$expandedIconStartPaddingPx = i2;
        this.$iconWidthPx = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA00 = 001.A00(obj);
        int i = this.$spec.A00;
        int i2 = this.$compactWidthPx;
        int i3 = this.$expandedIconStartPaddingPx;
        int i4 = (i2 - this.$iconWidthPx) / 2;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = i - i2;
        if (i5 < 1) {
            i5 = 1;
        }
        return Float.valueOf(20T.A01(i3 + ((i4 - i3) * Dhg.A00(i - iA00, i5))) - this.$expandedIconStartPaddingPx);
    }
}
