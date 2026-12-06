package X;

import android.graphics.RuntimeShader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NMy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6576NMy extends Vuw implements Function1 {
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ 2Ks $this_render;
    public final /* synthetic */ GWz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6576NMy(RuntimeShader runtimeShader, 2Ks r3, GWz gWz) {
        super(1);
        this.$this_render = r3;
        this.this$0 = gWz;
        this.$shader = runtimeShader;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1RE r5 = AbstractC1601L6u.A0j(obj);
        Unit unit = Unit.INSTANCE;
        r5.A02(new Hjy(this.$shader, this.this$0), new Object[]{unit});
        2Ks.A03(this.this$0.A03, r5, new L7C(2));
        2Ks.A03(this.this$0.A04, r5, new NPX(this.$shader));
        return unit;
    }
}
