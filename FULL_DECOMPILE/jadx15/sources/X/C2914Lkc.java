package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lkc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2914Lkc extends 1NX {
    public emx A00;
    public Integer A01;
    public List A02;
    public java.util.Map A03;
    public Function1 A04;

    public 1Jx render(2Gk r24) {
        csz.A0q(r24, 0);
        r24.A09(223487294, 0);
        try {
            2Vu r0 = Fv5.A0H(r24, C6566NMo.A07(46));
            C6610NOh c6610NOhA03 = C6610NOh.A03(r0, 46);
            1S9 r14 = Fv5.A0l();
            20X r13 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            emx emxVar = this.A00;
            List list = this.A02;
            Integer num = this.A01;
            Function1 function1 = this.A04;
            boolean zA1X = 4HX.A1X(r0);
            java.util.Map map = this.A03;
            String strA0I = 2ZT.A0I(r24, 2132017621);
            String strA0I2 = 2ZT.A0I(r24, 2132017456);
            C6610NOh c6610NOhA04 = C6610NOh.A03(this, 45);
            csz.A0q(emxVar, 0);
            csz.A0o(list);
            csz.A0h(function1);
            csz.A0m(map);
            C3117Lnt c3117Lnt = new C3117Lnt();
            c3117Lnt.A00 = emxVar;
            c3117Lnt.A04 = list;
            c3117Lnt.A06 = c6610NOhA04;
            c3117Lnt.A01 = num;
            c3117Lnt.A08 = function1;
            c3117Lnt.A03 = strA0I;
            c3117Lnt.A02 = strA0I2;
            c3117Lnt.A09 = zA1X;
            c3117Lnt.A07 = c6610NOhA03;
            c3117Lnt.A05 = map;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3117Lnt);
            return new 2IP(r13, r14, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r24.A07();
            throw th;
        }
    }
}
