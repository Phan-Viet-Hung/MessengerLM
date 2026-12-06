package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* JADX INFO: renamed from: X.LAg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1690LAg extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ float A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ float[] A02;
    public final /* synthetic */ int[] A03;

    public C1690LAg(Integer num, float[] fArr, int[] iArr, float f) {
        this.A01 = num;
        this.A00 = f;
        this.A03 = iArr;
        this.A02 = fArr;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i, int i2) {
        float f;
        float f2;
        boolean z = this.A01.intValue() == 0;
        float f3 = this.A00;
        if (z) {
            f = -f3;
            f2 = i2;
        } else {
            f = f3 + i2;
            f2 = 0.0f;
        }
        return new LinearGradient(0.0f, f, 0.0f, f2, this.A03, this.A02, Shader.TileMode.CLAMP);
    }
}
