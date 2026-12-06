package X;

import android.graphics.RuntimeShader;
import android.view.View;

/* JADX INFO: renamed from: X.Mq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnLayoutChangeListenerC5447Mq2 implements View.OnLayoutChangeListener {
    public final /* synthetic */ RuntimeShader A00;

    public ViewOnLayoutChangeListenerC5447Mq2(RuntimeShader runtimeShader) {
        this.A00 = runtimeShader;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        float fA03;
        float fA02;
        if (view != null) {
            view.removeOnLayoutChangeListener(this);
            fA02 = AbstractC1600L6t.A02(view);
            fA03 = AbstractC1600L6t.A03(view);
        } else {
            fA03 = 1000.0f;
            fA02 = 1000.0f;
        }
        this.A00.setFloatUniform("iResolution", fA02, fA03);
    }
}
