package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* JADX INFO: renamed from: X.Lsj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3417Lsj extends 1NX {
    public final int A00;
    public final FbUserSession A01;
    public final MigColorScheme A02;
    public final C2389LbC A03;
    public final Integer A04;
    public final Integer A05;
    public final List A06;
    public final boolean A07;

    public C3417Lsj(FbUserSession fbUserSession, MigColorScheme migColorScheme, C2389LbC c2389LbC, Integer num, Integer num2, List list, int i, boolean z) {
        csz.A0o(list);
        csz.A0f(migColorScheme);
        this.A01 = fbUserSession;
        this.A06 = list;
        this.A02 = migColorScheme;
        this.A00 = i;
        this.A03 = c2389LbC;
        this.A04 = num;
        this.A05 = num2;
        this.A07 = z;
    }

    public 1Jx render(2Gk r13) {
        csz.A0q(r13, 0);
        r13.A09(-989985915, 0);
        try {
            List listA15 = Fv6.A15(r13, L7G.A03(this, 58), new Object[0]);
            r13.A09(-989985914, 0);
            2Vu r1 = L7B.A02(r13, 159);
            1Rt r5 = 2QL.A04(1Rt.A02);
            long jA03 = 2ZT.A03(r13);
            return 8eo.A03(r13, r5, L89.A00(r1, this, listA15, 62), this.A02.BEe(), jA03, 2ZT.A03(r13));
        } catch (Throwable th) {
            r13.A07();
            throw th;
        }
    }
}
