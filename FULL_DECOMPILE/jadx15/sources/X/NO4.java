package X;

import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NO4 extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NO4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, String str, int i, int i2, boolean z, boolean z2, boolean z3) {
        super(1);
        this.$t = i2;
        this.A08 = obj;
        this.A00 = i;
        this.A06 = obj6;
        this.A02 = obj4;
        this.A05 = obj7;
        this.A0B = z;
        this.A03 = obj5;
        this.A07 = obj2;
        this.A09 = str;
        this.A04 = obj8;
        this.A0C = z2;
        this.A01 = obj3;
        this.A0A = z3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CardDetails cardDetails;
        2IP c3486Ltq;
        1Rz r3 = (1Rz) obj;
        if (this.$t == 0) {
            csz.A0q(r3, 0);
            C3132Lo8 c3132Lo8 = (C3132Lo8) this.A08;
            r3.A00(new C3411Lsd(c3132Lo8.A05, c3132Lo8.A06, (Function1) this.A06, (Function1) this.A05, this.A00, AbstractC1602L6v.A1Z(this.A02), false, false));
            if (this.A0B && (cardDetails = (CardDetails) this.A03) != null) {
                emx emxVar = c3132Lo8.A05;
                2Gk r4 = (2Gk) this.A07;
                String strA0I = 2ZT.A0I(r4, 2132017313);
                String str = this.A09;
                int iA00 = emu.A00(cardDetails);
                c3486Ltq = new C3486Ltq(null, null, emxVar, (1Pz) this.A01, 1S9.A06(d81.A0D), Integer.valueOf(C4850Mch.A00(c3132Lo8.A05.A0O, 1js.A2C)), strA0I, str, null, 2ZT.A0I(r4, 2132017626), C6565NMn.A00(c3132Lo8, 1, this.A0A), (Function1) this.A04, null, iA00, 4, this.A0C, true, true);
            }
            return Unit.INSTANCE;
        }
        csz.A0q(r3, 0);
        1S9 r35 = Fv5.A0m();
        C3066Ln4 c3066Ln4 = (C3066Ln4) this.A08;
        2Vu r11 = (2Vu) this.A03;
        Function1 function1 = (Function1) this.A06;
        2Vu r8 = (2Vu) this.A02;
        Function1 function2 = (Function1) this.A05;
        2Gk r5 = (2Gk) this.A07;
        String str2 = this.A09;
        int i = this.A00;
        Function1 function3 = (Function1) this.A04;
        boolean z = this.A0C;
        1Pz r1 = (1Pz) this.A01;
        boolean z2 = this.A0B;
        boolean z3 = this.A0A;
        20X r34 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new C3411Lsd(c3066Ln4.A03, Collections.singletonList(c3066Ln4.A04), function1, function2, Fv7.A04(r11), 4HX.A1X(r8), true, false));
        arrayListA0z.add(new C3486Ltq(null, null, c3066Ln4.A03, r1, null, null, 2ZT.A0I(r5, 2132017313), str2, 2ZT.A0I(r5, 2132017367), null, C6565NMn.A00(c3066Ln4, 2, z3), function3, null, i, 4, z, true, !z2));
        c3486Ltq = new 2IP(r34, r35, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        r3.A00(c3486Ltq);
        return Unit.INSTANCE;
    }
}
