package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNP extends Vuw implements Function1 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNP(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.$t = i2;
        this.A04 = obj;
        this.A00 = i;
        this.A03 = obj3;
        this.A01 = obj2;
        this.A02 = obj4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1Rz r0;
        C3204LpI c3204LpI;
        switch (this.$t) {
            case 0:
                r0 = (1Rz) obj;
                csz.A0q(r0, 0);
                C2985Lll c2985Lll = (C2985Lll) this.A04;
                r0.A00(new C3411Lsd(c2985Lll.A02, c2985Lll.A03, (Function1) this.A03, (Function1) this.A02, this.A00, AbstractC1602L6v.A1Z(this.A01), true, false));
                emx emxVar = c2985Lll.A02;
                C2735Lhj c2735Lhj = new C2735Lhj();
                c2735Lhj.A02 = emxVar;
                c2735Lhj.A00 = 2132476482;
                c2735Lhj.A01 = 2132017459;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r0.A00(c2735Lhj);
                if (eef.A00(c2985Lll.A02)) {
                    emx emxVar2 = c2985Lll.A02;
                    csz.A0n(emxVar2);
                    c3204LpI = new C3204LpI();
                    c3204LpI.A00 = emxVar2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r0.A00(c3204LpI);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r0 = (1Rz) obj;
                20X r10 = Fv3.A0S(r0, 0);
                long j = d83.A0B;
                1Rt r13 = 2H1.A0S(r10, 1S9.A06(j));
                C3114Lnq c3114Lnq = (C3114Lnq) this.A04;
                ArrayList arrayListA0z = 001.A0z();
                emx emxVar3 = c3114Lnq.A03;
                long j2 = C3500Lu4.A05;
                csz.A0q(emxVar3, 0);
                C3500Lu4 c3500Lu4 = new C3500Lu4();
                c3500Lu4.A00 = emxVar3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3500Lu4);
                r0.A00(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                if (!c3114Lnq.A04.isEmpty()) {
                    1Rt r14 = Fv6.A0R(r10, j);
                    int i = this.A00;
                    Function1 function1 = (Function1) this.A03;
                    2Vu r1 = (2Vu) this.A01;
                    Function1 function2 = (Function1) this.A02;
                    ArrayList arrayListA0z2 = 001.A0z();
                    arrayListA0z2.add(new C3411Lsd(c3114Lnq.A03, c3114Lnq.A04, function1, function2, i, 4HX.A1X(r1), false, false));
                    c3204LpI = new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    r0.A00(c3204LpI);
                }
                return Unit.INSTANCE;
            default:
                csz.A0n(obj);
                C3399LsR c3399LsR = (C3399LsR) this.A04;
                FbUserSession fbUserSession = c3399LsR.A02;
                NTT ntt = c3399LsR.A04;
                int i2 = c3399LsR.A01;
                List list = c3399LsR.A06;
                EnumC4076MAw enumC4076MAw = c3399LsR.A05;
                int i3 = enumC4076MAw == EnumC4076MAw.EVEN_WIDTH ? 12 : 16;
                int i4 = enumC4076MAw == EnumC4076MAw.CENTERED ? 8 : 0;
                2LP r5 = ANR.A0T(C1612L7f.A03(this.A02, 24));
                1Rt r3 = (1Rt) ((1G5) this.A03).element;
                int i5 = this.A00;
                int[] iArr = (int[]) this.A01;
                18m.A1A(fbUserSession, ntt, list);
                C3121Lnx c3121Lnx = new C3121Lnx();
                c3121Lnx.A04 = fbUserSession;
                c3121Lnx.A07 = ntt;
                c3121Lnx.A08 = list;
                c3121Lnx.A00 = i5;
                c3121Lnx.A02 = i2;
                c3121Lnx.A03 = i3;
                c3121Lnx.A09 = iArr;
                c3121Lnx.A01 = i4;
                c3121Lnx.A05 = r5;
                c3121Lnx.A06 = r3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3121Lnx;
        }
    }
}
