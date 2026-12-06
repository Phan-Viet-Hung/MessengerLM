package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MRW {
    public static final 2IP A00(FbUserSession fbUserSession, MigColorScheme migColorScheme, List list, Function1 function1, boolean z, boolean z2) {
        long jA0E = 2J6.A0E();
        1S9 r38 = 1S9.A06(jA0E);
        20X r7 = 1Rt.A02;
        1Rt r37 = 2H1.A02(r7);
        ArrayList arrayListA0z = 001.A0z();
        for (List<C2404LbR> list2 : QJb.A18(list, 2)) {
            1S9 r27 = 1S9.A06(jA0E);
            ArrayList arrayListA0z2 = 001.A0z();
            for (C2404LbR c2404LbR : list2) {
                Float fValueOf = Float.valueOf(1.0f);
                1Rt r0 = 2QL.A0Q(r7, Fv8.A0o(), fValueOf, fValueOf, (Float) null);
                csz.A0q(fbUserSession, 0);
                csz.A0o(migColorScheme);
                csz.A0q(c2404LbR, 2);
                csz.A0i(function1);
                C3395LsN c3395LsN = new C3395LsN();
                c3395LsN.A00 = fbUserSession;
                c3395LsN.A03 = migColorScheme;
                c3395LsN.A02 = c2404LbR;
                c3395LsN.A05 = z;
                c3395LsN.A06 = z2;
                c3395LsN.A04 = function1;
                c3395LsN.A01 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3395LsN);
            }
            int size = 2 - list2.size();
            for (int i = 0; i < size; i++) {
                Float fValueOf2 = Float.valueOf(1.0f);
                arrayListA0z2.add(new 2JV(2QL.A0Q(r7, Fv8.A0o(), fValueOf2, fValueOf2, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            arrayListA0z.add(new 2JV(r7, r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2IP(r37, r38, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
