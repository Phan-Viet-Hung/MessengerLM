package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMC extends Vuw implements Function0 {
    public final int $t;
    public final boolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMC(boolean z, int i) {
        super(0);
        this.$t = i;
        this.A00 = z;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A00) {
                    return new C5715MuN();
                }
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            default:
                z = this.A00;
                break;
            case 4:
                z = !this.A00;
                break;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMC() {
        super(0);
        this.$t = 0;
        this.A00 = false;
    }
}
