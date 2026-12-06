package X;

import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP7 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP7(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        super(2);
        this.$t = i;
        this.A03 = obj2;
        this.A05 = z;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj5;
        this.A04 = obj4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:45:0x0263  */
    /* JADX WARN: Code duplicated, block: B:56:0x02d9 A[PHI: r10
      0x02d9: PHI (r10v3 X.0T5) = (r10v1 X.0T5), (r10v2 X.0T5), (r10v4 X.0T5) binds: [B:37:0x0247, B:24:0x01a6, B:21:0x0165] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        0T5 r10;
        boolean z;
        0TC r2;
        Object objA0K;
        Function1 function1;
        Function0 function0;
        fum fumVar;
        C3595Lvc c3595Lvc;
        Object obj3;
        switch (this.$t) {
            case 0:
                r10 = (0T5) obj;
                int iA00 = 001.A00(obj2);
                if (Dhg.A1Q(r10, iA00, Dhj.A1D(iA00))) {
                    OcY ocY = (OcY) this.A04;
                    OHI ohi = (OHI) this.A03;
                    Xef.A04(r10, ocY, ohi.A03, ohi.A04, (Function0) this.A00, (Function0) this.A01, (Function0) this.A02, ohi.A06, 0, ohi.A07, this.A05);
                } else {
                    r10.Fug();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r10 = (0T5) obj;
                int iA01 = 001.A00(obj2);
                if (Dhg.A1Q(r10, iA01, ANS.A1Q(iA01 & 3, 2))) {
                    YhE yhEA01 = Ewb.A01(YhE.A00);
                    boolean z2 = this.A05;
                    if (z2) {
                        r10.Fwa(1597613696);
                        Object obj4 = this.A03;
                        boolean zAVw = r10.AVw(obj4);
                        r2 = (0TC) r10;
                        objA0K = 0TC.A0K(r2);
                        if (zAVw || objA0K == 0T4.A00) {
                            objA0K = Fdz.A01(r2, obj4, 21);
                        }
                    } else {
                        r10.Fwa(1597663978);
                        r2 = (0TC) r10;
                        objA0K = 0TC.A0K(r2);
                        if (objA0K == 0T4.A00) {
                            objA0K = Fdy.A02(r2, 157);
                        }
                    }
                    0TC.A14(r2, false);
                    long j = Dhj.A0W(r2).A0T;
                    Integer num = 0Rv.A00;
                    EnX enX = new EnX();
                    enX.A00 = num;
                    enX.A01 = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    EKg eKg = (EKg) this.A04;
                    ETx.A00(enX, r10, yhEA01, eKg, (Function0) objA0K, XYn.A00(r10, new Fmf(4, eKg, this.A01, this.A03, this.A02, this.A00, z2), -127745818), 12583296, 96, j, false, false);
                } else {
                    r10.Fug();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r10 = (0T5) obj;
                int iA02 = 001.A00(obj2);
                if (Dhg.A1Q(r10, iA02, Dhj.A1D(iA02))) {
                    Eap eap = (Eap) this.A03;
                    String str = eap.A03;
                    if (QJX.A19(str)) {
                        str = eap.A05;
                    }
                    boolean z3 = this.A05;
                    if (!z3) {
                        z = eap.A00 != EGi.A02;
                    }
                    E82 e82 = (E82) this.A00;
                    XgE xgEA0K = Dhg.A0K(e82.A0d);
                    EGi eGi = eap.A00;
                    Function3 function3A00 = null;
                    if (eGi != EGi.A02) {
                        xgEA0K = null;
                    }
                    EGi eGi2 = EGi.A03;
                    if (eGi == eGi2) {
                        r10.Fwa(157294605);
                    } else {
                        r10.Fwa(157341664);
                        function3A00 = XYn.A00(r10, new Fli(2, eap, this.A04, e82, z3), 883577560);
                    }
                    0TC.A14((0TC) r10, false);
                    Eym.A01(r10, (YhE) this.A01, xgEA0K, (XgE) null, str, (String) null, (Function0) this.A02, (Function0) null, XYn.A00(r10, Fmj.A00(eap, 61), 847072758), function3A00, 3072, 0, 2372, z, false, 001.A1W(eap.A00, eGi2));
                } else {
                    r10.Fug();
                }
                return Unit.INSTANCE;
            default:
                8em r11 = (8em) obj;
                MC7 mc7 = (MC7) obj2;
                boolean zA1U = 18m.A1U(r11, mc7);
                switch (mc7.ordinal()) {
                    case 0:
                        C3523LuS c3523LuS = (C3523LuS) this.A04;
                        long j2 = C3523LuS.A05;
                        InterfaceC6707NSb interfaceC6707NSb = c3523LuS.A00;
                        String strA0I = 2ZT.A0I(r11, 2132029217);
                        csz.A0q(interfaceC6707NSb, zA1U ? 1 : 0);
                        C3916M4g c3916M4g = C3916M4g.A00;
                        String strDA0 = 1B2.A06().DA0(1225825353231696189L, strA0I);
                        csz.A0a(strDA0);
                        return new C3489Ltt(null, null, null, 1QN.A01, null, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, strDA0, null, null, null, null, null, zA1U ? 1 : 0, zA1U ? 1 : 0, zA1U ? 1 : 0, zA1U, zA1U, zA1U, zA1U);
                    case TonePalette.NEUTRAL /* 1 */:
                        long j3 = C3298Lqo.A03;
                        C3523LuS c3523LuS2 = (C3523LuS) this.A04;
                        long j4 = C3523LuS.A05;
                        InterfaceC6707NSb interfaceC6707NSb2 = c3523LuS2.A00;
                        DeterministicThreadAIViewModel deterministicThreadAIViewModel = c3523LuS2.A01;
                        fum fumVar2 = (fum) this.A00;
                        csz.A0q(interfaceC6707NSb2, zA1U ? 1 : 0);
                        csz.A0o(deterministicThreadAIViewModel);
                        C3298Lqo c3298Lqo = new C3298Lqo();
                        c3298Lqo.A00 = interfaceC6707NSb2;
                        c3298Lqo.A01 = deterministicThreadAIViewModel;
                        c3298Lqo.A02 = fumVar2;
                        obj3 = c3298Lqo;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return obj3;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        long j5 = C3595Lvc.A08;
                        C3523LuS c3523LuS3 = (C3523LuS) this.A04;
                        long j6 = C3523LuS.A05;
                        InterfaceC6707NSb interfaceC6707NSb3 = c3523LuS3.A00;
                        DeterministicThreadAIViewModel deterministicThreadAIViewModel2 = c3523LuS3.A01;
                        String str2 = deterministicThreadAIViewModel2.A07;
                        Fuk fuk = deterministicThreadAIViewModel2.A0E;
                        boolean z4 = this.A05;
                        function1 = (Function1) this.A01;
                        function0 = (Function0) this.A02;
                        fumVar = (fum) this.A00;
                        18n.A1B(interfaceC6707NSb3, deterministicThreadAIViewModel2, str2, fuk);
                        csz.A0i(function1);
                        csz.A0j(function0);
                        c3595Lvc = new C3595Lvc();
                        c3595Lvc.A00 = interfaceC6707NSb3;
                        c3595Lvc.A01 = deterministicThreadAIViewModel2;
                        c3595Lvc.A02 = str2;
                        c3595Lvc.A06 = fuk;
                        c3595Lvc.A07 = z4;
                        c3595Lvc.A04 = function1;
                        c3595Lvc.A03 = function0;
                        c3595Lvc.A05 = fumVar;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c3595Lvc;
                    case 3:
                        long j7 = C3516LuL.A04;
                        C3523LuS c3523LuS4 = (C3523LuS) this.A04;
                        long j8 = C3523LuS.A05;
                        InterfaceC6707NSb interfaceC6707NSb4 = c3523LuS4.A00;
                        DeterministicThreadAIViewModel deterministicThreadAIViewModel3 = c3523LuS4.A01;
                        Function1 function2 = (Function1) this.A01;
                        fum fumVar3 = (fum) this.A00;
                        csz.A0q(interfaceC6707NSb4, zA1U ? 1 : 0);
                        csz.A0o(deterministicThreadAIViewModel3);
                        csz.A0f(function2);
                        C3516LuL c3516LuL = new C3516LuL();
                        c3516LuL.A00 = interfaceC6707NSb4;
                        c3516LuL.A01 = deterministicThreadAIViewModel3;
                        c3516LuL.A02 = function2;
                        c3516LuL.A03 = fumVar3;
                        obj3 = c3516LuL;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return obj3;
                    case 4:
                        return null;
                    case 5:
                        long j9 = C3595Lvc.A08;
                        C3523LuS c3523LuS5 = (C3523LuS) this.A04;
                        long j10 = C3523LuS.A05;
                        InterfaceC6707NSb interfaceC6707NSb5 = c3523LuS5.A00;
                        DeterministicThreadAIViewModel deterministicThreadAIViewModel4 = c3523LuS5.A01;
                        String strA0I2 = 2ZT.A0I(r11, 2132029228);
                        csz.A0q(interfaceC6707NSb5, zA1U ? 1 : 0);
                        C3916M4g c3916M4g2 = C3916M4g.A00;
                        String strDA1 = 1B2.A06().DA0(1225825353231499579L, strA0I2);
                        csz.A0a(strDA1);
                        Fuk fuk2 = c3523LuS5.A01.A0H;
                        function1 = (Function1) this.A01;
                        function0 = (Function0) this.A03;
                        fumVar = (fum) this.A00;
                        18n.A1B(interfaceC6707NSb5, deterministicThreadAIViewModel4, strDA1, fuk2);
                        csz.A0i(function1);
                        csz.A0j(function0);
                        c3595Lvc = new C3595Lvc();
                        c3595Lvc.A00 = interfaceC6707NSb5;
                        c3595Lvc.A01 = deterministicThreadAIViewModel4;
                        c3595Lvc.A02 = strDA1;
                        c3595Lvc.A06 = fuk2;
                        c3595Lvc.A07 = zA1U;
                        c3595Lvc.A04 = function1;
                        c3595Lvc.A03 = function0;
                        c3595Lvc.A05 = fumVar;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c3595Lvc;
                    default:
                        throw 18k.A1A();
                }
        }
    }
}
