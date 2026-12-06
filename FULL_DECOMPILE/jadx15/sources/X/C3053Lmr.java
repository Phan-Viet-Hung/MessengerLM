package X;

import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3053Lmr extends 1NX {
    public 1Rt A00;
    public NR2 A01;
    public Integer A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    public 1Jx render(2Gk r7) {
        NR2 nr2 = this.A01;
        Integer num = this.A03;
        Integer num2 = this.A02;
        boolean z = this.A05;
        boolean z2 = this.A06;
        csz.A0n(num);
        csz.A0f(num2);
        C6035Mzj c6035Mzj = new C6035Mzj();
        c6035Mzj.A01 = num;
        c6035Mzj.A00 = num2;
        c6035Mzj.A02 = z;
        c6035Mzj.A03 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Function0 function0 = this.A04;
        20X r0 = this.A00;
        if (r0 == null) {
            r0 = 1Rt.A02;
        }
        csz.A0n(nr2);
        csz.A0g(r0);
        C2871Ljv c2871Ljv = new C2871Ljv();
        c2871Ljv.A02 = nr2;
        c2871Ljv.A01 = c6035Mzj;
        c2871Ljv.A03 = function0;
        c2871Ljv.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2871Ljv;
    }
}
