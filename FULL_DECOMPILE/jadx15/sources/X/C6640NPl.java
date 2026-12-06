package X;

import kotlin.Unit;

/* JADX INFO: renamed from: X.NPl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6640NPl extends Vuw implements 1X4 {
    public final /* synthetic */ int $numItems;
    public final /* synthetic */ C3469LtZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6640NPl(C3469LtZ c3469LtZ, int i) {
        super(5);
        this.this$0 = c3469LtZ;
        this.$numItems = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zA1V = 001.A1V(obj);
        ((Number) obj3).longValue();
        HqD.A1O(obj4, obj5);
        if (zA1V) {
            C3469LtZ c3469LtZ = this.this$0;
            if (!c3469LtZ.A03.A03) {
                Fv3.A1Z(c3469LtZ.A06, this.$numItems);
            }
        }
        return Unit.INSTANCE;
    }
}
