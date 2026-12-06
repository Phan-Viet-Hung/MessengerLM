package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KdJ implements 0V4, Function1 {
    public final int $t;

    public KdJ(int i) {
        this.$t = i;
    }

    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return new IBj(7Br.A0P(obj));
            case TonePalette.NEUTRAL /* 1 */:
                return new IBu(7Br.A0P(obj));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new IHn(7Br.A0P(obj));
            default:
                return null;
        }
    }
}
