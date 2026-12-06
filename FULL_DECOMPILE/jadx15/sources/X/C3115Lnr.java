package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3115Lnr extends 1NX {
    public int A00;
    public emx A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public 1Jx render(2Gk r36) {
        Function0 function0;
        20X r2 = Fv3.A0S(r36, 0);
        1Rt r25 = 2H1.A0V(r2, Fv6.A0u(15));
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A01;
        Integer num = 0Rv.A00;
        Integer num2 = 0Rv.A01;
        1S9 r16 = Fv5.A0u();
        1Rt r15 = Fv6.A0O(r2, 2J6.A0H());
        ArrayList arrayListA0z2 = 001.A0z();
        int i = this.A00;
        Function0 function1 = this.A05;
        boolean z = this.A07;
        boolean z2 = this.A08;
        Integer num3 = this.A02;
        csz.A0q(emxVar, 0);
        csz.A0g(function1);
        C3392LsK c3392LsK = new C3392LsK();
        c3392LsK.A01 = emxVar;
        c3392LsK.A03 = num;
        c3392LsK.A00 = i;
        c3392LsK.A04 = function1;
        c3392LsK.A05 = z;
        c3392LsK.A06 = z2;
        c3392LsK.A02 = num3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c3392LsK);
        Integer num4 = this.A03;
        if (num4 != null && (function0 = this.A06) != null) {
            int iIntValue = num4.intValue();
            boolean z3 = this.A09;
            C3392LsK c3392LsK2 = new C3392LsK();
            c3392LsK2.A01 = emxVar;
            c3392LsK2.A03 = num2;
            c3392LsK2.A00 = iIntValue;
            c3392LsK2.A04 = function0;
            c3392LsK2.A05 = z3;
            c3392LsK2.A06 = false;
            c3392LsK2.A02 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3392LsK2);
        }
        Integer num5 = this.A04;
        if (num5 != null) {
            arrayListA0z2.add(new C3307Lqx(emxVar, 2Qs.A02, null, num5.intValue()));
        }
        arrayListA0z.add(new 2IP(r15, r16, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
