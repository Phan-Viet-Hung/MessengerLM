package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lp4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3190Lp4 extends 1NX {
    public emx A00;
    public 1Pz A01;
    public 1Pz A02;
    public 1Pz A03;
    public 1Pz A04;
    public 1Pz A05;
    public 1Pz A06;
    public Integer A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public List A0E;
    public java.util.Map A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public Function1 A0K;
    public Function1 A0L;
    public Function1 A0M;
    public boolean A0N;
    public boolean A0O;

    public 1Jx render(2Gk r30) {
        csz.A0q(r30, 0);
        1S9 r20 = Fv6.A0u(12);
        20X r19 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A00;
        2Qs r4 = 2Qs.A08;
        csz.A0q(emxVar, 0);
        C3118Lnu c3118Lnu = new C3118Lnu();
        c3118Lnu.A01 = emxVar;
        c3118Lnu.A00 = 2132017165;
        c3118Lnu.A04 = r4;
        c3118Lnu.A02 = null;
        c3118Lnu.A03 = null;
        c3118Lnu.A07 = null;
        c3118Lnu.A08 = null;
        c3118Lnu.A06 = null;
        c3118Lnu.A05 = null;
        c3118Lnu.A09 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3118Lnu);
        if (this.A0O) {
            List list = this.A0E;
            Integer num = this.A07;
            Function1 function1 = this.A0K;
            java.util.Map map = this.A0F;
            HqC.A1V(list, function1, map);
            C2914Lkc c2914Lkc = new C2914Lkc();
            c2914Lkc.A00 = emxVar;
            c2914Lkc.A02 = list;
            c2914Lkc.A01 = num;
            c2914Lkc.A04 = function1;
            c2914Lkc.A03 = map;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2914Lkc);
        }
        if (this.A0N) {
            String str = this.A0B;
            String str2 = this.A08;
            String str3 = this.A09;
            String str4 = this.A0A;
            String str5 = this.A0C;
            String str6 = this.A0D;
            Function1 function2 = this.A0J;
            Function1 function3 = this.A0G;
            Function1 function4 = this.A0H;
            Function1 function5 = this.A0I;
            Function1 function6 = this.A0L;
            Function1 function7 = this.A0M;
            1Pz r10 = this.A04;
            1Pz r9 = this.A01;
            1Pz r8 = this.A02;
            1Pz r7 = this.A03;
            1Pz r6 = this.A05;
            1Pz r5 = this.A06;
            Fv8.A1R(str, str2, str3, str4, str5);
            ANS.A1H(str6, function2, function3);
            AbstractC1602L6v.A1R(function4, function5, function6);
            csz.A0q(function7, 12);
            4HX.A1S(r10, r9, r8, r7);
            csz.A0q(r6, 17);
            csz.A0q(r5, 18);
            C3181Lov c3181Lov = new C3181Lov();
            c3181Lov.A00 = emxVar;
            c3181Lov.A0A = str;
            c3181Lov.A07 = str2;
            c3181Lov.A08 = str3;
            c3181Lov.A09 = str4;
            c3181Lov.A0B = str5;
            c3181Lov.A0C = str6;
            c3181Lov.A0G = function2;
            c3181Lov.A0D = function3;
            c3181Lov.A0E = function4;
            c3181Lov.A0F = function5;
            c3181Lov.A0H = function6;
            c3181Lov.A0I = function7;
            c3181Lov.A04 = r10;
            c3181Lov.A01 = r9;
            c3181Lov.A02 = r8;
            c3181Lov.A03 = r7;
            c3181Lov.A05 = r6;
            c3181Lov.A06 = r5;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3181Lov);
        }
        return new 2IP(r19, r20, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
