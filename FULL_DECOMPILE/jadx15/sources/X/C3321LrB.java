package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LrB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3321LrB extends 1NX {
    public String A00;
    public String A01;
    public List A02;
    public Function0 A03;

    private final 2IP A03(65P r60) {
        20X r2 = 1Rt.A02;
        1Rt r49 = 2H1.A02(r2);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r32 = 2H1.A0V(r2, Fv5.A0u());
        2JS r37 = 2JS.A04;
        ArrayList arrayListA0z2 = 001.A0z();
        List list = this.A02;
        int size = list.size();
        Float fA0i = ANR.A0i();
        if (size > 1) {
            C3213LpR c3213LpR = new C3213LpR();
            c3213LpR.A00 = list;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3213LpR);
        } else {
            arrayListA0z2.add(new C3354Lri(8f3.A04((String) QJb.A0x(list), (java.util.Map) null), 2QL.A0Q(Fv4.A0S(r2, 2J6.A0K()), (1S9) null, (Float) null, fA0i, (Float) null), null, null, null));
        }
        1Rt r39 = Fv6.A0L(2QL.A0Q(r2, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 2J6.A0F());
        ArrayList arrayListA0z3 = 001.A0z();
        String str = this.A00;
        MGV mgv = MGV.A02;
        MGY mgy = MGY.A2d;
        1QN r13 = 1QN.A07;
        1RT r15 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r13, null, r15, mgy, mgv, gqK, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        String str2 = this.A01;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r13, null, r15, MGY.A2p, MGV.A0D, gqK, str2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z2.add(new Gad(2QL.A0Q(r2, (1S9) null, fA0i, fA0i, (Float) null), 7HS.A0y, (Integer) null, AbstractC5346Mmq.A0N(r60, MGY.A2n, null), str, (Function1) null, 12, 1, true));
        arrayListA0z.add(new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r37, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        arrayListA0z.add(new 2IP(AbstractC5346Mmq.A0H(r60, 2H1.A02(Fv5.A0U(r2, 1)), MGY.A3D, null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        return new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r6) {
        csz.A0n(r6);
        if (this.A03 == null) {
            return A03(r6);
        }
        2IP r4 = A03(r6);
        Integer num = 0Rv.A01;
        return AbstractC1600L6t.A0c(r4, 1Rt.A02, new Y8J(num, 0Rv.A00, num), C6612NOj.A03(this, 64), null);
    }
}
