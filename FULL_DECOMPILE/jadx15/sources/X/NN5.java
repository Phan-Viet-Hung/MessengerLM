package X;

import android.graphics.RuntimeShader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN5 extends Vuw implements Function1 {
    public final /* synthetic */ 1PX $currentTime;
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ 2Ks $this_render;
    public final /* synthetic */ iDS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN5(RuntimeShader runtimeShader, 1PX r3, 2Ks r4, iDS ids) {
        super(1);
        this.$this_render = r4;
        this.$currentTime = r3;
        this.$shader = runtimeShader;
        this.this$0 = ids;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1RE r6 = AbstractC1601L6u.A0j(obj);
        Unit unit = Unit.INSTANCE;
        r6.A02(new C6619NOq(this.$shader, this.$this_render, this.this$0), new Object[]{unit});
        2Ks.A03(this.$currentTime, r6, new NPW(this.$shader));
        return unit;
    }
}
