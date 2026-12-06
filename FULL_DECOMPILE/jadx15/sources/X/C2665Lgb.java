package X;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lgb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2665Lgb extends 1NX {
    public 4sq A00;
    public Function1 A01;

    public 1Jx render(2Gk r6) {
        csz.A0q(r6, 0);
        4sq r4 = this.A00;
        if (r4 != null) {
            1f7.A00();
        }
        r6.A09(602131151, 0);
        try {
            4MF r2 = (4MF) 2Gp.A00(r6, new C6565NMn(this), new Object[]{r4, false});
            r6.A07();
            1nX r1 = 39B.A05();
            if (r4 != null) {
                18l.A1P(4sq.class, r4, r1);
                if (r2 != null) {
                    18l.A1P(4MF.class, r2, r1);
                }
            }
            1nX r3 = 39B.A07(r1);
            if (r3.isEmpty()) {
                return (1Jx) this.A01.invoke(r6.A0D);
            }
            02y[] r5 = (02y[]) r3.toArray(new 02y[0]);
            02y[] r7 = (02y[]) Arrays.copyOf(r5, r5.length);
            Function1 function1 = this.A01;
            csz.A0q(function1, 0);
            C2616Lfn c2616Lfn = new C2616Lfn();
            c2616Lfn.A00 = function1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC1601L6u.A0Z(c2616Lfn, r7);
        } catch (Throwable th) {
            r6.A07();
            throw th;
        }
    }
}
