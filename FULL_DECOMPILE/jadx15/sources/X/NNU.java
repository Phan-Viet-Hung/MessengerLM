package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNU extends Vuw implements Function1 {
    public final /* synthetic */ float $canvasSize;
    public final /* synthetic */ float $degree;
    public final /* synthetic */ float $iconSize;
    public final /* synthetic */ float $percentage;
    public final /* synthetic */ float $strokeWidth;
    public final /* synthetic */ 65P $this_loadingIndicator;
    public final /* synthetic */ C3289Lqf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNU(65P r2, C3289Lqf c3289Lqf, float f, float f2, float f3, float f4, float f5) {
        super(1);
        this.$canvasSize = f;
        this.$this_loadingIndicator = r2;
        this.this$0 = c3289Lqf;
        this.$percentage = f2;
        this.$iconSize = f3;
        this.$strokeWidth = f4;
        this.$degree = f5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1Rz r7 = (1Rz) obj;
        csz.A0n(r7);
        r7.A00(new TlD(AbstractC5346Mmq.A0H(this.$this_loadingIndicator, Fv6.A0J(Fv5.A0P(1Rt.A02, this.$canvasSize), this.$canvasSize), MGY.A3c, null), new NN8(this.$this_loadingIndicator, this.$iconSize, this.$strokeWidth, this.$degree)));
        r7.A00(C3289Lqf.A03(new FzE(0SF.A0C((int) this.$percentage, "%"), 16)));
        return Unit.INSTANCE;
    }
}
