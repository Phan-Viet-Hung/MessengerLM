package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LmK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3020LmK extends 1NX {
    public int A00;
    public C4731Maj A01;
    public M4Q A02;
    public String A03;
    public fum A04;
    public boolean A05;

    public 1Jx render(2Gk r41) {
        csz.A0q(r41, 0);
        r41.A09(948314932, 0);
        try {
            boolean z = this.A05;
            int iA03 = Fv8.A03(r41, C1664L9f.A03(r41, this, 160), new Object[]{Boolean.valueOf(z)});
            long jA07 = 2J6.A07();
            MGY mgy = z ? MGY.A2d : MGY.A2p;
            2JS r34 = 2JS.A04;
            2JR r35 = 2JR.A03;
            1Rt r30 = C1612L7f.A00(2QR.A04(Fv7.A0R(AbstractC1602L6v.A0w(r41, 2J6.A0H()), 20Y.A0G(Fv6.A0d(2H1.A0U(1Rt.A02, Fv5.A0l()), 1S9.A06(jA07), jA07), iA03)), C1612L7f.A03(this, 106)), this, 107);
            ArrayList arrayListA0z = 001.A0z();
            arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, mgy, MGV.A1k, GqK.A00, this.A02.A02, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            return new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, r34, r35, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r41.A07();
            throw th;
        }
    }
}
