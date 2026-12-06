package X;

import android.graphics.LinearGradient;
import android.graphics.PointF;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* JADX INFO: renamed from: X.LAh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1691LAh extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ PointF A00;
    public final /* synthetic */ PointF A01;
    public final /* synthetic */ float[] A02;
    public final /* synthetic */ int[] A03;

    public C1691LAh(PointF pointF, PointF pointF2, float[] fArr, int[] iArr) {
        this.A01 = pointF;
        this.A00 = pointF2;
        this.A03 = iArr;
        this.A02 = fArr;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i, int i2) {
        PointF pointF = this.A01;
        float f = i;
        float f2 = pointF.x * f;
        float f3 = i2;
        float f4 = pointF.y * f3;
        PointF pointF2 = this.A00;
        return new LinearGradient(f2, f4, pointF2.x * f, pointF2.y * f3, this.A03, this.A02, Shader.TileMode.CLAMP);
    }
}
