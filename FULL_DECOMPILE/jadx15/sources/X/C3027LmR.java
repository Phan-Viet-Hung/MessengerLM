package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3027LmR extends 1NX {
    public C6403NEb A00;
    public C4388MNp A01;
    public Function1 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r39) throws 0S4 {
        csz.A0q(r39, 0);
        MGY mgy = MGY.A1N;
        C6403NEb c6403NEb = this.A00;
        int iA06 = AbstractC5346Mmq.A06(r39, mgy, c6403NEb.A0S);
        20X r5 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        C4388MNp c4388MNp = this.A01;
        String strA0i = Dhg.A0i(c4388MNp.A00);
        MGV mgv = MGV.A0B;
        arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0S(r5, Fv5.A0m()), 1QN.A07, null, 1RT.A03, MGY.A2p, mgv, GqK.A00, strA0i, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        List list = c4388MNp.A01;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            C4824McG c4824McG = (C4824McG) obj;
            boolean z = this.A05;
            Function1 function1 = this.A03;
            Function1 function2 = this.A02;
            csz.A0q(c4824McG, 0);
            C2972LlY c2972LlY = new C2972LlY();
            c2972LlY.A01 = c4824McG;
            c2972LlY.A00 = c6403NEb;
            c2972LlY.A04 = z;
            c2972LlY.A03 = function1;
            c2972LlY.A02 = function2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2972LlY);
            if (i < AbstractC1600L6t.A0C(list, 1) || this.A04) {
                arrayListA0z.add(new 2JV(20Y.A0G(Fv5.A0U(2H1.A02(r5), 1), iA06), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            i = i2;
        }
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
