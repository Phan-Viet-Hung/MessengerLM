package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KfG extends Vuz implements 1X5 {
    public final int $t;
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KfG(int i, 5Bx r3) {
        super(6, r3);
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        KfG kfG;
        if (this.$t != 0) {
            boolean zA1V = 001.A1V(obj4);
            kfG = new KfG(1, (5Bx) obj6);
            kfG.A00 = obj;
            kfG.A01 = obj2;
            kfG.A02 = obj3;
            kfG.A04 = zA1V;
        } else {
            boolean zA1V2 = 001.A1V(obj3);
            kfG = new KfG(0, (5Bx) obj6);
            kfG.A00 = obj;
            kfG.A01 = obj2;
            kfG.A04 = zA1V2;
            kfG.A02 = obj4;
        }
        kfG.A03 = obj5;
        return kfG.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        if (this.$t != 0) {
            List list = (List) this.A00;
            Set set = (Set) this.A01;
            String str = (String) this.A02;
            boolean z = this.A04;
            JHs jHs = (JHs) this.A03;
            04M.A01(obj);
            return new Iqf(jHs, J2N.A00, str, list, set, z, false);
        }
        Collection collection = (Collection) this.A00;
        List list2 = (List) this.A01;
        boolean z2 = this.A04;
        JEP jep = (JEP) this.A02;
        Iterable iterable = (Iterable) this.A03;
        04M.A01(obj);
        ArrayList arrayListA1D = QJb.A1D(iterable, collection);
        csz.A0o(list2);
        csz.A0g(jep);
        Iom iom = new Iom();
        iom.A02 = arrayListA1D;
        iom.A01 = list2;
        iom.A03 = z2;
        iom.A00 = jep;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iom;
    }
}
