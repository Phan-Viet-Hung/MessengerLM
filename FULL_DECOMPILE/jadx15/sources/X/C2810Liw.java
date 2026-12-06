package X;

import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Liw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2810Liw extends 1NX {
    public C3246Lpy A00;
    public TimeZone A01;
    public fum A02;

    public 1Jx render(2Gk r56) {
        6wt r4 = AbstractC1602L6v.A0x(Fv3.A0N(r56));
        r56.A09(74069903, 0);
        try {
            List listA15 = Fv6.A15(r56, C6564NMm.A05(95), new Object[0]);
            r56.A09(74069904, 0);
            2Vu r5 = C6564NMm.A01(r56, 96);
            r56.A09(74069905, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r56);
            r56.A09(74069906, 0);
            List listA16 = Fv6.A15(r56, C6570NMs.A00(listA15, r5, 153), new Object[]{r5.getValue()});
            r56.A09(74069907, 0);
            Function0 function0 = (Function0) 2Gp.A00(r56, C6570NMs.A00(l9pA00, r5, 154), new Object[0]);
            20X r2 = Fv3.A0R(r56);
            Float fA0d = 7Bs.A0d();
            1Rt r45 = AbstractC1604L6x.A0L(2QL.A0Q(r2, (1S9) null, fA0d, (Float) null, (Float) null), r4);
            ArrayList arrayListA0z = 001.A0z();
            C3246Lpy c3246Lpy = this.A00;
            if (c3246Lpy != null) {
                arrayListA0z.add(c3246Lpy);
            }
            1Rt r34 = AbstractC1604L6x.A0K(r2, 2J6.A0G(), 2J6.A09());
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r56, 2132024090);
            MGY mgy = MGY.A07;
            arrayListA0z2.add(new C3490Ltu(null, 2QL.A0Q(r2, (1S9) null, fA0d, (Float) null, (Float) null), l9pA00, null, mgy, mgy, mgy, mgy, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, null, null, strA0I, "", null, function0, null, null, 1, true));
            arrayListA0z.add(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            1Rt r15 = Fv5.A0V(2QL.A0Q(r2, (1S9) null, fA0d, (Float) null, (Float) null), 300);
            C6605NOc c6605NOc = new C6605NOc(5, l9pA00, this, listA16);
            long jA07 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A04(r56, r15, c6605NOc, jA07, jA07));
            return new 2IP(r45, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
