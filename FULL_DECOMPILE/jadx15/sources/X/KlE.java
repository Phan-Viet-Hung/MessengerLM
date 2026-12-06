package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlE extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlE(K5y k5y, Function1 function1) {
        super(0);
        this.$t = 1;
        this.A02 = true;
        this.A01 = k5y;
        this.A00 = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                if (!18n.A1U(((IzO) this.A01).A03.A01)) {
                    Object obj = this.A00;
                    if (obj != null) {
                        return obj;
                    }
                } else if (this.A02) {
                    return CZ8.A03;
                }
                return CZ8.A02;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A02) {
                    K5y k5y = (K5y) this.A01;
                    K5y.A07(k5y, (Function1) this.A00, k5y.A0I.A01);
                } else {
                    18l.A1V(false, (Function1) this.A00);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new KmD(5, this.A00, this.A01, this.A02);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlE(int i, Object obj, Object obj2, boolean z) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = z;
    }
}
