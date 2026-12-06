package X;

import android.graphics.RuntimeShader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NMw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6574NMw extends Vuw implements Function1 {
    public final /* synthetic */ 1PX $currentTime;
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ 2Ks $this_render;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6574NMw(RuntimeShader runtimeShader, 1PX r3, 2Ks r4) {
        super(1);
        this.$this_render = r4;
        this.$currentTime = r3;
        this.$shader = runtimeShader;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1RE r4 = AbstractC1601L6u.A0j(obj);
        Unit unit = Unit.INSTANCE;
        r4.A02(new C6617NOo(this.$shader), new Object[]{unit});
        2Ks.A03(this.$currentTime, r4, new NPV(this.$shader));
        return unit;
    }
}
