package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2836LjM extends 1NX {
    public emx A00;
    public dI9 A01;
    public Function0 A02;
    public boolean A03;

    public 1Jx render(2Gk r28) {
        2JS r15 = Fv3.A0r(r28, 0);
        20X r9 = 1Rt.A02;
        long jA0E = 2J6.A0E();
        1Rt r10 = C6610NOh.A00(2H1.A0m(r9, Fv5.A0r(), 1S9.A06(jA0E)), this, 32);
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A00;
        boolean z = this.A03;
        csz.A0q(emxVar, 0);
        C2654LgQ c2654LgQ = new C2654LgQ();
        c2654LgQ.A00 = emxVar;
        c2654LgQ.A01 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2654LgQ);
        1Rt r17 = Fv6.A0T(r9, jA0E);
        ArrayList arrayListA0z2 = 001.A0z();
        dI9 di9 = this.A01;
        String str = di9.A00;
        long jA04 = 2J6.A04();
        C4850Mch c4850Mch = emxVar.A0O;
        arrayListA0z2.add(8hY.A0j(r28, str, C4850Mch.A00(c4850Mch, 1js.A1h), jA04));
        String str2 = di9.A03;
        if (str2.length() > 0) {
            arrayListA0z2.add(8hY.A0j(r28, str2, C4850Mch.A00(c4850Mch, 1js.A2C), 2J6.A05()));
        }
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r10, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
