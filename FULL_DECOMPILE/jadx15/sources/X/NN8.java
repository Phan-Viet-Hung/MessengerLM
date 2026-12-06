package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN8 extends Vuw implements Function1 {
    public final /* synthetic */ float $degree;
    public final /* synthetic */ float $iconSize;
    public final /* synthetic */ float $strokeWidth;
    public final /* synthetic */ 65P $this_loadingIndicator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN8(65P r2, float f, float f2, float f3) {
        super(1);
        this.$iconSize = f;
        this.$this_loadingIndicator = r2;
        this.$strokeWidth = f2;
        this.$degree = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eif eifVar = (eif) obj;
        csz.A0n(eifVar);
        float f = this.$iconSize;
        eif.A02(eifVar, eEC.A00, new NNM(eifVar, this.$this_loadingIndicator, this.$degree, f, this.$strokeWidth, 1));
        return Unit.INSTANCE;
    }
}
