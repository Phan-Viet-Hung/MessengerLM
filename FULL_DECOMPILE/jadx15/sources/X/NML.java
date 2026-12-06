package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NML extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NML(int i, Object obj, int i2, int i3, int i4) {
        super(0);
        this.$t = i4;
        this.A03 = obj;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object invoke() throws 0S4 {
        int iA00;
        switch (this.$t) {
            case 0:
                int i = this.A00;
                int i2 = this.A01;
                int i3 = this.A02;
                9A6 r3 = 9A6.A00();
                AbstractC1602L6v.A1C(r3, i);
                r3.setStroke(i3, i2);
                return r3;
            case TonePalette.NEUTRAL /* 1 */:
                enN enn = (enN) this.A03;
                if (enN.A0z(enn, this.A00)) {
                    int i4 = this.A02;
                    if (i4 < 1) {
                        i4 = 1;
                    }
                    enN.A0f(enn, i4);
                    int i5 = this.A01;
                    if (i5 < 1) {
                        i5 = 1;
                    }
                    enN.A0e(enn, i5);
                    enN.A0K(enn).set(true);
                    enN.A0Z(enn);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                List listA00 = NCK.A00(((MPJ) this.A03).A01, 19);
                int i6 = this.A00;
                int i7 = this.A02;
                int i8 = this.A01;
                ArrayList arrayListA02 = 39B.A02(listA00);
                int i9 = 0;
                for (Object obj : listA00) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    ArenaMarketOutcome arenaMarketOutcome = (ArenaMarketOutcome) obj;
                    String str = arenaMarketOutcome.A0F;
                    if (i9 == 0) {
                        iA00 = i6;
                    } else if (i9 != 1) {
                        iA00 = i9 != 2 ? AbstractC4982Mer.A00(arenaMarketOutcome.A0B, str) : i8;
                    } else {
                        iA00 = i7;
                    }
                    18l.A1P(str, Integer.valueOf(iA00), arrayListA02);
                    i9 = i10;
                }
                return 4NS.A0E(arrayListA02);
            case 3:
                Integer num = 0Rv.A02;
                C5303Mly c5303Mly = (C5303Mly) this.A03;
                return new N13(new C6070N0s(c5303Mly.A02, this.A02, this.A01, this.A00), new N1Q(c5303Mly, 2), num, AbstractC1601L6u.A17(c5303Mly, "((^(?:> ?)+)(.*\\S.*)((\\r\\n)|\\r|\\n)?)(^(?:> ?)+(.*)((\\r\\n)|\\r|\\n)?)*"), true, false, true, false);
            default:
                Integer num2 = 0Rv.A03;
                C5303Mly c5303Mly2 = (C5303Mly) this.A03;
                return new N13(new C6070N0s(c5303Mly2.A02, this.A02, this.A01, this.A00), N13.A08, num2, AbstractC1601L6u.A17(c5303Mly2, 18j.A00(1104)), true, true, true, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NML(C5303Mly c5303Mly, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A03 = c5303Mly;
        this.A02 = i;
        this.A01 = 1;
        this.A00 = -1;
    }
}
