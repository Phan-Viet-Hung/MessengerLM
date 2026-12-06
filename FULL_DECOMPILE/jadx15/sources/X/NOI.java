package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOI extends Vuw implements Function1 {
    public final int $t;
    public final boolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOI(boolean z, int i) {
        super(1);
        this.$t = i;
        this.A00 = z;
    }

    public static void A00(2Vu r1, int i, boolean z) {
        r1.A04(new NOI(z, i));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zA1V;
        switch (this.$t) {
            case 5:
                ML3 ml3 = (ML3) obj;
                csz.A0n(ml3);
                if (this.A00) {
                    ml3.A00 = C3598Lvf.A0A;
                    ml3.A01 = C3598Lvf.A0B;
                }
                break;
            case 12:
                zA1V = 001.A1V(obj);
                boolean z = this.A00;
                if (z != zA1V) {
                    zA1V = z;
                }
                return Boolean.valueOf(zA1V);
            case 13:
                Db7 db7 = (Db7) obj;
                csz.A0n(db7);
                BbN bbNB3m = db7.B3m();
                csz.A0t(bbNB3m, ANQ.A00(933));
                bbNB3m.A02.A00.A0J(!this.A00);
                break;
            case 15:
                69K r9 = (69K) obj;
                csz.A0n(r9);
                boolean z2 = this.A00;
                java.util.Map map = r9.A04;
                Integer num = r9.A00;
                Integer num2 = r9.A02;
                Integer num3 = r9.A01;
                boolean z3 = r9.A06;
                String str = r9.A03;
                csz.A0n(map);
                return new 69K(num, num2, num3, str, map, z2, z3);
            default:
                zA1V = this.A00;
                return Boolean.valueOf(zA1V);
        }
        return Unit.INSTANCE;
    }
}
