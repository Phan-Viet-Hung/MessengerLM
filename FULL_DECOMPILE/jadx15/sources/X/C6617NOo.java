package X;

import android.graphics.RuntimeShader;
import android.view.View;

/* JADX INFO: renamed from: X.NOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6617NOo extends Vuw implements fum {
    public final /* synthetic */ RuntimeShader $shader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6617NOo(RuntimeShader runtimeShader) {
        super(2);
        this.$shader = runtimeShader;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj2;
        csz.A0n(obj);
        csz.A0o(view);
        Dhh.A14(view, -3355444);
        view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5447Mq2(this.$shader));
        return AbstractC1600L6t.A0a(new Fws(view, 19));
    }
}
