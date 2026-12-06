package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LqP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3273LqP extends 1NX {
    public final Function0 A00;
    public final adx A01;
    public final String A02;

    public C3273LqP(adx adxVar, String str, Function0 function0) {
        csz.A0n(str);
        csz.A0f(function0);
        this.A02 = str;
        this.A01 = adxVar;
        this.A00 = function0;
    }

    public 1Jx render(2Gk r30) {
        2JS r14 = Fv3.A0r(r30, 0);
        20X r0 = 1Rt.A02;
        1Rt r9 = 2H1.A0U(2H1.A09(r0, 2J6.A0D()), Fv5.A0m());
        ArrayList arrayListA0z = 001.A0z();
        long jA0J = 2J6.A0J();
        1Rt r16 = C6614NOl.A00(2H1.A0E(r0, jA0J), this, 140);
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new C3375Ls3(this.A01, null, EnumC4247MHw.SIZE_24, EnumC4249MHy.OUTLINE, 3IL.A0T, null));
        1Rt r17 = 2QL.A0Q(r0, (1S9) null, AbstractC1604L6x.A0a(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), (Float) null, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        String str = this.A02;
        Integer num = 0Rv.A0Y;
        3IL r18 = 3IL.A0W;
        1QN r20 = 1QN.A01;
        long jA07 = ANS.A07();
        arrayListA0z3.add(new C3430Lsw(r18, null, r20, str, num, 1, jA07, jA07, false));
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2IP(2H1.A0E(r0, jA0J), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
