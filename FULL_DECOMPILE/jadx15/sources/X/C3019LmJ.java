package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3019LmJ extends 1NX {
    public int A00;
    public 1Rt A01;
    public C4731Maj A02;
    public M4Q A03;
    public MGY A04;
    public Function1 A05;

    public 1Jx render(2Gk r43) {
        csz.A0q(r43, 0);
        M4Q m4q = this.A03;
        if (m4q.A00 == 0) {
            return AbstractC1600L6t.A0P();
        }
        2JS r36 = 2JS.A04;
        2JR r37 = 2JR.A03;
        1Rt r6 = 2H1.A02(this.A01);
        long jA09 = 2J6.A09();
        1Rt r31 = 2H1.A0x(r6, (1S9) null, (1S9) null, (1S9) null, Fv5.A0n(), 1S9.A06(jA09), 1S9.A06(jA09), (1S9) null);
        ArrayList arrayListA0z = 001.A0z();
        String str = m4q.A02;
        MGV mgv = MGV.A03;
        MGY mgy = MGY.A2d;
        20X r4 = 1Rt.A02;
        arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0M(2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), Fv5.A0m()), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        1Rt r8 = new 1Rt((1Rt) null, (1Rx) null).A00(2QR.A04(r4, C1612L7f.A03(this, 105)));
        String strA0I = 2ZT.A0I(r43, this.A00);
        Integer num = 0Rv.A01;
        MGY mgy2 = this.A04;
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 80);
        C3064Ln2 c3064Ln2 = new C3064Ln2();
        c3064Ln2.A03 = strA0I;
        c3064Ln2.A04 = num;
        c3064Ln2.A06 = true;
        c3064Ln2.A05 = c1618L7lA04;
        c3064Ln2.A02 = mgy2;
        c3064Ln2.A01 = null;
        c3064Ln2.A00 = r8;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3064Ln2);
        return new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
    }
}
