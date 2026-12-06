package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2706LhG extends 1NX {
    public 1Rt A00;
    public LD0 A01;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:14:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:17:0x012f  */
    public 1Jx render(2Gk r64) throws 0Up {
        C2708LhI idj;
        Integer num;
        csz.A0q(r64, 0);
        r64.A09(-1358572844, 0);
        try {
            LD0 ld0 = this.A01;
            C4793Mbk c4793Mbk = (C4793Mbk) 4a9.A01(r64, ld0.A0C);
            r64.A07();
            r64.A09(-1358572843, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r64);
            r64.A09(-1358572842, 0);
            2Vw.A00(r64, new C6570NMs(l9pA00, this, 42), new Object[]{ld0});
            r64.A07();
            2JS r56 = 2JS.A04;
            2JR r58 = 2JR.A03;
            1Rt r15 = this.A00;
            ArrayList arrayListA0z = 001.A0z();
            20X r9 = 1Rt.A02;
            1Rt r13 = 4bK.A02(r64.A0D, Fv5.A0Q(r9, 100.0f), "null_state_visibility");
            NRL nrl = c4793Mbk.A00;
            if (!csz.areEqual(nrl, C6125N2z.A00)) {
                if (csz.areEqual(nrl, N30.A00)) {
                    csz.A0o(r13);
                    idj = new C2708LhI();
                    idj.A01 = true;
                } else {
                    if (!(nrl instanceof C6124N2y)) {
                        throw 18k.A1A();
                    }
                    idj = new iDJ(r13, ((C6124N2y) nrl).A00, c4793Mbk.A01, AbstractC1600L6t.A13(ld0, 68));
                }
                arrayListA0z.add(idj);
                long jA0G = 2J6.A0G();
                1Rt r52 = AbstractC1604L6x.A0H(2H1.A0e(r9, 1S9.A06(jA0G), 1S9.A06(jA0G)));
                ArrayList arrayListA0z2 = 001.A0z();
                String str = c4793Mbk.A02;
                MGY mgy = MGY.A07;
                NIU niuA14 = AbstractC1600L6t.A14(ld0, 94);
                1Rt r18 = C6613NOk.A00(Fv5.A0Q(r9, 100.0f), l9pA00, 37);
                7HS r38 = 7HS.A1o;
                MGW mgw = MGW.A2C;
                String strA0I = 2ZT.A0I(r64, 2132029444);
                Integer numA0M = AbstractC5346Mmq.A0M(r64);
                if (c4793Mbk.A03) {
                    num = 0Rv.A00;
                } else {
                    num = 0Rv.A0u;
                }
                C6570NMs c6570NMs = new C6570NMs(l9pA00, this, 43);
                MGY mgy2 = MGY.A3Y;
                MGY mgy3 = MGY.A3Z;
                MGT mgt = MGT.A0m;
                MGX mgx = MGX.A2N;
                arrayListA0z2.add(new C3490Ltu(null, r18, l9pA00, null, mgy, null, null, null, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, new C4036M9h(r38, mgy2, mgy3, mgt, MGU.A1D, mgw, MGW.A2B, mgx, mgx, num, numA0M, strA0I, c6570NMs, true), null, str, "", null, null, null, niuA14, 1, true));
                arrayListA0z.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, r56, r56, r58, (5tT) null, (String) null, arrayListA0z2, false));
                return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r56, r58, (5tT) null, (String) null, arrayListA0z, false);
            }
            csz.A0o(r13);
            idj = new C2708LhI();
            idj.A01 = false;
            idj.A00 = r13;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(idj);
            long jA0G2 = 2J6.A0G();
            1Rt r53 = AbstractC1604L6x.A0H(2H1.A0e(r9, 1S9.A06(jA0G2), 1S9.A06(jA0G2)));
            ArrayList arrayListA0z3 = 001.A0z();
            String str2 = c4793Mbk.A02;
            MGY mgy4 = MGY.A07;
            NIU niuA15 = AbstractC1600L6t.A14(ld0, 94);
            1Rt r19 = C6613NOk.A00(Fv5.A0Q(r9, 100.0f), l9pA00, 37);
            7HS r39 = 7HS.A1o;
            MGW mgw2 = MGW.A2C;
            String strA0I2 = 2ZT.A0I(r64, 2132029444);
            Integer numA0M2 = AbstractC5346Mmq.A0M(r64);
            if (c4793Mbk.A03) {
                num = 0Rv.A00;
            } else {
                num = 0Rv.A0u;
            }
            C6570NMs c6570NMs2 = new C6570NMs(l9pA00, this, 43);
            MGY mgy5 = MGY.A3Y;
            MGY mgy6 = MGY.A3Z;
            MGT mgt2 = MGT.A0m;
            MGX mgx2 = MGX.A2N;
            arrayListA0z3.add(new C3490Ltu(null, r19, l9pA00, null, mgy4, null, null, null, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, new C4036M9h(r39, mgy5, mgy6, mgt2, MGU.A1D, mgw2, MGW.A2B, mgx2, mgx2, num, numA0M2, strA0I2, c6570NMs2, true), null, str2, "", null, null, null, niuA15, 1, true));
            arrayListA0z.add(new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, r56, r56, r58, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r56, r58, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r64.A07();
            throw th;
        }
    }
}
