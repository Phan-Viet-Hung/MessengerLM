package X;

import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.LmL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3021LmL extends 1NX {
    public float A00;
    public 1Rt A01;
    public List A02;
    public Function0 A03;
    public fum A04;
    public Function3 A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r66) throws 0S4 {
        csz.A0q(r66, 0);
        r66.A09(-981656445, 0);
        try {
            long jA07 = AbstractC1604L6x.A07(r66, C6556NMe.A02(r66, 135), new Object[0]);
            r66.A09(-981656444, 0);
            2Vu r13 = C6564NMm.A01(r66, 20);
            r66.A09(-981656443, 0);
            62i r9 = (62i) C6564NMm.A04(r66, new Object[0], 21);
            r66.A07();
            LEG leg = new LEG(3, r13, r9, this);
            1Rt r1 = this.A01;
            ArrayList arrayListA0z = 001.A0z();
            float f = this.A00;
            long jA09 = 2J6.A09();
            int iFzs = r66.Fzs(jA09);
            List list = this.A02;
            int size = list.size();
            int iFzs2 = r66.Fzs(jA09);
            long jA0G = 2J6.A0G();
            int iFzs3 = r66.Fzs(jA0G);
            1PS r7 = r66.A0D;
            int i = (7Bs.A0D(r7.A0B).widthPixels - (iFzs2 * 2)) - iFzs3;
            if (size < 2) {
                i += iFzs3;
            }
            int iFzs4 = r66.Fzs(jA0G);
            2As r57 = 2As.A03;
            20X r12 = 1Rt.A02;
            1Rt r28 = 2H1.A0R(2H1.A09(2H1.A08(r12, 100.0f), ((long) ((int) (i / f))) | 9221401712017801216L), Fv4.A0d(iFzs4));
            1S9 r35 = 1S9.A06(jA09);
            1S9 r36 = 1S9.A06(jA09);
            long jA08 = ANS.A07();
            6C6 r23 = 8et.A0U;
            04s r2 = r7.A03.A01;
            XTE xte = r2.A06;
            boolean z = r2.A0O;
            boolean z2 = r2.A0g;
            Integer num = 0Rv.A00;
            8el r32 = new 8el();
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                SpotlightItem spotlightItem = (SpotlightItem) obj;
                8el.A04(r32, spotlightItem, C6571NMt.A02(new NP5(r13, this, spotlightItem, i, iFzs, i2, jA07), new 8em(r7), spotlightItem, 18), new Object[]{r13, spotlightItem}, 100.0f, false);
                i2 = i3;
            }
            arrayListA0z.add(new 8er(r23, (6CF) null, (5yA) null, leg, (2Cj) null, r28, (2rI) null, (5pK) null, 9Pv.A04((Vxs) null, r7, xte, r57, Integer.MAX_VALUE, AbstractC1600L6t.A08(r7.A0E, 1, jA08), z, z2), r32, r9, (9Ua) null, r35, r36, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            String strA0I = 2ZT.A0I(r66, 2132029362);
            arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0n(r12, 1S9.A06(jA0G), 1S9.A06(2J6.A0M()), 1S9.A06(2J6.A0E())), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A1e, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            return new 2IP(r1, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r66.A07();
            throw th;
        }
    }
}
