package X;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNL extends Vuw implements Function1 {
    public final /* synthetic */ float $heartBottomPx;
    public final /* synthetic */ float $highestBottomPx;
    public final /* synthetic */ float $lowerRowCenterXPx;
    public final /* synthetic */ float $lowerRowCenterYPx;
    public final /* synthetic */ float $radiusPx;
    public final /* synthetic */ hVi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNL(hVi hvi, float f, float f2, float f3, float f4, float f5) {
        super(1);
        this.$highestBottomPx = f;
        this.$heartBottomPx = f2;
        this.this$0 = hvi;
        this.$lowerRowCenterXPx = f3;
        this.$lowerRowCenterYPx = f4;
        this.$radiusPx = f5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA00 = 001.A00(obj);
        return Boolean.valueOf(hVi.A02(this.this$0, this.$highestBottomPx, this.$heartBottomPx, this.$lowerRowCenterXPx, this.$lowerRowCenterYPx, this.$radiusPx, iA00));
    }
}
