package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN7 extends Vuw implements Function1 {
    public final /* synthetic */ int $activeColor;
    public final /* synthetic */ int $inactiveColor;
    public final /* synthetic */ float $progress;
    public final /* synthetic */ float $strokeWidthPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN7(int i, int i2, float f, float f2) {
        super(1);
        this.$strokeWidthPx = f;
        this.$inactiveColor = i;
        this.$progress = f2;
        this.$activeColor = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eif eifVar = (eif) obj;
        csz.A0n(eifVar);
        float fA01 = Dhi.A01(eifVar.A00.A00);
        float f = this.$strokeWidthPx;
        float f2 = (fA01 - f) / 2.0f;
        eif.A00(eifVar, new dMc(this.$inactiveColor), new dMh(eifVar.A03(), f2), f, 0);
        eif.A00(eifVar, new dMc(this.$activeColor), eAj.A00(f2, -90.0f, (this.$progress * 360.0f) - 90.0f, eifVar.A03()), this.$strokeWidthPx, 1);
        return Unit.INSTANCE;
    }
}
