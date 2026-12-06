package X;

import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LjL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2835LjL extends 1NX {
    public String A00;
    public String A01;
    public List A02;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(-713265992, 0);
        try {
            2Vu r8 = Fv5.A0H(r20, C1655L8w.A01(100));
            long jA03 = Fv7.A02(r8) > 0.0f ? Fv3.A03(Fv7.A02(r8)) : AbstractC4584MVj.A00;
            20X r1 = 1Rt.A02;
            1Rt r9 = 2H1.A09(r1, jA03);
            ArrayList arrayListA0z = 001.A0z();
            String str = this.A00;
            String str2 = this.A01;
            List list = this.A02;
            1Rt r2 = 2QL.A0Q(r1, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            C6609NOg c6609NOgA01 = C6609NOg.A01(r8, 82);
            csz.A0q(str, 0);
            csz.A0f(list);
            C3660Lwg c3660Lwg = new C3660Lwg();
            c3660Lwg.A01 = str;
            c3660Lwg.A02 = str2;
            c3660Lwg.A03 = list;
            c3660Lwg.A04 = c6609NOgA01;
            c3660Lwg.A00 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3660Lwg);
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
