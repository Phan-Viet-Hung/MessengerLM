package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lon, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3173Lon extends 1NX {
    public emx A00;
    public 1Pz A01;
    public 1Pz A02;
    public 1Pz A03;
    public String A04;
    public String A05;
    public String A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public 1Jx render(2Gk r71) {
        csz.A0q(r71, 0);
        r71.A09(-926044659, 0);
        try {
            Function1 function1A02 = C6610NOh.A02(r71, this, 56);
            r71.A09(-926044658, 0);
            Function1 function1A03 = C6610NOh.A02(r71, this, 58);
            r71.A09(-926044657, 0);
            Function1 function1A04 = C6610NOh.A02(r71, this, 57);
            20X r13 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            1S9 r61 = Fv5.A0l();
            ArrayList arrayListA0z2 = 001.A0z();
            ArrayList arrayListA0z3 = 001.A0z();
            emx emxVar = this.A00;
            String strA0I = 2ZT.A0I(r71, 2132017325);
            String str = this.A04;
            Function1 function1 = this.A07;
            1Pz r6 = this.A01;
            iUA iua = new iUA();
            arrayListA0z3.add(new C3486Ltq(new iU9(), iua, emxVar, r6, null, null, strA0I, str, 2ZT.A0I(r71, 2132017394), null, C6566NMo.A07(50), function1, function1A02, 255, 4, this.A0D, true, true));
            arrayListA0z2.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            1S9 r20 = Fv5.A0m();
            ArrayList arrayListA0z4 = 001.A0z();
            Float fA0d = 7Bs.A0d();
            Float fA0i = ANR.A0i();
            long jA07 = ANS.A07();
            1Rt r22 = 2QL.A0Q(r13, 1S9.A06(jA07), fA0d, fA0i, (Float) null);
            ArrayList arrayListA0z5 = 001.A0z();
            String strA0I2 = 2ZT.A0I(r71, 2132017299);
            String str2 = this.A06;
            Function1 function2 = this.A09;
            1Pz r15 = this.A03;
            iUB iub = new iUB();
            arrayListA0z5.add(new C3486Ltq(new iU8(), iub, emxVar, r15, null, null, strA0I2, str2, 2ZT.A0I(r71, 2132017393), null, C6566NMo.A07(50), function2, function1A03, 255, 4, this.A0F, false, true));
            1Rt r23 = 2QL.A0Q(r13, AbstractC1601L6u.A0i(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false), arrayListA0z4, jA07), fA0d, fA0i, (Float) null);
            ArrayList arrayListA0z6 = 001.A0z();
            String strA0I3 = 2ZT.A0I(r71, 2132017314);
            String str3 = this.A05;
            Function1 function3 = this.A08;
            1Pz r8 = this.A02;
            csz.A0q(str, 0);
            iU6 iu6 = new iU6();
            iu6.A00 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z6.add(new C3486Ltq(iu6, null, emxVar, r8, null, null, strA0I3, str3, 2ZT.A0I(r71, 2132017392), null, C6566NMo.A07(50), function3, function1A04, 255, 4, this.A0E, false, true));
            arrayListA0z4.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            arrayListA0z2.add(new 2JV(r13, r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z.add(new 2IP(r13, r61, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r71.A07();
            throw th;
        }
    }
}
