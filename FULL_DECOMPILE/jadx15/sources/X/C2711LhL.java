package X;

import java.util.ArrayList;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2711LhL extends 1NX {
    public 1Rt A00;
    public C1744LCw A01;

    public 1Jx render(2Gk r23) {
        csz.A0q(r23, 0);
        r23.A09(567251603, 0);
        try {
            C1744LCw c1744LCw = this.A01;
            C5317MmK c5317MmK = (C5317MmK) 4a9.A01(r23, c1744LCw.A0Q);
            r23.A07();
            r23.A09(567251604, 0);
            C6564NMm c6564NMmA05 = C6564NMm.A05(24);
            Object[] objArr = 1OA.A00;
            2Vu r12 = ANR.A0U(r23, c6564NMmA05, objArr);
            r23.A09(567251605, 0);
            2Vu r10 = C6564NMm.A03(r23, objArr, 23);
            r23.A09(567251606, 0);
            L9P l9pA01 = AbstractC4943MeD.A01(r23);
            C5098Mgy c5098Mgy = (C5098Mgy) Fv4.A0i(r23, r12);
            boolean zA1X = 4HX.A1X(r10);
            r23.A09(567251607, 0);
            Unit unit = Unit.INSTANCE;
            2nS.A00(r23, NIA.A01(r12, this, null, 67), new Object[]{unit});
            r23.A07();
            r23.A09(567251608, 0);
            2nS.A00(r23, NIA.A01(r10, this, null, 68), new Object[]{unit});
            r23.A07();
            r23.A09(567251609, 0);
            boolean zA1X2 = Fv8.A1X(r23, C6558NMg.A02(this, 17), new Object[0]);
            2JS r16 = 2JS.A04;
            2JR r17 = 2JR.A03;
            1Rt r13 = C6613NOk.A00(this.A00, this, 71);
            ArrayList arrayListA0z = 001.A0z();
            NIY niyA13 = AbstractC1600L6t.A13(c1744LCw, 73);
            1Rt r0 = 2QL.A0Q(1Rt.A02, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            csz.A0q(c5317MmK, 0);
            csz.A0f(l9pA01);
            C2964LlQ c2964LlQ = new C2964LlQ();
            c2964LlQ.A02 = c5317MmK;
            c2964LlQ.A03 = niyA13;
            c2964LlQ.A01 = l9pA01;
            c2964LlQ.A04 = zA1X;
            c2964LlQ.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2964LlQ);
            if (c5317MmK.A0I) {
                NIY niyA14 = AbstractC1600L6t.A13(c1744LCw, 74);
                NIY niyA15 = AbstractC1600L6t.A13(c1744LCw, 75);
                C3056Lmu c3056Lmu = new C3056Lmu();
                c3056Lmu.A02 = c5317MmK;
                c3056Lmu.A03 = niyA14;
                c3056Lmu.A00 = l9pA01;
                c3056Lmu.A04 = niyA15;
                c3056Lmu.A01 = c5098Mgy;
                c3056Lmu.A06 = zA1X;
                c3056Lmu.A05 = zA1X2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3056Lmu);
            }
            return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r23.A07();
            throw th;
        }
    }
}
