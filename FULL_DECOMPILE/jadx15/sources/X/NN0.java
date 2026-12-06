package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NN0 extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NN0(Object obj, int i, int i2) {
        super(1);
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iA00;
        int i;
        switch (this.$t) {
            case 0:
                iA00 = 001.A00(obj);
                i = this.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                iA00 = 001.A00(obj);
                i = -this.A00;
                break;
            default:
                java.util.Map map = (java.util.Map) obj;
                csz.A0n(map);
                5G1 r3 = (5G1) this.A01;
                r3.A0F.execute(new NB9(r3, map, this.A00));
                return Unit.INSTANCE;
        }
        return Integer.valueOf(i * 001.A00(AbstractC1601L6u.A10((Function1) this.A01, iA00)));
    }
}
