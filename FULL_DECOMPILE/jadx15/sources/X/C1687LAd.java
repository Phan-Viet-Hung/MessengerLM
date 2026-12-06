package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* JADX INFO: renamed from: X.LAd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1687LAd extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ boolean A00;
    public final /* synthetic */ int[] A01;

    public C1687LAd(int[] iArr, boolean z) {
        this.A00 = z;
        this.A01 = iArr;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i, int i2) {
        boolean z = this.A00;
        Float fA0i = ANR.A0i();
        Float fValueOf = Float.valueOf(i);
        Float f = fA0i;
        if (z) {
            f = fValueOf;
            fValueOf = fA0i;
        }
        return new LinearGradient(f.floatValue(), 0.0f, fValueOf.floatValue(), 0.0f, this.A01, C1694LAk.A05, Shader.TileMode.CLAMP);
    }
}
