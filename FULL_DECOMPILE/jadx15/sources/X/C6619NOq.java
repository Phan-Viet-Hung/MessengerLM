package X;

import android.graphics.RuntimeShader;
import android.widget.ImageView;

/* JADX INFO: renamed from: X.NOq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6619NOq extends Vuw implements fum {
    public final /* synthetic */ RuntimeShader $shader;
    public final /* synthetic */ 2Ks $this_render;
    public final /* synthetic */ iDS this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6619NOq(RuntimeShader runtimeShader, 2Ks r3, iDS ids) {
        super(2);
        this.$shader = runtimeShader;
        this.$this_render = r3;
        this.this$0 = ids;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ImageView imageView = (ImageView) obj2;
        boolean zA1S = 18m.A1S(obj, imageView);
        imageView.setImageDrawable(Fv3.A08(-3355444));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setOutlineProvider(new W2L(this.$this_render, this.this$0, 0));
        imageView.setClipToOutline(zA1S);
        imageView.setAlpha(0.1f);
        this.$shader.setFloatUniform("iResolution", AbstractC1602L6v.A03(this.$this_render, this.this$0.A01), AbstractC1602L6v.A03(this.$this_render, this.this$0.A01));
        return C6557NMf.A00(imageView, 140);
    }
}
