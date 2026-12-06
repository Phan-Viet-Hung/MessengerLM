package X;

import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lfd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2606Lfd extends 1NX {
    public emx A00;

    public 1Jx render(2Gk r16) {
        csz.A0q(r16, 0);
        String strA14 = 4HW.A14(r16);
        String str = null;
        if (strA14 != null) {
            6F0 r0 = (6F0) 1DJ.A06(7Lr.A03().A01, 164925);
            CallerContext.A0A(strA14);
            if (r0.A01()) {
                String strDAJ = this.A00.A0F.A00.DAJ(1Dr.A0A, 1189803763168380259L);
                if (!Dhg.A1W(strDAJ)) {
                    str = strDAJ;
                }
            }
        }
        20X r3 = 1Rt.A02;
        1S9 r1 = Fv5.A0u();
        emx emxVar = this.A00;
        1Rt r5 = 2H1.A0g(r3, r1, Fv8.A0o());
        ArrayList arrayListA0z = 001.A0z();
        csz.A0q(emxVar, 0);
        C2603Lfa c2603Lfa = new C2603Lfa();
        c2603Lfa.A00 = emxVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2603Lfa);
        C2605Lfc c2605Lfc = new C2605Lfc();
        c2605Lfc.A00 = emxVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2605Lfc);
        C2657LgT c2657LgT = new C2657LgT();
        c2657LgT.A00 = emxVar;
        c2657LgT.A01 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2657LgT);
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
