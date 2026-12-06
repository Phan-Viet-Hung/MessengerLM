package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP8 extends Vuw implements fum {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP8(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        super(2);
        this.$t = i;
        this.A00 = j;
        this.A03 = obj;
        this.A05 = z;
        this.A04 = obj4;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.$t;
        List list = (List) obj2;
        csz.A0n(obj);
        csz.A0o(list);
        1Rt r2 = 2H1.A0A(Fv3.A0T(), Fv5.A06(2Zc.A00(this.A00)));
        Object obj3 = this.A03;
        boolean z = this.A05;
        Object obj4 = this.A04;
        Object obj5 = this.A01;
        NNW nnw = new NNW(i != 0 ? 5 : 4, this.A02, obj, obj5, obj4, obj3, z);
        C2880Lk4 c2880Lk4 = new C2880Lk4();
        c2880Lk4.A02 = list;
        c2880Lk4.A00 = 2;
        c2880Lk4.A01 = r2;
        c2880Lk4.A03 = nnw;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2880Lk4;
    }
}
