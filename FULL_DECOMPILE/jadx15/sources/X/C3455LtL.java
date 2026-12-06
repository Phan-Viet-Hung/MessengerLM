package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.LtL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3455LtL extends 1NX {
    public 1Rt A00;
    public C5163Mi2 A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public Function3 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    private final C4036M9h A03(65P r17, MGY mgy, Function0 function0, boolean z) {
        7HS r2;
        MGW mgw = MGW.A08;
        MGX mgx = MGX.A09;
        if (z) {
            r2 = this.A0A ? 7HS.A1c : 7HS.A1b;
        } else {
            r2 = 7HS.A1o;
        }
        return new C4036M9h(r2, MGY.A3c, mgy, MGT.A0Y, MGU.A1D, mgw, mgw, mgx, mgx, 0Rv.A00, 0Rv.A01, 2ZT.A0I(r17, 2132029971), NMD.A00(function0, 50), true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r61) throws 0S4 {
        MGY mgy;
        idq idrVar;
        MGY mgy2;
        csz.A0q(r61, 0);
        r61.A09(-1147495731, 0);
        try {
            L9P l9pA00 = AbstractC4943MeD.A00(r61);
            r61.A09(-1147495730, 0);
            boolean z = this.A01.A00.A00;
            2Vw.A00(r61, new C6568NMq(l9pA00, this, 97), new Object[]{Boolean.valueOf(z)});
            r61.A07();
            1Rt r21 = 2H1.A02(this.A00);
            ArrayList arrayListA0z = 001.A0z();
            C5163Mi2 c5163Mi2 = this.A01;
            C5133MhX c5133MhX = c5163Mi2.A02;
            if (c5133MhX.A03) {
                8ej r26 = 8ei.A00(r61, (1S9) null, Fv5.A0t(), (1S9) null, (1S9) null);
                20X r7 = 1Rt.A02;
                long jA0E = 2J6.A0E();
                1Rt r9 = Fv6.A0O(r7, jA0E);
                1S9 r8 = 1S9.A06(jA0E);
                if (c5163Mi2.A00.A01) {
                    jA0E = ANS.A07();
                }
                1Rt r30 = 20Y.A0c(Fv6.A0c(r9, r8, jA0E), false);
                long jA07 = ANS.A07();
                6C6 r25 = 8et.A0U;
                1PS r10 = r61.A0D;
                04s r1 = r10.A03.A01;
                XTE xte = r1.A06;
                boolean z2 = r1.A0O;
                boolean z3 = r1.A0g;
                Integer num = 0Rv.A00;
                8ek r15 = Fv3.A0b(r10);
                List list = c5133MhX.A00;
                ArrayList arrayListA02 = 39B.A02(list);
                int iA0B = 0;
                for (Object obj : list) {
                    int i = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C6230N7i c6230N7i = (C6230N7i) obj;
                    MBD mbd = c6230N7i.A00;
                    boolean z4 = this.A01.A02.A01;
                    MGY mgy3 = null;
                    String str = c6230N7i.A03;
                    if (z4) {
                        if (this.A09) {
                            mgy2 = MGY.A3J;
                            mgy3 = MGY.A3c;
                        } else {
                            mgy2 = null;
                        }
                        csz.A0q(str, 1);
                        idrVar = new idq();
                        idrVar.A00 = iA0B;
                        idrVar.A03 = str;
                        idrVar.A01 = mgy2;
                        idrVar.A02 = mgy3;
                    } else {
                        L7X l7xA00 = L7X.A00(this, iA0B, 47);
                        NMJ nmj = new NMJ(17, c6230N7i, this, mbd);
                        if (this.A09) {
                            mgy = MGY.A3J;
                            mgy3 = MGY.A3c;
                        } else {
                            mgy = null;
                        }
                        csz.A0q(str, 1);
                        idrVar = new idr();
                        ((idr) idrVar).A00 = iA0B;
                        ((idr) idrVar).A03 = str;
                        ((idr) idrVar).A05 = l7xA00;
                        ((idr) idrVar).A04 = nmj;
                        ((idr) idrVar).A01 = mgy;
                        ((idr) idrVar).A02 = mgy3;
                    }
                    iA0B = AbstractC1600L6t.A0B(idrVar, arrayListA02, i);
                }
                8ek.A05(r15, arrayListA02, C6607NOe.A02(64), NPT.A01(42));
                arrayListA0z.add(new 8er(r25, r26, (5yA) null, (9S6) null, (2Cj) null, r30, (2rI) null, (5pK) null, 9Pv.A07(r10, xte, AbstractC1601L6u.A03(r10, 1, jA07), z2, z3), r15.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 0, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            }
            r61.A08(-1147495729);
            2Vu r5 = Fv5.A0H(r61, NMD.A00(l9pA00, 51));
            boolean z5 = !z;
            String strA0I = 2ZT.A0I(r61, this.A07 ? 2132029972 : 2132029979);
            if (this.A01.A00.A01) {
                Object objA0L = r61.A0D.A0L(NS1.class);
                if (objA0L == null) {
                    throw 001.A0P();
                }
                long jA03 = Fv3.A03(C5205Mjh.A00((NS1) objA0L).FuR(MGW.A2I));
                C6568NMq c6568NMq = new C6568NMq(l9pA00, this, 96);
                T1F t1f = T1F.A06;
                C5466MqL c5466MqL = new C5466MqL(c6568NMq, 8);
                C4036M9h c4036M9hA03 = z5 ? A03(r61, MGY.A2U, NMD.A00(c6568NMq, 49), 4HX.A1X(r5)) : A03(r61, MGY.A2Q, C1655L8w.A01(91), false);
                MGT mgt = MGT.A0q;
                MGW mgw = MGW.A2J;
                MGY mgy4 = this.A09 ? MGY.A3J : null;
                1Rt r2 = 2H1.A09(1Rt.A02, jA03);
                long jA0E2 = 2J6.A0E();
                1Rt r6 = 2H1.A0G(r2, 1S9.A06(jA0E2));
                long jA09 = 2J6.A09();
                arrayListA0z.add(new C3490Ltu(c5466MqL, 2QR.A04(2H1.A0t(r6, 1S9.A06(jA09), 1S9.A06(jA0E2), 1S9.A06(jA09)), C6609NOg.A01(this, 77)), l9pA00, t1f, MGY.A07, mgy4, mgy4, mgy4, mgt, mgw, C6050Mzy.A0G, C6050Mzy.A0H, c4036M9hA03, null, strA0I, "", null, C6568NMq.A01(l9pA00, r5, 95), null, null, 1, z5));
            }
            return Fv5.A0d(r21, arrayListA0z, false);
        } catch (Throwable th) {
            r61.A07();
            throw th;
        }
    }
}
