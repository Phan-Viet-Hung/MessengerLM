package X;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.LAc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1686LAc extends ShapeDrawable.ShaderFactory {
    public final int $t;

    public C1686LAc(int i) {
        this.$t = i;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public Shader resize(int i, int i2) {
        switch (this.$t) {
            case 0:
                float f = i;
                return new RadialGradient(f * 0.15f, i2 * 0.85f, f, AbstractC5299Mlt.A00, AbstractC5299Mlt.A01, Shader.TileMode.CLAMP);
            case TonePalette.NEUTRAL /* 1 */:
                return new RadialGradient(i / 2.0f, i2 / 2.0f, Math.max(i, i2) / 2.0f, C3517LuM.A04, C3517LuM.A05, Shader.TileMode.CLAMP);
            default:
                return super.resize(i, i2);
        }
    }
}
