package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNG extends Vuw implements Function1 {
    public final /* synthetic */ int $iconColor;
    public final /* synthetic */ float $iconSizePx;
    public final /* synthetic */ float $strokeWidthPx;
    public final /* synthetic */ 65P $this_buttonContent;
    public final /* synthetic */ C3525LuU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNG(65P r2, C3525LuU c3525LuU, float f, float f2, int i) {
        super(1);
        this.$this_buttonContent = r2;
        this.this$0 = c3525LuU;
        this.$iconSizePx = f;
        this.$iconColor = i;
        this.$strokeWidthPx = f2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        eif eifVar = (eif) obj;
        csz.A0n(eifVar);
        eif.A02(eifVar, eEC.A00, new NOV(this.$this_buttonContent, eifVar, this.this$0, this.$iconSizePx, this.$strokeWidthPx, this.$iconColor, 2));
        return Unit.INSTANCE;
    }
}
