package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LlD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2951LlD extends 1NX {
    public float A00;
    public long A01;
    public 1Jx A02;
    public 1Rt A03;
    public boolean A04;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(-471521385, 0);
        try {
            int iA00 = AbstractC4939Me9.A00(r20, MGS.A0C);
            r20.A09(-471521384, 0);
            6W6 r1 = 6W6.A03;
            NTV ntv = (NTV) AbstractC1601L6u.A0y(r20, AbstractC4597MVw.A01);
            csz.A0q(ntv, 2);
            long jA03 = Fv3.A03(ntv.FuT(r1));
            r20.A07();
            1PW r8 = r20.A0D.A0E;
            int iA08 = AbstractC1600L6t.A08(r8, 1, jA03);
            float fA08 = AbstractC1600L6t.A08(r8, 1, this.A01);
            r20.A09(-471521383, 0);
            9A6 r4 = AbstractC1602L6v.A0g(r20, new NME(iA08, iA00, fA08, 2), new Object[]{Integer.valueOf(iA00), Integer.valueOf(iA08), Float.valueOf(fA08)});
            1Rt r9 = this.A03.A00(2QL.A0Q(Fv7.A0X(1Rt.A02, this.A00), (1S9) null, (Float) null, ANR.A0i(), (Float) null));
            if (this.A04) {
                r9 = 20Y.A03(r4, r9);
            }
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A02;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
