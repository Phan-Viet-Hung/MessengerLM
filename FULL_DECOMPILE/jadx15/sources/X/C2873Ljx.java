package X;

import android.net.Uri;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ljx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2873Ljx extends 1NX {
    public M3e A00;
    public C4413MOo A01;
    public Function0 A02;
    public Function0 A03;

    public 1Jx render(2Gk r37) {
        csz.A0q(r37, 0);
        2JR r23 = 2JR.A03;
        2JS r22 = 2JS.A04;
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        C4413MOo c4413MOo = this.A01;
        Uri uriA04 = 09E.A04(c4413MOo.A01);
        Integer num = 0Rv.A00;
        M3e m3e = this.A00;
        Integer num2 = m3e.A07;
        1Rt r10 = new 1Rt((1Rt) null, (1Rx) null).A00(20Y.A0S(r3, "profile_photo"));
        C1664L9f c1664L9fA03 = C1664L9f.A03(r37, this, 131);
        csz.A0f(num2);
        N03 n03 = new N03();
        n03.A00 = uriA04;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3053Lmr c3053Lmr = new C3053Lmr();
        c3053Lmr.A01 = n03;
        c3053Lmr.A03 = num;
        c3053Lmr.A02 = num2;
        c3053Lmr.A04 = c1664L9fA03;
        c3053Lmr.A05 = true;
        c3053Lmr.A00 = r10;
        c3053Lmr.A06 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3053Lmr);
        1Rt r12 = Fv6.A0c(r3, 1S9.A06(m3e.A03), m3e.A01);
        ArrayList arrayListA0z2 = 001.A0z();
        String str = c4413MOo.A00;
        Integer num3 = m3e.A06;
        3IL r25 = 3IL.A0W;
        long j = m3e.A02;
        arrayListA0z2.add(new C3430Lsw(r25, null, 1QN.A07, str, num3, 0, m3e.A04, j, false));
        arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, r22, r23, (5tT) null, (String) null, arrayListA0z, false);
    }
}
