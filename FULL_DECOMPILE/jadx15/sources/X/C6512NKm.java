package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NKm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6512NKm extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final float A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6512NKm(float f, float f2, int i) {
        super(0);
        this.$t = i;
        if (i != 0) {
            this.A00 = f;
            this.A01 = f2;
        } else {
            this.A01 = f;
            this.A00 = f2;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        float f;
        switch (this.$t) {
            case 0:
                f = (this.A01 - (11.0f * this.A00)) / 12.0f;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                f = (this.A00 * 2.0f) + this.A01;
                break;
            default:
                return null;
        }
        return Float.valueOf(f);
    }
}
