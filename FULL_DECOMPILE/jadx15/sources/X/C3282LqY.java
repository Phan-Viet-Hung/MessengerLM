package X;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LqY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3282LqY extends 1NX {
    public L9P A00;
    public String A01;
    public boolean A02;

    public static final void A03(65P r12, C3282LqY c3282LqY, C5090Mgp c5090Mgp, String str, String str2) {
        Context contextA05 = Fv3.A05(r12);
        C6561NMj c6561NMj = new C6561NMj(c5090Mgp, r12, c3282LqY, str, 5);
        csz.A0q(contextA05, 0);
        c5090Mgp.A03.invoke();
        Activity activityA00 = C5090Mgp.A00(contextA05);
        HashMap mapA12 = 001.A12();
        HashMap mapA13 = 001.A12();
        new BitSet(0);
        mapA12.put("device_id", 1Y8.A0H());
        mapA12.put("family_device_id", 1Y8.A0I());
        mapA12.put(QJC.A00(34), str);
        mapA12.put("offline_experiment_group", "caa_iteration_v6_perf_fb_2");
        mapA12.put("layered_homepage_experiment_group", str2);
        18l.A1R("should_expand_layered_bottom_sheet", mapA12, true);
        mapA12.put("redirect_action", "ACCOUNT_RECOVERY");
        19I.A0H(UoM.A00);
        mapA12.put("waterfall_id", L74.A00.A02());
        4HY.A0I(new Mz8(c5090Mgp, c6561NMj, 1), "com.bloks.www.bloks.caa.login.fallback_redirect", mapA12, mapA13).A00(activityA00, UoM.A00(activityA00));
    }

    public 1Jx render(2Gk r20) {
        1PS r2 = Fv3.A0N(r20);
        Object objA0L = r2.A0L(C5090Mgp.class);
        if (objA0L == null) {
            throw 001.A0Q("Required value was null.");
        }
        Object objA0L2 = r2.A0L(C5283MlA.class);
        if (objA0L2 == null) {
            throw 001.A0Q("Required value was null.");
        }
        1Rt r9 = 20Y.A0S(2H1.A0S(1Rt.A02, Fv5.A0l()), "ar_btn");
        2JS r13 = 2JS.A04;
        2JR r14 = 2JR.A03;
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r20, 2132023884);
        boolean z = this.A02;
        Integer num = 0Rv.A01;
        L7M l7mA00 = L7M.A00(objA0L, this, r20, objA0L2, 37);
        Integer num2 = 0Rv.A00;
        C5198Mja c5198Mja = C5198Mja.A00;
        C3015LmF c3015LmF = new C3015LmF();
        c3015LmF.A01 = strA0I;
        c3015LmF.A03 = num;
        c3015LmF.A02 = num2;
        c3015LmF.A04 = l7mA00;
        c3015LmF.A00 = c5198Mja;
        c3015LmF.A05 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3015LmF);
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
    }
}
