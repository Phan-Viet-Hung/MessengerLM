package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ln5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3067Ln5 extends 1NX {
    public int A00;
    public emx A01;
    public List A02;
    public java.util.Map A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;

    public 1Jx render(2Gk r23) {
        1S9 r13;
        20X r12 = Fv3.A0S(r23, 0);
        ArrayList arrayListA0z = 001.A0z();
        List list = this.A02;
        int size = list.size();
        java.util.Map map = this.A03;
        if (size + map.size() == 1) {
            long j = C3526LuV.A06;
            r13 = null;
            arrayListA0z.add(new C3526LuV(this.A01, null, C6557NMf.A02(this, 45), false, false, false));
        } else {
            emx emxVar = this.A01;
            Function1 function1 = this.A04;
            Integer numValueOf = Integer.valueOf(this.A00);
            C6610NOh c6610NOhA03 = C6610NOh.A03(this, 54);
            boolean z = this.A07;
            Function1 function2 = this.A05;
            r13 = null;
            HqD.A1P(emxVar, list, function1, c6610NOhA03);
            csz.A0l(function2);
            csz.A0m(map);
            C3116Lns c3116Lns = new C3116Lns();
            c3116Lns.A00 = emxVar;
            c3116Lns.A04 = list;
            c3116Lns.A06 = function1;
            c3116Lns.A01 = numValueOf;
            c3116Lns.A08 = c6610NOhA03;
            c3116Lns.A03 = null;
            c3116Lns.A02 = null;
            c3116Lns.A09 = z;
            c3116Lns.A07 = function2;
            c3116Lns.A05 = map;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3116Lns);
        }
        return new 2IP(r12, r13, r13, r13, r13, r13, r13, r13, arrayListA0z, false);
    }
}
