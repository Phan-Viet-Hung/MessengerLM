package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Lra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3346Lra extends 1NX {
    public FbUserSession A00;
    public 1Jx A01;
    public C4973Meh A02;
    public MigColorScheme A03;
    public List A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    private final 2JV A03(List list, int i) throws 0S4 {
        2JS r19 = 2JS.A04;
        20X r4 = 1Rt.A02;
        Float fValueOf = Float.valueOf(0.0f);
        1Rt r14 = 2QL.A0Q(r4, (1S9) null, (Float) null, fValueOf, (Float) null);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        int i2 = i;
        while (it.hasNext()) {
            C4635MXj c4635MXj = (C4635MXj) it.next();
            2JR r36 = 2JR.A03;
            1Rt r31 = 2QL.A0Q(2H1.A0E(r4, 2J6.A0B()), (1S9) null, (Float) null, fValueOf, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            int i3 = 0;
            for (Object obj : c4635MXj.A01) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                int iA00 = 001.A00(obj);
                List list2 = this.A04;
                i++;
                int iA0A = 7Bt.A0A(list2, i2 % list2.size());
                1Rt r21 = 2QL.A0Q(ANS.A0P(r4, i3 > 0 ? Fv3.A04(c4635MXj.A00) : ANS.A07()), (1S9) null, (Float) null, fValueOf, (Float) null);
                ArrayList arrayListA0z3 = 001.A0z();
                FbUserSession fbUserSession = this.A00;
                csz.A0q(fbUserSession, 0);
                arrayListA0z3.add(new QqW(fbUserSession, Fv7.A0X(r4, iA00), 0.0f, iA0A, 0));
                arrayListA0z2.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                i3 = i4;
                i2 = i;
            }
            arrayListA0z.add(new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, r19, r36, (5tT) null, (String) null, arrayListA0z2, false));
        }
        return new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r45) {
        2JS r28 = Fv3.A0r(r45, 0);
        20X r6 = 1Rt.A02;
        long jA09 = 2J6.A09();
        1S9 r1 = 1S9.A06(jA09);
        long jA0E = 2J6.A0E();
        1Rt r34 = 20Y.A0B(Fv5.A0X(2H1.A0j(r6, r1, 1S9.A06(jA0E)), this.A03));
        ArrayList arrayListA0z = 001.A0z();
        if (!this.A04.isEmpty()) {
            2JR r29 = 2JR.A03;
            1Rt r8 = 2QL.A06(r6);
            long jA07 = ANS.A07();
            1Rt r23 = 2Jv.A01(2QL.A0O(r8, 1S9.A06(jA07), 1S9.A06(jA09), 1S9.A06(jA07), 1S9.A06(jA0E)));
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(A03(AbstractC5012MfL.A04, 0));
            arrayListA0z2.add(new 2JV(2QL.A0Q(Fv4.A0Q(r6, 257), (1S9) null, (Float) null, ANR.A0i(), (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z2.add(A03(AbstractC5012MfL.A05, AbstractC5012MfL.A00));
            arrayListA0z.add(new 2JV(r23, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r28, r29, (5tT) null, (String) null, arrayListA0z2, false));
        }
        1Jx r0 = this.A01;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        return new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
