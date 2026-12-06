package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lpv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3243Lpv extends 1NX {
    public final 1Rt A00;
    public final Function0 A01;

    public C3243Lpv(1Rt r1, Function0 function0) {
        csz.A0o(r1);
        this.A00 = r1;
        this.A01 = function0;
    }

    public 1Jx render(2Gk r41) {
        2JS r34 = Fv3.A0r(r41, 0);
        2JR r35 = 2JR.A03;
        1Rt r30 = 2H1.A0W(this.A00, Fv5.A0m());
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r41, 2132029409);
        MGV mgv = MGV.A0A;
        MGY mgy = MGY.A2p;
        20X r3 = 1Rt.A02;
        1Rt r10 = Fv6.A0X(r3, 2J6.A06());
        1QN r11 = 1QN.A07;
        1RT r13 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z.add(new C3489Ltt(null, null, r10, r11, null, r13, mgy, mgv, gqK, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        Function0 function0 = this.A01;
        if (function0 != null) {
            String strA0I2 = 2ZT.A0I(r41, 2132029389);
            arrayListA0z.add(new C3489Ltt(null, null, 20Y.A0T(Fv3.A0U(2H1.A0W(r3, Fv5.A0t())), C6613NOk.A04(function0, 52)), r11, null, r13, mgy, MGV.A1k, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        return new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, r34, r35, (5tT) null, (String) null, arrayListA0z, false);
    }
}
