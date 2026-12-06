package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNH extends Vuw implements Function1 {
    public final /* synthetic */ float $arcLength;
    public final /* synthetic */ long $iconSize;
    public final /* synthetic */ float $plannerIconPadding;
    public final /* synthetic */ float $plannerIconStrokeWidth;
    public final /* synthetic */ 65P $this_spinning;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNH(65P r2, float f, float f2, float f3, long j) {
        super(1);
        this.$iconSize = j;
        this.$this_spinning = r2;
        this.$plannerIconStrokeWidth = f;
        this.$plannerIconPadding = f2;
        this.$arcLength = f3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eif eifVar = (eif) obj;
        csz.A0n(eifVar);
        long jA03 = eifVar.A03();
        long j = this.$iconSize;
        1PW r0 = this.$this_spinning.Ctt();
        csz.A0o(r0);
        eif.A00(eifVar, new dMc(AbstractC5346Mmq.A06(this.$this_spinning, MGY.A2n, null)), eAj.A00(((2J6.A00(r0, j) - this.$plannerIconStrokeWidth) / 2.0f) - this.$plannerIconPadding, 0.0f, this.$arcLength, jA03), this.$plannerIconStrokeWidth, 1);
        return Unit.INSTANCE;
    }
}
