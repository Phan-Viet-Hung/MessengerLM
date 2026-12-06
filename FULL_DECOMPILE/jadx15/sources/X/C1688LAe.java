package X;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* JADX INFO: renamed from: X.LAe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1688LAe extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C3398LsQ A01;

    public C1688LAe(C3398LsQ c3398LsQ, float f) {
        this.A00 = f;
        this.A01 = c3398LsQ;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i, int i2) {
        float f = this.A00;
        int i3 = this.A01.A01;
        return new LinearGradient(0.0f, 0.0f, 0.0f, f, 1xk.A06(i3, Color.alpha(0)), 1xk.A06(i3, 230), Shader.TileMode.CLAMP);
    }
}
