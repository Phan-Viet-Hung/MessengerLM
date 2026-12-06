package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lhe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2730Lhe extends 1NX {
    public String A00;
    public Function1 A01;

    public 1Jx render(2Gk r40) {
        csz.A0q(r40, 0);
        r40.A09(-415969124, 0);
        try {
            L9P l9pA00 = AbstractC4943MeD.A00(r40);
            20X r5 = 1Rt.A02;
            1Rt r29 = 2H1.A0a(2H1.A0U(r5, Fv5.A0m()), Fv5.A0t(), Fv5.A0r());
            ArrayList arrayListA0z = 001.A0z();
            String strA0I = 2ZT.A0I(r40, 2132039774);
            String str = this.A00;
            MGY mgy = MGY.A07;
            arrayListA0z.add(new C3490Ltu(null, ANS.A0P(r5, 2J6.A0H()), l9pA00, null, mgy, mgy, mgy, mgy, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, null, null, strA0I, str, null, C6568NMq.A01(l9pA00, this, 69), null, null, 3, true));
            return new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
