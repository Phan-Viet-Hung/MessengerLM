package X;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.widget.ImageView;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPW extends Vuw implements Function3 {
    public final /* synthetic */ RuntimeShader $shader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPW(RuntimeShader runtimeShader) {
        super(3);
        this.$shader = runtimeShader;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        QKI qki = (QKI) obj;
        ImageView imageView = (ImageView) obj2;
        long jA04 = 001.A04(obj3);
        csz.A0n(qki);
        csz.A0o(imageView);
        this.$shader.setFloatUniform("iTime", (jA04 % 100000) / 1000.0f);
        imageView.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.$shader, "background"));
        return qki.A00(C6557NMf.A02(imageView, 141));
    }
}
