package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lm8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3008Lm8 extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public 1Jx A02;
    public 1Jx A03;
    public 1Jx A04;
    public boolean A05;

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        Object objA0y = AbstractC1601L6u.A0y(r34, AbstractC4595MVu.A01);
        if (objA0y == null) {
            throw 001.A0P();
        }
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) objA0y;
        r34.A08(-1426418708);
        try {
            int iA00 = InterfaceC6749NTt.A00(r34, MCS.SURFACE_INSET, interfaceC6749NTt);
            r34.A08(-1426418707);
            int iA01 = InterfaceC6749NTt.A00(r34, MCS.SURFACE_CHIP, interfaceC6749NTt);
            r34.A08(-1426418706);
            int iA02 = InterfaceC6749NTt.A00(r34, MCS.SURFACE_PAGE, interfaceC6749NTt);
            r34.A08(-1426418705);
            int iA03 = InterfaceC6749NTt.A00(r34, MCS.DIVIDER, interfaceC6749NTt);
            float fA00 = Fv3.A00(r34, 2J6.A0G());
            float fA01 = Fv3.A00(r34, 2J6.A0M());
            int iA04 = Fv4.A01(r34, 1);
            r34.A09(-1426418704, 0);
            Integer numValueOf = Integer.valueOf(iA02);
            Integer numValueOf2 = Integer.valueOf(iA03);
            Float fValueOf = Float.valueOf(fA00);
            Float fValueOf2 = Float.valueOf(fA01);
            Integer numValueOf3 = Integer.valueOf(iA04);
            9A6 r7 = (9A6) 2Gp.A00(r34, new NLE(iA02, iA04, iA03, 0, fA00, fA01), new Object[]{numValueOf, numValueOf2, fValueOf, fValueOf2, numValueOf3});
            r34.A07();
            r34.A09(-1426418703, 0);
            9A6 r12 = AbstractC1602L6v.A0g(r34, new NLE(iA00, iA04, iA03, 1, fA01, fA00), new Object[]{Integer.valueOf(iA00), numValueOf2, fValueOf, fValueOf2, numValueOf3});
            20X r10 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r9 = 2QL.A0Q(r10, (1S9) null, fA0d, fA0d, (Float) null);
            long jA0E = 2J6.A0E();
            1Rt r23 = 2H1.A0s(r9, 1S9.A06(jA0E), 1S9.A06(jA0E), Fv6.A0u(4));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r8 = 2QL.A0Q(r10, (1S9) null, fA0d, fA0d, (Float) null);
            AU4 au4 = AU3.A00;
            long jA07 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A05(r34, Fv6.A0U(r8, jA07), new NNC(iA01, 4, r7, this), jA07, jA07));
            1Rt r13 = 20Y.A02(r12, Fv6.A0X(2QL.A0Q(r10, (1S9) null, (Float) null, ANR.A0i(), (Float) null), jA0E));
            ArrayList arrayListA0z2 = 001.A0z();
            1Jx r0 = this.A04;
            if (r0 != null) {
                arrayListA0z2.add(r0);
            }
            arrayListA0z.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
