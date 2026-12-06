package X;

import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lmb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3037Lmb extends 1NX {
    public Dwh A00;
    public Ead A01;
    public Function1 A02;
    public Fuk A03;
    public Fuk A04;
    public Fuk A05;
    public boolean A06;

    public 1Jx render(2Gk r9) {
        csz.A0q(r9, 0);
        r9.A09(-872469167, 0);
        try {
            E7v e7v = (E7v) 4a9.A01(r9, this.A03);
            r9.A07();
            r9.A09(-872469166, 0);
            int iA00 = 001.A00(4a9.A01(r9, this.A04));
            r9.A07();
            r9.A09(-872469165, 0);
            U7A u7a = (U7A) 4a9.A01(r9, this.A05);
            r9.A07();
            E7v e7vA02 = E7v.A02(e7v, u7a, 65407);
            Dwh dwh = this.A00;
            Function1 function1 = this.A02;
            boolean z = this.A06;
            Ead ead = this.A01;
            20X r0 = 1Rt.A02;
            csz.A0o(dwh);
            csz.A0f(function1);
            C3611Lvs c3611Lvs = new C3611Lvs();
            c3611Lvs.A01 = e7vA02;
            c3611Lvs.A02 = dwh;
            c3611Lvs.A05 = function1;
            c3611Lvs.A00 = iA00;
            c3611Lvs.A06 = z;
            c3611Lvs.A03 = ead;
            c3611Lvs.A04 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3611Lvs;
        } catch (Throwable th) {
            r9.A07();
            throw th;
        }
    }
}
