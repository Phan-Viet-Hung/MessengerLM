package X;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.view.View;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPV extends Vuw implements Function3 {
    public final /* synthetic */ RuntimeShader $shader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPV(RuntimeShader runtimeShader) {
        super(3);
        this.$shader = runtimeShader;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        QKI qki = (QKI) obj;
        View view = (View) obj2;
        long jA04 = 001.A04(obj3);
        csz.A0n(qki);
        csz.A0o(view);
        this.$shader.setFloatUniform("iTime", (jA04 % 100000) / 1000.0f);
        view.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.$shader, "background"));
        return qki.A00(C6566NMo.A07(103));
    }
}
