package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lpx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3245Lpx extends 1NX {
    public 1Rt A00;
    public Function0 A01;

    public C3245Lpx() {
        C6564NMm c6564NMmA05 = C6564NMm.A05(92);
        this.A00 = null;
        this.A01 = c6564NMmA05;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r21) {
        csz.A0q(r21, 0);
        String strA0I = 2ZT.A0I(r21, 2132035655);
        Integer num = 0Rv.A01;
        Integer num2 = 0Rv.A00;
        Function0 function0 = this.A01;
        1Rt r3 = this.A00;
        Integer numA0w = AbstractC1600L6t.A0w();
        return new C3485Ltp(r3, null, null, null, null, null, null, null, strA0I, num, num2, num, numA0w, numA0w, function0, true, false);
    }
}
