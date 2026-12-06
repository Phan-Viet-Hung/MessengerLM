package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lfe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2607Lfe extends 1NX {
    public emx A00;

    public 1Jx render(2Gk r28) {
        20X r5 = Fv3.A0S(r28, 0);
        1Rt r3 = Fv5.A0Q(2QL.A06(r5), 100.0f);
        emx emxVar = this.A00;
        1Rt r17 = 2Jv.A09(20Y.A0T(20Y.A0G(r3, C4850Mch.A00(emxVar.A0O, 1js.A0K)), C6608NOf.A01(4)), "android.widget.ProgressBar");
        2JS r20 = 2JS.A04;
        2JR r11 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        1Rt r6 = 2H1.A08(r5, 100.0f);
        ArrayList arrayListA0z2 = 001.A0z();
        long jA0B = 2J6.A0B();
        C2658LgU c2658LgU = new C2658LgU();
        c2658LgU.A01 = emxVar;
        c2658LgU.A00 = jA0B;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c2658LgU);
        arrayListA0z.add(new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r11, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r17, (1S9) null, (1S9) null, r20, (2JS) null, r11, (5tT) null, (String) null, arrayListA0z, false);
    }
}
