package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3028LmS extends 1NX {
    public LD6 A00;
    public List A01;
    public List A02;
    public fum A03;
    public fum A04;
    public boolean A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r64) throws 0Up {
        AbstractC4295MJs abstractC4295MJs;
        AbstractC4295MJs abstractC4295MJs2;
        AbstractC4295MJs abstractC4295MJs3;
        Object obj;
        csz.A0q(r64, 0);
        r64.A09(1421677623, 0);
        try {
            2Vu r14 = Fv5.A0H(r64, C6562NMk.A04(this, 7));
            boolean z = this.A05;
            AbstractC4295MJs[] abstractC4295MJsArr = new AbstractC4295MJs[2];
            if (z) {
                abstractC4295MJs3 = C4027M8y.A00;
                abstractC4295MJsArr[0] = abstractC4295MJs3;
                abstractC4295MJs2 = C4028M8z.A00;
                abstractC4295MJs = abstractC4295MJs2;
            } else {
                abstractC4295MJs = C4028M8z.A00;
                abstractC4295MJsArr[0] = abstractC4295MJs;
                abstractC4295MJs2 = C4027M8y.A00;
                abstractC4295MJs3 = abstractC4295MJs2;
            }
            abstractC4295MJsArr[1] = abstractC4295MJs2;
            List<AbstractC4295MJs> listAsList = Arrays.asList(abstractC4295MJsArr);
            r64.A09(1421677624, 0);
            int iA03 = Fv8.A03(r64, C6562NMk.A04(r64, 6), new Object[]{Unit.INSTANCE});
            20X r17 = 1Rt.A02;
            1Rt r53 = 2H1.A0j(2H1.A02(r17), Fv5.A0p(), ANT.A0U(iA03));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r41 = 2Jv.A09(2H1.A02(r17), "android.widget.TabWidget");
            ArrayList arrayListA0z2 = 001.A0z();
            for (AbstractC4295MJs abstractC4295MJs4 : listAsList) {
                String strA0I = 2ZT.A0I(r64, abstractC4295MJs4.A00);
                1Rt r43 = 20Y.A0g(2Jv.A09(2Jv.A07(C6615NOm.A01(2H1.A02(r17), r14, abstractC4295MJs4, 136), strA0I), "android.app.ActionBar$Tab"), abstractC4295MJs4.equals(r14.getValue()));
                ArrayList arrayListA0z3 = 001.A0z();
                boolean zEquals = abstractC4295MJs4.equals(r14.getValue());
                arrayListA0z3.add(new C3489Ltt(null, null, 2H1.A0V(2H1.A02(r17), AbstractC5346Mmq.A0K(r64, MGX.A2I)), 1QN.A01, null, 1RT.A03, zEquals ? MGY.A2d : MGY.A2p, MGV.A1f, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                boolean zEquals2 = abstractC4295MJs4.equals(r14.getValue());
                arrayListA0z3.add(new 2JV(AbstractC5346Mmq.A0H(r64, 2H1.A02(AbstractC5346Mmq.A0J(r64, 2QL.A08(2QL.A06(r17), Fv8.A0o()), zEquals2 ? MGW.A28 : MGW.A27)), zEquals2 ? MGY.A02 : MGY.A1N, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z2.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            arrayListA0z.add(new 2JV(r41, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            Object value = r14.getValue();
            if (csz.areEqual(value, abstractC4295MJs3)) {
                List list = this.A01;
                fum fumVar = this.A03;
                fum fumVar2 = this.A04;
                csz.A0q(list, 0);
                csz.A0q(fumVar, 1);
                C3585LvS c3585LvS = new C3585LvS();
                c3585LvS.A00 = list;
                c3585LvS.A01 = fumVar;
                c3585LvS.A02 = fumVar2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = c3585LvS;
            } else {
                if (!csz.areEqual(value, abstractC4295MJs)) {
                    throw 18k.A1A();
                }
                List list2 = this.A02;
                Integer num = 0Rv.A00;
                C4736Mao c4736Mao = new C4736Mao();
                c4736Mao.A00 = 1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C4813Mc5 c4813Mc5A00 = C5123MhN.A00(c4736Mao, num, false);
                LD6 ld6 = this.A00;
                fum fumVar3 = this.A03;
                csz.A0q(list2, 0);
                csz.A0g(fumVar3);
                C3365Lrt c3365Lrt = new C3365Lrt();
                c3365Lrt.A02 = list2;
                c3365Lrt.A00 = c4813Mc5A00;
                c3365Lrt.A01 = ld6;
                c3365Lrt.A03 = fumVar3;
                c3365Lrt.A04 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = c3365Lrt;
            }
            arrayListA0z.add(obj);
            return new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r64.A07();
            throw th;
        }
    }
}
