package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* JADX INFO: renamed from: X.LAf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1689LAf extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;

    public C1689LAf(float f, int i, int i2) {
        this.A00 = f;
        this.A01 = i;
        this.A02 = i2;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i, int i2) {
        float fA03 = i2 <= 0 ? 1.0f : 1Zw.A03(this.A00 / i2, 0.0f, 1.0f);
        int i3 = this.A01;
        int[] iArr = {i3, i3, this.A02};
        float[] fArrA1b = AbstractC1600L6t.A1b(0.0f, 3);
        fArrA1b[1] = fA03;
        fArrA1b[2] = 1.0f;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, iArr, fArrA1b, Shader.TileMode.CLAMP);
    }
}
