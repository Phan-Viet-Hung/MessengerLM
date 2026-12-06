package X;

import java.util.List;
import java.util.Set;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KfE extends Vuz implements 1X3 {
    public final int $t;
    public Object A00;
    public Object A01;
    public boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfE(int i, 5Bx r3) {
        super(4, r3);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        KfE kfE;
        if (this.$t != 0) {
            boolean zA1V = 001.A1V(obj3);
            kfE = new KfE(1, (5Bx) obj4);
            kfE.A00 = obj;
            kfE.A01 = obj2;
            kfE.A02 = zA1V;
        } else {
            boolean zA1V2 = 001.A1V(obj2);
            kfE = new KfE(0, (5Bx) obj4);
            kfE.A00 = obj;
            kfE.A02 = zA1V2;
            kfE.A01 = obj3;
        }
        return kfE.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        Object obj2 = this.A00;
        if (i == 0) {
            boolean z = this.A02;
            Object obj3 = this.A01;
            04M.A01(obj);
            return new 0Li(obj2, Boolean.valueOf(z), obj3);
        }
        List list = (List) obj2;
        Set set = (Set) this.A01;
        boolean z2 = this.A02;
        04M.A01(obj);
        csz.A0n(list);
        csz.A0o(set);
        Iog iog = new Iog();
        iog.A00 = list;
        iog.A01 = set;
        iog.A02 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iog;
    }
}
