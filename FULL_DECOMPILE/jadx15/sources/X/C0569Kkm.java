package X;

import app.hushmessenger.extension.TonePalette;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Kkm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0569Kkm extends Vuw implements Function0 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0569Kkm(int i) {
        super(0);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return Boolean.valueOf(18k.A0E(System.currentTimeMillis()) - 1794423751 < 1209600);
            case TonePalette.NEUTRAL /* 1 */:
                return Collections.newSetFromMap(7Br.A1A());
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 6:
                return Unit.INSTANCE;
            case 5:
                return ((34y) 190.A03(114798)).A01(0ZN.A00(), 34z.A0A);
            case 7:
                return Integer.valueOf(Jcf.A00());
            default:
                return null;
        }
    }
}
