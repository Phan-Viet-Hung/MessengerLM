package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7R extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;
    public final Object A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7R(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        super(0);
        this.$t = i;
        this.A03 = obj12;
        this.A07 = obj10;
        this.A08 = obj2;
        this.A01 = obj3;
        this.A00 = obj4;
        this.A0B = obj5;
        this.A05 = obj11;
        this.A02 = obj9;
        this.A04 = obj6;
        this.A06 = obj7;
        this.A09 = obj;
        this.A0A = obj8;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                1G5 r10 = 7Br.A1D();
                62i r3 = (62i) this.A06;
                Object obj = this.A01;
                Object obj2 = this.A08;
                L89 l89A00 = L89.A00(obj, obj2, r3, 30);
                Function1 function1 = (Function1) this.A00;
                Function1 function2 = (Function1) this.A07;
                2np r2 = (2np) this.A09;
                2np r1 = (2np) this.A0B;
                C6569NMr c6569NMr = new C6569NMr(r2, r1, 54);
                Function1 function3 = (Function1) this.A04;
                Fv6.A1Z(function1, function2, function3);
                LEM lem = new LEM();
                lem.A05 = l89A00;
                lem.A04 = function1;
                lem.A03 = function2;
                lem.A01 = c6569NMr;
                lem.A02 = function3;
                lem.A00 = new C4628MXc();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object obj3 = this.A03;
                Object obj4 = this.A02;
                Object obj5 = this.A0A;
                Object obj6 = this.A05;
                C6600NNx c6600NNx = new C6600NNx(0, obj2, r10, obj, obj5, obj4, lem, obj3, obj6, r2, r1);
                r3.A07(c6600NNx);
                c6600NNx.invoke(r3.A00());
                return Fv3.A0K(new NMU(2, obj6, lem, r1, r2, r3, r10));
            case TonePalette.NEUTRAL /* 1 */:
                2Vu r4 = (2Vu) this.A04;
                2Vu r5 = (2Vu) this.A05;
                2Vu r6 = (2Vu) this.A00;
                2np r7 = (2np) this.A02;
                2Vu r8 = (2Vu) this.A06;
                2Vu r9 = (2Vu) this.A01;
                TkS tkS = (TkS) this.A03;
                return new VGf(r7, (2np) this.A0A, r4, r5, r6, r8, r9, (2Vu) this.A09, (2Vu) this.A08, (62i) this.A07, tkS, (C4695Ma2) this.A0B);
            default:
                Fwl fwl = (Fwl) this.A03;
                AV5 av5 = Fwl.A0P;
                if (!fwl.A0K) {
                    return null;
                }
                FbUserSession fbUserSession = fwl.A03;
                2o2 r11 = (2o2) this.A07;
                1PX r12 = (1PX) this.A08;
                1PX r13 = (1PX) this.A01;
                1PX r14 = (1PX) this.A00;
                1PX r15 = (1PX) this.A0B;
                9S6 r16 = fwl.A02;
                Object obj7 = this.A05;
                Object obj8 = this.A02;
                return new T9U(r16, fbUserSession, r12, r13, r14, r15, r11, new NNX(16, this.A04, obj7, this.A0A, obj8, this.A06, this.A09));
        }
    }
}
