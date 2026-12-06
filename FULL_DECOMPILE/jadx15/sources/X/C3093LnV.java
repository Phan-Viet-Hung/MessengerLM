package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3093LnV extends 1NX {
    public C6403NEb A00;
    public C4388MNp A01;
    public Function1 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r40) throws 0S4 {
        csz.A0q(r40, 0);
        MGY mgy = MGY.A1N;
        C6403NEb c6403NEb = this.A00;
        int iA06 = AbstractC5346Mmq.A06(r40, mgy, c6403NEb.A0S);
        20X r9 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        C4388MNp c4388MNp = this.A01;
        String strA0i = Dhg.A0i(c4388MNp.A00);
        boolean z = this.A04;
        int i = 0;
        arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0S(r9, 1S9.A06((z && this.A05) ? ANS.A07() : 2J6.A0G())), 1QN.A07, null, 1RT.A03, MGY.A2p, z ? MGV.A09 : MGV.A0B, GqK.A00, strA0i, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        List list = c4388MNp.A01;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C4824McG c4824McG = (C4824McG) obj;
            boolean z2 = this.A07;
            Function1 function1 = this.A03;
            Function1 function2 = this.A02;
            csz.A0q(c4824McG, 0);
            C3024LmO c3024LmO = new C3024LmO();
            c3024LmO.A01 = c4824McG;
            c3024LmO.A00 = c6403NEb;
            c3024LmO.A05 = z2;
            c3024LmO.A04 = z;
            c3024LmO.A03 = function1;
            c3024LmO.A02 = function2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3024LmO);
            if (i < AbstractC1600L6t.A0C(list, 1) || this.A06) {
                arrayListA0z.add(new 2JV(20Y.A0G(Fv5.A0U(2H1.A02(r9), 1), iA06), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            i = i2;
        }
        return new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
