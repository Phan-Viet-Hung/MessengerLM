package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3181Lov extends 1NX {
    public emx A00;
    public 1Pz A01;
    public 1Pz A02;
    public 1Pz A03;
    public 1Pz A04;
    public 1Pz A05;
    public 1Pz A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;

    public 1Jx render(2Gk r65) {
        csz.A0q(r65, 0);
        1S9 r55 = Fv5.A0l();
        20X r11 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A00;
        String strA0I = 2ZT.A0I(r65, 2132017438);
        String str = this.A0A;
        Function1 function1 = this.A0G;
        arrayListA0z.add(new C3486Ltq(null, null, emxVar, this.A04, null, null, strA0I, str, null, null, C6566NMo.A07(50), function1, null, iIS.A06.value, 1, false, true, true));
        String strA0I2 = 2ZT.A0I(r65, 2132017158);
        String str2 = this.A07;
        Function1 function2 = this.A0D;
        ArrayList arrayListA10 = Fv5.A10(new C3486Ltq(null, null, emxVar, this.A01, null, null, strA0I2, str2, null, null, C6566NMo.A07(50), function2, null, iIS.A04.value, 1, false, false, true), arrayListA0z);
        String strA0I3 = 2ZT.A0I(r65, 2132017159);
        String str3 = this.A08;
        Function1 function3 = this.A0E;
        arrayListA10.add(new C3486Ltq(null, null, emxVar, this.A02, null, null, strA0I3, str3, null, null, C6566NMo.A07(50), function3, null, iIS.A05.value, 1, false, false, true));
        ArrayList arrayListA11 = Fv5.A10(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false), arrayListA0z);
        String strA0I4 = 2ZT.A0I(r65, 2132017156);
        String str4 = this.A09;
        Function1 function4 = this.A0F;
        arrayListA11.add(new C3486Ltq(null, null, emxVar, this.A03, null, null, strA0I4, str4, null, null, C6566NMo.A07(50), function4, null, iIS.A03.value, 1, false, false, true));
        arrayListA0z.add(new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA11, false));
        1S9 r37 = Fv5.A0m();
        ArrayList arrayListA0z2 = 001.A0z();
        Float fA0d = 7Bs.A0d();
        Float fA0i = ANR.A0i();
        long jA07 = ANS.A07();
        1Rt r39 = 2QL.A0Q(r11, 1S9.A06(jA07), fA0d, fA0i, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        String strA0I5 = 2ZT.A0I(r65, 2132017155);
        String str5 = this.A0B;
        Function1 function5 = this.A0H;
        arrayListA0z3.add(new C3486Ltq(null, null, emxVar, this.A05, null, null, strA0I5, str5, null, null, C6566NMo.A07(50), function5, null, iIS.A02.value, 1, false, false, true));
        1Rt r310 = 2QL.A0Q(r11, AbstractC1601L6u.A0i(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), arrayListA0z2, jA07), fA0d, fA0i, (Float) null);
        ArrayList arrayListA0z4 = 001.A0z();
        String strA0I6 = 2ZT.A0I(r65, 2132017496);
        String str6 = this.A0C;
        Function1 function6 = this.A0I;
        arrayListA0z4.add(new C3486Ltq(null, null, emxVar, this.A06, null, null, strA0I6, str6, null, null, C6566NMo.A07(50), function6, null, iIS.A07.value, 1, false, false, true));
        arrayListA0z2.add(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2JV(r11, r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r11, r55, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
