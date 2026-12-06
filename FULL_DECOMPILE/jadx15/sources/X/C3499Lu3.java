package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lu3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3499Lu3 extends 1NX {
    public int A00 = 5;
    public static final long A02 = 2J6.A09();
    public static final long A01 = 2J6.A0E();

    public C3499Lu3() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r49) {
        csz.A0q(r49, 0);
        8ej r14 = 8ei.A00(r49, (1S9) null, 1S9.A06(A02), (1S9) null, (1S9) null);
        long j = A01;
        1S9 r25 = 1S9.A06(j);
        1S9 r26 = 1S9.A06(j);
        1Rt r18 = 2H1.A0V(Fv3.A0T(), Fv5.A0l());
        long jA07 = ANS.A07();
        6C6 r13 = 8et.A0U;
        1PS r6 = r49.A0D;
        04s r2 = r6.A03.A01;
        XTE xte = r2.A06;
        boolean z = r2.A0O;
        boolean z2 = r2.A0g;
        Integer num = 0Rv.A00;
        8ek r5 = Fv3.A0b(r6);
        int i = this.A00;
        for (int i2 = 0; i2 < i; i2++) {
            String strA0V = 0SF.A0V("memu_loading_", i2);
            C3225Lpd c3225Lpd = new C3225Lpd();
            c3225Lpd.A00 = i2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c3225Lpd, r5, strA0V);
        }
        return new 8er(r13, r14, (5yA) null, (9S6) null, (2Cj) null, r18, (2rI) null, (5pK) null, 9Pv.A07(r6, xte, Fv3.A02(r6, jA07), z, z2), r5.A01, (62i) null, (9Ua) null, r25, r26, (1S9) null, (1S9) null, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
    }
}
