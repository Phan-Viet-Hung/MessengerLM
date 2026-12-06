package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lno, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3112Lno extends 1NX {
    public 1Rt A00;
    public C5163Mi2 A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;
    public fum A05;
    public fum A06;
    public fum A07;
    public boolean A08;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:50:0x016a A[PHI: r4
      0x016a: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v7 java.lang.String), (r4v7 java.lang.String) binds: [B:48:0x0166, B:35:0x00b5, B:37:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r53) throws 0S4, 0Up {
        ArrayList arrayListA02;
        String strA0I;
        boolean z;
        ArrayList arrayListA0z;
        long jA07;
        1QN r20;
        1RT r22;
        C5114MhE c5114MhE;
        MAD mad;
        C5114MhE c5114MhE2;
        ido idpVar;
        csz.A0q(r53, 0);
        AbstractC4348MLt abstractC4348MLt = this.A01.A01;
        if (abstractC4348MLt instanceof MAE) {
            List list = ((MAE) abstractC4348MLt).A04;
            arrayListA02 = 39B.A02(list);
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                InterfaceC6700NRu interfaceC6700NRu = (InterfaceC6700NRu) obj;
                if (interfaceC6700NRu instanceof C6224N7c) {
                    idpVar = new ido();
                    idpVar.A00 = i;
                } else {
                    if (!(interfaceC6700NRu instanceof C6225N7d)) {
                        throw 18k.A1A();
                    }
                    String str = ((C6225N7d) interfaceC6700NRu).A01.A01;
                    NMI nmi = new NMI(i, 28, interfaceC6700NRu, this);
                    L7X l7xA00 = L7X.A00(this, i, 46);
                    NMI nmi2 = new NMI(i, 29, interfaceC6700NRu, this);
                    boolean z2 = this.A08;
                    iSW isw = iSW.A00;
                    C6615NOm c6615NOmA04 = C6615NOm.A04(interfaceC6700NRu, this, 162);
                    idpVar = new idp();
                    ((idp) idpVar).A00 = i;
                    ((idp) idpVar).A02 = str;
                    ((idp) idpVar).A05 = nmi;
                    ((idp) idpVar).A04 = l7xA00;
                    ((idp) idpVar).A03 = nmi2;
                    ((idp) idpVar).A07 = z2;
                    ((idp) idpVar).A01 = isw;
                    ((idp) idpVar).A06 = c6615NOmA04;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA02.add(idpVar);
                i = i2;
            }
        } else {
            if (!(abstractC4348MLt instanceof MAD)) {
                throw 18k.A1A();
            }
            arrayListA02 = QJa.A00;
        }
        r53.A09(-321035692, 0);
        try {
            62i r13 = AbstractC1601L6u.A0b(r53);
            if (!arrayListA02.isEmpty()) {
                20X r9 = this.A00;
                if (r9 == null) {
                    r9 = 1Rt.A02;
                }
                ArrayList arrayListA0z2 = 001.A0z();
                1Rt r23 = 2H1.A0F(1Rt.A02, Fv5.A0r());
                NMD nmdA00 = NMD.A00(r13, 46);
                long jA08 = ANS.A07();
                1PS r10 = r53.A0D;
                04s r2 = r10.A03.A01;
                XTE xte = r2.A06;
                boolean z3 = r2.A0O;
                boolean z4 = r2.A0g;
                Integer num = 0Rv.A00;
                8ek r6 = Fv3.A0b(r10);
                8ek.A05(r6, arrayListA02, C6607NOe.A02(63), new Hk0(r53, 26));
                arrayListA0z2.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r23, (2rI) null, (5pK) null, 9Pv.A09(r10, xte, AbstractC1600L6t.A08(r10.A0E, 1, jA08), z3, z4), r6.A01, r13, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, nmdA00, (1X4) null, (1X4) null, true, true, true, true, false));
                return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            boolean z5 = abstractC4348MLt instanceof MAD;
            if (!z5 || (mad = (MAD) abstractC4348MLt) == null || (c5114MhE2 = mad.A00) == null) {
                strA0I = null;
                if (!z5) {
                    z = true;
                }
                1Rt r39 = 2QR.A01(20Y.A0T(2H1.A0U(2H1.A0F(1Rt.A02, Fv6.A0u(98)), Fv5.A0l()), new C6604NOb(21, this.A03, z)), C6609NOg.A01(this.A02, 72));
                2JR r44 = 2JR.A03;
                2JS r43 = 2JS.A04;
                arrayListA0z = 001.A0z();
                if (strA0I == null) {
                    strA0I = 2ZT.A0I(r53, 2132029973);
                }
                MGV mgv = MGV.A0g;
                MGY mgy = MGY.A2d;
                jA07 = 2J6.A07();
                C4035M9g c4035M9gA00 = C4035M9g.A00(jA07);
                r20 = 1QN.A07;
                r22 = 1RT.A03;
                arrayListA0z.add(new C3489Ltt(null, null, null, r20, null, r22, mgy, mgv, c4035M9gA00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                if (z) {
                    arrayListA0z.add(new C3489Ltt(null, null, null, r20, null, r22, MGY.A2p, MGV.A0D, C4035M9g.A00(jA07), 2ZT.A0I(r53, 2132029975), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                return new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r43, r44, (5tT) null, (String) null, arrayListA0z, false);
            }
            strA0I = c5114MhE2.A00;
            MAD mad2 = (MAD) abstractC4348MLt;
            if (mad2 == null || (c5114MhE = mad2.A00) == null) {
                z = true;
            } else {
                z = c5114MhE.A01;
            }
            1Rt r310 = 2QR.A01(20Y.A0T(2H1.A0U(2H1.A0F(1Rt.A02, Fv6.A0u(98)), Fv5.A0l()), new C6604NOb(21, this.A03, z)), C6609NOg.A01(this.A02, 72));
            2JR r45 = 2JR.A03;
            2JS r46 = 2JS.A04;
            arrayListA0z = 001.A0z();
            if (strA0I == null) {
                strA0I = 2ZT.A0I(r53, 2132029973);
            }
            MGV mgv2 = MGV.A0g;
            MGY mgy2 = MGY.A2d;
            jA07 = 2J6.A07();
            C4035M9g c4035M9gA01 = C4035M9g.A00(jA07);
            r20 = 1QN.A07;
            r22 = 1RT.A03;
            arrayListA0z.add(new C3489Ltt(null, null, null, r20, null, r22, mgy2, mgv2, c4035M9gA01, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            if (z) {
                arrayListA0z.add(new C3489Ltt(null, null, null, r20, null, r22, MGY.A2p, MGV.A0D, C4035M9g.A00(jA07), 2ZT.A0I(r53, 2132029975), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            return new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, r46, r45, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
