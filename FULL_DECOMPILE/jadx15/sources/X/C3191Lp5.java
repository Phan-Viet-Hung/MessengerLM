package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lp5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3191Lp5 extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public FbUserSession A07;
    public Uj3 A08;
    public C4681MZi A09;
    public C4335MLg A0A;
    public C2439Lc0 A0B;
    public MigColorScheme A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function0 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    /* JADX WARN: Code duplicated, block: B:52:0x0192  */
    public 1Jx render(2Gk r56) {
        boolean z;
        boolean z2;
        float f;
        csz.A0q(r56, 0);
        r56.A09(-1273637441, 0);
        try {
            C2439Lc0 c2439Lc0 = this.A0B;
            List list = c2439Lc0.A06;
            List listA15 = Fv6.A15(r56, C1629L7w.A03(this, 73), new Object[]{list});
            r56.A09(-1273637440, 0);
            String str = c2439Lc0.A02;
            int iA03 = Fv8.A03(r56, C1629L7w.A03(this, 69), new Object[]{str, listA15});
            r56.A09(-1273637439, 0);
            List listA13 = Fv7.A13(r56, L7X.A00(this, iA03, 11), new Object[]{str, list, Integer.valueOf(iA03)});
            r56.A09(-1273637438, 0);
            List listA14 = Fv7.A13(r56, C1629L7w.A03(listA13, 72), new Object[]{listA13});
            r56.A09(-1273637437, 0);
            2Vu r13 = 2Vk.A01(r56, C6566NMo.A07(150), new Object[]{str});
            r56.A07();
            r56.A09(-1273637436, 0);
            2Vu r39 = C6566NMo.A03(r56, new Object[]{str}, 153);
            r56.A09(-1273637435, 0);
            2Vu r5 = ANR.A0U(r56, C1629L7w.A03(listA15, 70), new Object[]{str});
            if (!(listA15 instanceof Collection) || !listA15.isEmpty()) {
                Iterator it = listA15.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (!AbstractC1602L6v.A1Y(r5, it.next())) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            r56.A09(-1273637434, 0);
            2Vw.A00(r56, new C1643L8k(3, r39, listA15, r5, z), new Object[]{str, listA15});
            r56.A07();
            r56.A09(-1273637433, 0);
            ML6 ml6 = (ML6) 2Gp.A00(r56, C6569NMr.A03(r13, listA14, 74), new Object[]{str, listA14});
            r56.A07();
            r56.A09(-1273637432, 0);
            2Vu r19 = C6566NMo.A04(r56, new Object[]{str}, 158);
            r56.A09(-828054928, 0);
            Set set = (Set) C6566NMo.A05(r56, new Object[]{str}, 151);
            r56.A07();
            r56.A09(-828054927, 0);
            Set set2 = (Set) C6566NMo.A05(r56, new Object[]{str}, 152);
            r56.A07();
            r56.A09(-828054926, 0);
            boolean zA1b = AbstractC1603L6w.A1b(r56, this.A08.A02);
            r56.A09(-828054925, 0);
            2np r18 = C6566NMo.A02(r56, 154);
            r56.A09(-828054924, 0);
            2np r38 = C6566NMo.A02(r56, 155);
            r56.A09(-828054923, 0);
            2np r41 = C6566NMo.A02(r56, 156);
            r56.A09(-828054922, 0);
            Function0 function0A11 = Fv3.A11(r56, C1629L7w.A03(r18, 71));
            r56.A09(-828054921, 0);
            C4681MZi c4681MZi = this.A09;
            if (this.A0L) {
                z2 = this.A0A == null;
            }
            C5306Mm3 c5306Mm3A02 = AbstractC5183MiS.A02(r56, c4681MZi, 200L, function0A11, z2);
            r56.A07();
            r56.A09(-828054920, 0);
            2np r6 = Fv3.A0Q(r56, C1629L7w.A03(c5306Mm3A02, 68));
            r56.A09(-828054919, 0);
            C4612MWl c4612MWl = (C4612MWl) C6566NMo.A05(r56, new Object[]{str}, 157);
            r56.A07();
            r56.A09(-828054897, 0);
            MLN mln = (MLN) 2Gp.A00(r56, new C6569NMr(r6, c4612MWl, 76), new Object[]{str});
            r56.A07();
            r56.A09(-828054896, 0);
            C6569NMr.A04(r56, c5306Mm3A02, r6, new Object[]{c5306Mm3A02}, 71);
            r56.A07();
            r56.A09(-828054895, 0);
            Boolean boolValueOf = Boolean.valueOf(this.A0M);
            C6569NMr.A04(r56, mln, this, new Object[]{str, boolValueOf}, 72);
            r56.A07();
            r56.A09(-828054894, 0);
            C1629L7w.A04(r56, mln, new Object[]{str}, 66);
            r56.A07();
            r56.A09(-828054893, 0);
            fum fumVarA12 = Fv3.A12(r56, new FgY(iA03, 2, listA13, this, listA14, ml6));
            r56.A09(-828054892, 0);
            Function1 function1A0r = Fv4.A0r(r56, new C6606NOd(5, ml6, set, this, set2, fumVarA12));
            r56.A09(-828054891, 0);
            Function1 function1A0r2 = Fv4.A0r(r56, new L7Q(1, fumVarA12, r13, set2, r19, ml6, listA13, set, this));
            r56.A09(-828054890, 0);
            Function1 function1A0r3 = Fv4.A0r(r56, new NNX(8, ml6, set, r19, this, set2, fumVarA12));
            r56.A09(-828054889, 0);
            List listA16 = Fv7.A13(r56, C6571NMt.A02(r19, r13, listA13, 30), new Object[]{listA13, r13.getValue(), r19.getValue()});
            boolean z3 = this.A0O || !this.A0N || (4HX.A1X(r39) && !z);
            int size = set.size();
            r56.A09(-828054888, 0);
            boolean z4 = this.A0N;
            List listA17 = Fv6.A15(r56, new NMM(this, listA16, size), new Object[]{Boolean.valueOf(z4), boolValueOf, 3, Integer.valueOf(size), listA16});
            int i = this.A04;
            long jA04 = Fv3.A04(i);
            int iFzs = r56.Fzs(jA04);
            r56.A09(-828054866, 0);
            List listA18 = Fv6.A15(r56, L7X.A00(listA17, iFzs, 10), new Object[]{listA17, Integer.valueOf(iFzs)});
            r56.A09(-828054865, 0);
            java.util.Map map = (java.util.Map) C6566NMo.A05(r56, new Object[]{str}, 159);
            r56.A07();
            r56.A09(-828054864, 0);
            2Vw.A00(r56, new SXj(0, listA18, map, r56), new Object[]{listA18, map});
            r56.A07();
            r56.A09(-828054863, 0);
            2Vw.A00(r56, new HqS(map, 6), new Object[]{map});
            r56.A07();
            r56.A09(-828054862, 0);
            fum fumVarA13 = Fv3.A12(r56, new FgZ(0, c5306Mm3A02, listA16, this, r39, z3));
            r56.A09(-828054861, 0);
            Function1 function1A0r4 = Fv4.A0r(r56, new NNX(7, c5306Mm3A02, set, listA16, this, set2, function1A0r2));
            float f2 = i;
            if (z3) {
                f = AbstractC5014MfN.A00[0];
            } else {
                int i2 = i;
                if (i < 1) {
                    i2 = 1;
                }
                f = 185.0f / i2;
            }
            float fA03 = AbstractC1602L6v.A03(r56, (f2 * (1.0f - f)) / 2.0f);
            r56.A09(-828054860, 0);
            Function0 function0A12 = Fv3.A11(r56, new C6533NLh(1, set, set2, r38, r39, this, r41, listA16, z3));
            r56.A09(-828054859, 0);
            C6569NMr.A04(r56, r18, function0A12, new Object[]{function0A12}, 73);
            r56.A07();
            r56.A09(-828054858, 0);
            Function1 function1A0r5 = Fv4.A0r(r56, new NNW(1, r38, function0A12, c5306Mm3A02, this, function1A0r4, z3));
            String str2 = c2439Lc0.A03;
            int size2 = listA16.size();
            18n.A19(r56, str2);
            String strA0L = size2 > 0 ? 2ZT.A0L(r56, new Object[]{str2, Integer.valueOf(size2)}, 2131886147, size2) : null;
            1Rt r1 = 20Y.A0c(2QL.A04(Fv4.A0S(1Rt.A02, jA04)), false);
            C4335MLg c4335MLg = this.A0A;
            if (c4335MLg == null) {
                1Rt r2 = 20Y.A0T(r1, function1A0r5);
                if (strA0L != null) {
                    r2 = 2Jv.A07(r2, strA0L);
                }
                r1 = 20Y.A0U(r2, new NNE(r38, r41, c5306Mm3A02, fA03, iFzs));
                if (c5306Mm3A02 != null) {
                    r1 = 20Y.A0W(r1, C6614NOl.A03(c5306Mm3A02, 60));
                }
            }
            String strA00 = MRL.A00(c2439Lc0);
            FbUserSession fbUserSession = this.A07;
            MigColorScheme migColorScheme = this.A0C;
            int i3 = this.A02;
            int i4 = this.A01;
            int size3 = listA16.size();
            C6596NNt c6596NNt = new C6596NNt(r56, r1, this, c4612MWl, listA16, function1A0r, function1A0r2, function1A0r3, fumVarA13, z3, zA1b);
            18n.A1B(str, strA00, fbUserSession, migColorScheme);
            C3144LoK c3144LoK = new C3144LoK();
            c3144LoK.A07 = str;
            c3144LoK.A08 = strA00;
            c3144LoK.A04 = fbUserSession;
            c3144LoK.A06 = migColorScheme;
            c3144LoK.A03 = i;
            c3144LoK.A01 = i3;
            c3144LoK.A00 = i4;
            c3144LoK.A02 = size3;
            c3144LoK.A0B = z4;
            c3144LoK.A0A = z3;
            c3144LoK.A05 = c4335MLg;
            c3144LoK.A09 = c6596NNt;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3144LoK;
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
