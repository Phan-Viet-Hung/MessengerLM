package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NPm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6641NPm extends Vuw implements 1X4 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6641NPm(Object obj, int i) {
        super(5);
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        switch (this.$t) {
            case 0:
                Dhg.A1I(obj);
                int iA00 = 001.A00(obj2);
                int iA01 = 001.A00(obj3);
                HqD.A1O(obj4, obj5);
                Fv3.A1Z(((C3469LtZ) this.A00).A08, (iA01 - 1) - iA00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ((Number) obj3).longValue();
                HqD.A1O(obj4, obj5);
                ((2np) this.A00).A02();
                break;
            default:
                ((Number) obj3).longValue();
                HqD.A1O(obj4, obj5);
                ((MZZ) this.A00).A00((short) 2);
                break;
        }
        return Unit.INSTANCE;
    }
}
