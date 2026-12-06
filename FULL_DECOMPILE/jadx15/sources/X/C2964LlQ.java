package X;

import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2964LlQ extends 1NX {
    public 1Rt A00;
    public L9P A01;
    public C5317MmK A02;
    public Function1 A03;
    public boolean A04;

    /* JADX WARN: Code duplicated, block: B:18:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:20:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:21:0x0106  */
    /* JADX WARN: Code duplicated, block: B:32:0x013a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0162  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a7  */
    public 1Jx render(2Gk r37) {
        C2800Lim gb1;
        boolean z;
        boolean z2;
        csz.A0q(r37, 0);
        r37.A09(722250673, 0);
        try {
            C5317MmK c5317MmK = this.A02;
            List list = c5317MmK.A08;
            2Vw.A00(r37, C6558NMg.A02(this, 11), new Object[]{7Bs.A0i(list)});
            r37.A07();
            r37.A09(722250674, 0);
            2mN r4 = Fv3.A0X("suggestions-appear-disappear-transition");
            float fA01 = Fv6.A01(r4, 2ae.A00);
            Fv3.A1F(new LinearInterpolator(), r4, 250);
            2mc.A00(r37, r4);
            1Rt r9 = Fv3.A0R(r37);
            1Rt r5 = 2H1.A02(r9);
            long jA0d = 2J6.A0d(164);
            1Rt r7 = 2H1.A0N(20Y.A0d(2H1.A0C(2H1.A09(r5, jA0d), jA0d), false), Fv5.A0p());
            2JS r30 = 2JS.A04;
            2JR r31 = 2JR.A03;
            1Rt r14 = this.A00;
            if (r14 == null) {
                r14 = r9;
            }
            ArrayList arrayListA0z = 001.A0z();
            L81 l81A0K = L81.A0K(r37, this, 57);
            Function1 function1 = this.A03;
            boolean z3 = this.A04;
            1Rt r11 = 2QL.A0Q(r9, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            csz.A0f(function1);
            C3351Lrf c3351Lrf = new C3351Lrf();
            c3351Lrf.A01 = c5317MmK;
            c3351Lrf.A03 = l81A0K;
            c3351Lrf.A02 = function1;
            c3351Lrf.A04 = z3;
            c3351Lrf.A00 = r11;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3351Lrf);
            boolean zA0P = AbstractC5346Mmq.A0P(r37, MGU.A0t);
            String str = c5317MmK.A07;
            EnumC4208MGa enumC4208MGa = c5317MmK.A05;
            if (z3) {
                if (zA0P) {
                    if (c5317MmK.A0I) {
                        C6613NOk c6613NOkA04 = C6613NOk.A04(this, 70);
                        1Rt r6 = AbstractC1603L6w.A0G(2QL.A0Q(Fv5.A0U(2H1.A02(r9), 42), (1S9) null, (Float) null, Float.valueOf(fA01), (Float) null));
                        gb1 = new C2800Lim();
                        gb1.A02 = c6613NOkA04;
                        gb1.A01 = function1;
                        gb1.A00 = r6;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (c5317MmK.A06 == 0Rv.A01) {
                        C3222Lpa c3222Lpa = new C3222Lpa();
                        c3222Lpa.A00 = r7;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3222Lpa);
                    } else if (enumC4208MGa != null) {
                        ArrayList arrayListA0z2 = 001.A0z();
                        new 2QA();
                        gb1 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    } else {
                        ArrayList arrayListA0z3 = 001.A0z();
                        new 2QA();
                        gb1 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                    }
                    arrayListA0z.add(gb1);
                }
            } else if (c5317MmK.A06 == 0Rv.A01) {
                C3222Lpa c3222Lpa2 = new C3222Lpa();
                c3222Lpa2.A00 = r7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3222Lpa2);
            } else {
                if (enumC4208MGa != null || list.isEmpty()) {
                    ArrayList arrayListA0z4 = 001.A0z();
                    new 2QA();
                    gb1 = new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
                } else {
                    List listA11 = ANR.A11(enumC4208MGa, c5317MmK.A09);
                    if (c5317MmK.A0J) {
                        ArrayList arrayListA02 = 39B.A02(list);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayListA02.add(((C4429MPe) it.next()).A01);
                        }
                        z = arrayListA02.indexOf(enumC4208MGa) == 0;
                    }
                    if (c5317MmK.A0L) {
                        ArrayList arrayListA03 = 39B.A02(list);
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayListA03.add(((C4429MPe) it2.next()).A01);
                        }
                        z2 = arrayListA03.indexOf(enumC4208MGa) == 0;
                    }
                    boolean z4 = !c5317MmK.A0C;
                    boolean z5 = !csz.areEqual(c5317MmK.A01, N2E.A00);
                    1Rt r16 = 4bK.A01(r37.A0D, r7, "suggestions-appear-disappear-transition");
                    long j = Gb1.A0F;
                    gb1 = new Gb1(r16, enumC4208MGa, str, list, listA11, C6558NMg.A02(this, 12), C6558NMg.A02(this, 13), function1, new NPZ(this, 15), new C6635NPg(this, 3), z, z2, z4, z5);
                }
                arrayListA0z.add(gb1);
            }
            return new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r30, r31, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r37.A07();
            throw th;
        }
    }
}
