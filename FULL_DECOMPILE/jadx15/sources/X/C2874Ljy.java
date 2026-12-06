package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ljy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2874Ljy extends 1NX {
    public L9P A00;
    public L9P A01;
    public Function1 A02;
    public boolean A03;

    public 1Jx render(2Gk r39) {
        Object objA0L = Fv3.A0N(r39).A0L(C5283MlA.class);
        if (objA0L == null) {
            throw 001.A0P();
        }
        2JR r33 = 2JR.A06;
        20X r13 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        2JS r21 = 2JS.A04;
        2JR r22 = 2JR.A03;
        1Rt r16 = 20Y.A0S(r13, "username_input");
        ArrayList arrayListA0z2 = 001.A0z();
        String strA0I = 2ZT.A0I(r39, 2132040153);
        L9P l9p = this.A01;
        boolean z = this.A03;
        C1664L9f c1664L9fA03 = C1664L9f.A03(objA0L, this, 133);
        Integer num = 0Rv.A0C;
        Integer num2 = 0Rv.A01;
        C6032Mzg c6032Mzg = new C6032Mzg();
        c6032Mzg.A00 = num2;
        c6032Mzg.A02 = null;
        c6032Mzg.A01 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        csz.A0o(l9p);
        C3016LmG c3016LmG = new C3016LmG();
        c3016LmG.A02 = strA0I;
        c3016LmG.A00 = l9p;
        c3016LmG.A03 = num;
        c3016LmG.A05 = z;
        c3016LmG.A01 = c6032Mzg;
        c3016LmG.A04 = c1664L9fA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c3016LmG);
        arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r17 = 20Y.A0S(ANS.A0P(r13, 2J6.A0E()), "password_input");
        ArrayList arrayListA0z3 = 001.A0z();
        String strA0I2 = 2ZT.A0I(r39, 2132034204);
        L9P l9p2 = this.A00;
        C6031Mzf c6031Mzf = new C6031Mzf();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C1664L9f c1664L9fA04 = C1664L9f.A03(objA0L, this, 134);
        csz.A0o(l9p2);
        C3016LmG c3016LmG2 = new C3016LmG();
        c3016LmG2.A02 = strA0I2;
        c3016LmG2.A00 = l9p2;
        c3016LmG2.A03 = num2;
        c3016LmG2.A05 = z;
        c3016LmG2.A01 = c6031Mzf;
        c3016LmG2.A04 = c1664L9fA04;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z3.add(c3016LmG2);
        arrayListA0z.add(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, r22, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r33, (5tT) null, (String) null, arrayListA0z, false);
    }
}
