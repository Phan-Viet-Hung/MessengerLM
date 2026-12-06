package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2799Lil extends 1NX {
    public 1Rt A00;
    public String A01;
    public String A02;

    public 1Jx render(2Gk r33) {
        csz.A0q(r33, 0);
        1Rt r8 = this.A00;
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A02;
        if (!QJX.A19(str)) {
            String strA0i = Dhg.A0i(str);
            MGV mgv = MGV.A09;
            arrayListA0z.add(new C3489Ltt(null, null, AbstractC1602L6v.A0d(1Rt.A02, Fv5.A0o(), 2J6.A0F()), 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, new C4035M9g(2J6.A06(), 2J6.A07()), strA0i, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        String str2 = this.A01;
        if (!QJX.A19(str2)) {
            MGV mgv2 = MGV.A0b;
            arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0M(2H1.A0R(1Rt.A02, Fv5.A0p()), Fv6.A0u(64)), 1QN.A07, null, 1RT.A03, MGY.A2d, mgv2, GqK.A00, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        return Fv5.A0d(r8, arrayListA0z, false);
    }
}
