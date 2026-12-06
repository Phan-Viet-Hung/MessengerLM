package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lhx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2749Lhx extends 1NX {
    public int A00;
    public MWG A01;
    public InterfaceC6972Nb1 A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r14) throws 0S4 {
        NUA nuaDRa;
        ImmutableList immutableListCQb;
        csz.A0q(r14, 0);
        InterfaceC6972Nb1 interfaceC6972Nb1 = this.A02;
        if (interfaceC6972Nb1 == null || (nuaDRa = interfaceC6972Nb1.DRa()) == null || (immutableListCQb = nuaDRa.CQb()) == null || immutableListCQb.isEmpty()) {
            return AbstractC1600L6t.A0P();
        }
        r14.A09(281556702, 0);
        try {
            2Vu r7 = Fv5.A0H(r14, C6557NMf.A02(this, 64));
            ArrayList arrayListA02 = 39B.A02(immutableListCQb);
            int iA0B = 0;
            for (Object obj : immutableListCQb) {
                int i = iA0B + 1;
                if (iA0B < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                InterfaceC6955Nak interfaceC6955Nak = (InterfaceC6955Nak) obj;
                String strValueOf = String.valueOf(interfaceC6955Nak.getName());
                NNC nnc = new NNC(iA0B, 0, r7, this);
                String strValueOf2 = String.valueOf(interfaceC6955Nak.getName());
                C2397LbK c2397LbK = new C2397LbK();
                c2397LbK.A01 = strValueOf;
                c2397LbK.A02 = nnc;
                c2397LbK.A00 = strValueOf2;
                iA0B = AbstractC1600L6t.A0B(c2397LbK, arrayListA02, i);
            }
            20X r3 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            int iA04 = 1Zw.A04(Fv7.A04(r7), 0, immutableListCQb.size() - 1);
            LI3 li3 = new LI3();
            li3.A01 = arrayListA02;
            li3.A00 = iA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            EnumC4058MAd enumC4058MAd = EnumC4058MAd.ON_SURFACE;
            C3622Lw3 c3622Lw3 = new C3622Lw3();
            c3622Lw3.A00 = li3;
            c3622Lw3.A01 = enumC4058MAd;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3622Lw3);
            return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r14.A07();
            throw th;
        }
    }
}
