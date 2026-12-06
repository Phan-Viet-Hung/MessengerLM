package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LlE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2952LlE extends 1NX {
    public int A00;
    public long A01;
    public 1S9 A02;
    public MGR A03;
    public String A04;

    public 1Jx render(2Gk r29) {
        csz.A0q(r29, 0);
        r29.A09(1411576023, 0);
        try {
            int iA00 = AbstractC4939Me9.A00(r29, MGS.A0Q);
            2JS r22 = 2JS.A04;
            2JR r23 = 2JR.A03;
            20X r7 = 1Rt.A02;
            1Rt r4 = Fv4.A0S(2QL.A0Q(r7, (1S9) null, (Float) null, ANR.A0i(), (Float) null), this.A01);
            AU4 au4 = AU3.A00;
            1Rt r18 = 20Y.A0G(Fv6.A0U(r4, 2J6.A0d(100)), this.A00);
            ArrayList arrayListA0z = 001.A0z();
            String str = this.A04;
            MGR mgr = this.A03;
            arrayListA0z.add(new C3462LtS(null, r7, null, 2QN.A04, this.A02, mgr, null, str, Integer.valueOf(iA00), 0Rv.A00, Integer.MAX_VALUE, true));
            return new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, r22, r23, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r29.A07();
            throw th;
        }
    }
}
