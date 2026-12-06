package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOO extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOO(Object obj, Object obj2, int i, boolean z, boolean z2) {
        super(1);
        this.$t = i;
        this.A02 = z;
        this.A01 = obj2;
        this.A03 = z2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:55:0x02cd  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0S4, 0Up {
        65P r4;
        1PS r3;
        int i;
        C3410Lsc c3410LscA03;
        WebView webView;
        switch (this.$t) {
            case 0:
                C5115MhF c5115MhF = (C5115MhF) obj;
                csz.A0q(c5115MhF, 0);
                C5115MhF.A00(c5115MhF);
                if (this.A02) {
                    c5115MhF.A03().A0N(true);
                    c5115MhF.A03().A0O(this.A03);
                }
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA03 = c5115MhF.A03();
                LHS lhs = (LHS) this.A01;
                accessibilityNodeInfoCompatA03.A0H(lhs.A02.A01);
                int i2 = lhs.A01;
                if (i2 > 1) {
                    c5115MhF.A03().A02.setHintText(2ZT.A0K((2Gk) this.A00, 18n.A1Z(lhs.A00 + 1, i2), 2132023750));
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                ViewGroup viewGroup = (ViewGroup) obj;
                csz.A0n(viewGroup);
                if (this.A02) {
                    viewGroup = (ViewGroup) viewGroup.findViewWithTag("HatchWebView");
                }
                if ((viewGroup instanceof WebView) && (webView = (WebView) viewGroup) != null) {
                    try {
                        ANR.A1M(this.A00, webView);
                    } finally {
                        ((EnK) this.A01).A00(webView);
                        if (this.A03) {
                            Ew6.A00(webView);
                        }
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                65P r0 = (65P) obj;
                2JS r35 = Fv3.A0r(r0, 0);
                2JR r36 = 2JR.A07;
                boolean z = this.A03;
                Object obj2 = this.A00;
                boolean z2 = this.A02;
                C3593Lva c3593Lva = (C3593Lva) this.A01;
                20X r8 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                if (z) {
                    2JR r19 = 2JR.A06;
                    1Rt r13 = 2H1.A0x(2QL.A01(2H1.A02(r8)), (1S9) null, (1S9) null, (1S9) null, Fv5.A0m(), 1S9.A06(2J6.A0M()), (1S9) null, (1S9) null);
                    ArrayList arrayListA0z2 = 001.A0z();
                    Fv4.A0v(AbstractC5346Mmq.A0D(r0, 7HS.A11, MGY.A2b), 20Y.A0T(Fv7.A0V(r8), C6613NOk.A04(c3593Lva, 115)), arrayListA0z2);
                    arrayListA0z.add(new 2JV(r13, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r19, (5tT) null, (String) null, arrayListA0z2, false));
                    arrayListA0z.add(new 2IP(Fv5.A0U(r8, 74), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                }
                if (obj2 != null) {
                    arrayListA0z.add(obj2);
                }
                long jA0M = 2J6.A0M();
                1Rt r15 = 2H1.A0G(r8, 1S9.A06(jA0M));
                String strA0I = 2ZT.A0I(r0, z ? 2132026278 : 2132028329);
                MGY mgy = MGY.A2d;
                MGV mgv = MGV.A0b;
                long jA08 = 2J6.A08();
                C4035M9g c4035M9gA00 = C4035M9g.A00(jA08);
                1QN r16 = z2 ? 1QN.A07 : 1QN.A01;
                1RT r18 = 1RT.A03;
                arrayListA0z.add(new C3489Ltt(null, null, r15, r16, null, r18, mgy, mgv, c4035M9gA00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                if (c3593Lva.A03) {
                    if (z) {
                        arrayListA0z.add(C3593Lva.A04(r0, 7HS.A2E, 2ZT.A0I(r0, 2132026281)));
                        arrayListA0z.add(C3593Lva.A04(r0, 7HS.A25, 2ZT.A0I(r0, 2132026279)));
                        arrayListA0z.add(C3593Lva.A04(r0, 7HS.A0U, 2ZT.A0I(r0, 2132026280)));
                    } else {
                        1Rt r17 = Fv6.A0P(r8, jA0M);
                        String strA0I2 = 2ZT.A0I(r0, 2132028336);
                        arrayListA0z.add(new C3489Ltt(null, null, r17, z2 ? 1QN.A07 : 1QN.A01, null, r18, mgy, MGV.A0l, C4035M9g.A00(jA08), strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                        1Rt r110 = 20Y.A0S(2Jv.A06(Fv3.A0U(2Jv.A0B(20Y.A0f(2Jv.A02(Fv6.A0P(r8, jA0M)), true), true)), 2ZT.A0I(r0, 2132028365)), "memu-consent-disclaimer");
                        String strA0I3 = 2ZT.A0I(r0, 2132028338);
                        Context contextA05 = Fv3.A05(r0);
                        7HQ r5 = c3593Lva.A01;
                        CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate(strA0I3, AbstractC5254Mkg.A00(r0, new NOU(contextA05, c3593Lva, C6613NOk.A04(r0, 116), 2ZT.A0I(r0, 2132028317), r5.A01, 2)), AbstractC5254Mkg.A00(r0, new NOU(contextA05, c3593Lva, C6613NOk.A04(r0, 117), 2ZT.A0I(r0, 2132028319), r5.A04, 2)), AbstractC5254Mkg.A00(r0, new NOU(contextA05, c3593Lva, C6613NOk.A04(r0, 118), 2ZT.A0I(r0, 2132028384), r5.A09, 2)));
                        csz.A0a(charSequenceExpandTemplate);
                        arrayListA0z.add(new C3489Ltt(null, null, r110, 1QN.A01, null, r18, MGY.A2p, MGV.A0y, GqK.A00, charSequenceExpandTemplate, null, null, Integer.valueOf(AbstractC5346Mmq.A06(r0, MGY.A3V, null)), null, null, 0, 0, 0, false, false, false, false));
                    }
                } else if (z) {
                    arrayListA0z.add(C3593Lva.A04(r0, 7HS.A2E, 2ZT.A0I(r0, 2132026281)));
                    arrayListA0z.add(C3593Lva.A04(r0, 7HS.A25, 2ZT.A0I(r0, 2132026279)));
                    arrayListA0z.add(C3593Lva.A04(r0, 7HS.A0U, 2ZT.A0I(r0, 2132026280)));
                } else {
                    arrayListA0z.add(C3593Lva.A03(r0, 7HS.A2E, 2ZT.A0I(r0, 2132028331), 2ZT.A0I(r0, 2132028330), "memu-consent-create-row", "memu-consent-create-icon", "memu-consent-create-text"));
                    if (!z2) {
                        arrayListA0z.add(C3593Lva.A03(r0, 7HS.A25, 2ZT.A0I(r0, 2132028335), 2ZT.A0I(r0, 2132028334), "memu-consent-suggested-row", "memu-consent-suggested-icon", "memu-consent-suggested-text"));
                    }
                    arrayListA0z.add(C3593Lva.A03(r0, 7HS.A0U, 2ZT.A0I(r0, 2132028333), 2ZT.A0I(r0, 2132028332), "memu-consent-quality-row", "memu-consent-quality-icon", "memu-consent-quality-text"));
                    1Rt r111 = 20Y.A0S(2Jv.A06(Fv3.A0U(2Jv.A0B(20Y.A0f(2Jv.A02(Fv6.A0P(r8, jA0M)), true), true)), 2ZT.A0I(r0, 2132028365)), "memu-consent-disclaimer");
                    String strA0I4 = 2ZT.A0I(r0, 2132028338);
                    Context contextA06 = Fv3.A05(r0);
                    7HQ r6 = c3593Lva.A01;
                    CharSequence charSequenceExpandTemplate2 = TextUtils.expandTemplate(strA0I4, AbstractC5254Mkg.A00(r0, new NOU(contextA06, c3593Lva, C6613NOk.A04(r0, 116), 2ZT.A0I(r0, 2132028317), r6.A01, 2)), AbstractC5254Mkg.A00(r0, new NOU(contextA06, c3593Lva, C6613NOk.A04(r0, 117), 2ZT.A0I(r0, 2132028319), r6.A04, 2)), AbstractC5254Mkg.A00(r0, new NOU(contextA06, c3593Lva, C6613NOk.A04(r0, 118), 2ZT.A0I(r0, 2132028384), r6.A09, 2)));
                    csz.A0a(charSequenceExpandTemplate2);
                    arrayListA0z.add(new C3489Ltt(null, null, r111, 1QN.A01, null, r18, MGY.A2p, MGV.A0y, GqK.A00, charSequenceExpandTemplate2, null, null, Integer.valueOf(AbstractC5346Mmq.A06(r0, MGY.A3V, null)), null, null, 0, 0, 0, false, false, false, false));
                }
                return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, r35, r36, (5tT) null, (String) null, arrayListA0z, false);
            case 3:
                2J3 r1 = (2J3) obj;
                csz.A0q(r1, 0);
                boolean z3 = this.A02;
                if (z3) {
                    long j = C3595Lvc.A08;
                    Fv4.A1E(new C3432Lsy(null, 1S9.A06(AbstractC4598MVx.A00), null, 1S9.A06(C3595Lvc.A09), null, Float.valueOf(100.0f), null, 0Rv.A00, 0), r1, (String) null, r1.A01);
                }
                List<MJ1> list = (List) this.A00;
                if (list != null) {
                    C3595Lvc c3595Lvc = (C3595Lvc) this.A01;
                    boolean z4 = this.A03;
                    1Rt r14 = Fv3.A0T();
                    if (z3) {
                        r14 = AbstractC5346Mmq.A0H(r1, r14, MGY.A1C, null);
                    }
                    long j2 = C3595Lvc.A08;
                    ArrayList arrayListA0z3 = 001.A0z();
                    int i3 = 0;
                    for (MJ1 mj1 : list) {
                        int i4 = i3 + 1;
                        if (mj1 instanceof M73) {
                            DeterministicThreadAIViewModel deterministicThreadAIViewModel = c3595Lvc.A01;
                            M7C m7c = ((M73) mj1).A00;
                            Function1 function1 = c3595Lvc.A04;
                            Function0 function0 = i3 == 0 ? c3595Lvc.A03 : null;
                            long j3 = C3410Lsc.A07;
                            4HX.A0z(0, 1, deterministicThreadAIViewModel, m7c, function1);
                            c3410LscA03 = new C3410Lsc();
                            c3410LscA03.A01 = deterministicThreadAIViewModel;
                            c3410LscA03.A02 = m7c;
                            c3410LscA03.A06 = z4;
                            c3410LscA03.A04 = function1;
                            c3410LscA03.A05 = true;
                            c3410LscA03.A00 = 2;
                            c3410LscA03.A03 = function0;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            if (mj1 instanceof M74) {
                                c3410LscA03 = C3595Lvc.A03(r1, C3595Lvc.A08);
                            } else if (!(mj1 instanceof M75)) {
                                throw 18k.A1A();
                            }
                            i3 = i4;
                        }
                        arrayListA0z3.add(c3410LscA03);
                        i3 = i4;
                    }
                    Fv4.A1E(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), r1, (String) null, r1.A01);
                }
                return Unit.INSTANCE;
            case 4:
                C5157Mhw c5157Mhw = (C5157Mhw) obj;
                csz.A0n(c5157Mhw);
                String str = c5157Mhw.A05;
                if (C3509LuD.A03(c5157Mhw, this.A02, this.A03) && str.length() != 0) {
                    AoM aoMA00 = AoL.A00(C3509LuD.A03);
                    AbstractC4953MeN.A01(aoMA00, 4HW.A15(AbstractC4538MTp.A00(c5157Mhw.A02)));
                    aoMA00.A03();
                    NOJ.A00((2Vu) this.A00, str, 20);
                    AbstractC4578MVd.A00.add(str);
                    Function1 function2 = ((C3509LuD) this.A01).A02;
                    if (function2 != null) {
                        function2.invoke(c5157Mhw);
                    }
                }
                return Unit.INSTANCE;
            case 5:
                if (this.A02) {
                    C3592LvZ c3592LvZ = (C3592LvZ) this.A01;
                    long j4 = C3592LvZ.A06;
                    c3592LvZ.A00.A00(this.A03);
                }
                r4 = (65P) this.A00;
                r3 = r4.BMg();
                C3592LvZ c3592LvZ2 = (C3592LvZ) this.A01;
                long j5 = C3592LvZ.A06;
                i = 2132029947;
                if (c3592LvZ2.A03) {
                    i = 2132029948;
                }
                C3592LvZ.A04(r3, 2ZT.A0I(r4, i));
                return Unit.INSTANCE;
            case 6:
                if (this.A02) {
                    C3592LvZ c3592LvZ3 = (C3592LvZ) this.A01;
                    long j6 = C3592LvZ.A06;
                    c3592LvZ3.A00.A01(this.A03);
                }
                r4 = (65P) this.A00;
                r3 = r4.BMg();
                i = 2132029911;
                if (this.A03) {
                    i = 2132029912;
                }
                C3592LvZ.A04(r3, 2ZT.A0I(r4, i));
                return Unit.INSTANCE;
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOO(LHS lhs, 2Gk r3, int i) {
        super(1);
        this.$t = i;
        this.A02 = false;
        this.A03 = false;
        this.A01 = lhs;
        this.A00 = r3;
    }
}
