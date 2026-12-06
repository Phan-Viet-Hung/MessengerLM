package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPL extends Vuw implements fum {
    public final /* synthetic */ Function0 $accountRowOnClick;
    public final /* synthetic */ C5090Mgp $actionHelper;
    public final /* synthetic */ Drawable $appIcon;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C5283MlA $eventLogger;
    public final /* synthetic */ S8C $firstDrawReporter;
    public final /* synthetic */ 2Vu $hasLoginStarted;
    public final /* synthetic */ boolean $isSingleProfile;
    public final /* synthetic */ 2Vu $isUserInputEnabled;
    public final /* synthetic */ boolean $layeredDesign;
    public final /* synthetic */ String $offlineExperimentGroup;
    public final /* synthetic */ Function0 $onLoginFailure;
    public final /* synthetic */ Function0 $onLoginFinished;
    public final /* synthetic */ Function0 $onLoginStarted;
    public final /* synthetic */ AbstractC4252MIb $sectionContentStyle;
    public final /* synthetic */ List $userAccounts;
    public final /* synthetic */ C2631Lg2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPL(Context context, Drawable drawable, 2Vu r4, 2Vu r5, S8C s8c, AbstractC4252MIb abstractC4252MIb, C2631Lg2 c2631Lg2, C5283MlA c5283MlA, C5090Mgp c5090Mgp, String str, List list, Function0 function0, Function0 function1, Function0 function2, Function0 function3, boolean z, boolean z2) {
        super(2);
        this.this$0 = c2631Lg2;
        this.$userAccounts = list;
        this.$layeredDesign = z;
        this.$eventLogger = c5283MlA;
        this.$actionHelper = c5090Mgp;
        this.$context = context;
        this.$offlineExperimentGroup = str;
        this.$firstDrawReporter = s8c;
        this.$isUserInputEnabled = r4;
        this.$isSingleProfile = z2;
        this.$onLoginStarted = function0;
        this.$onLoginFinished = function1;
        this.$hasLoginStarted = r5;
        this.$appIcon = drawable;
        this.$sectionContentStyle = abstractC4252MIb;
        this.$accountRowOnClick = function2;
        this.$onLoginFailure = function3;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:44:0x0403  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        1Rt r9;
        2Gk r0 = (2Gk) obj;
        long j = ((2Zc) obj2).A00;
        csz.A0q(r0, 0);
        r0.A08(721860391);
        try {
            AbstractC4337MLi abstractC4337MLi = (AbstractC4337MLi) 2Gp.A00(r0, new Hhw(1, j, r0, this.$userAccounts, this.$layeredDesign), new Object[0]);
            r0.A07();
            int size = this.$userAccounts.size();
            20X r4 = 1Rt.A02;
            1Rt r10 = 20Y.A0S(r4, "aymh_secondary_btn");
            if (size != 1) {
                csz.A0t(abstractC4337MLi, "null cannot be cast to non-null type com.meta.foa.fallbacklogin.AymhMultipleProfileLayoutSpecs");
                C3894M3d c3894M3d = (C3894M3d) abstractC4337MLi;
                if (size > c3894M3d.A01) {
                    r9 = 2H1.A0C(AbstractC1602L6v.A0d(r10, 1S9.A06(c3894M3d.A04), c3894M3d.A02), c3894M3d.A03);
                } else {
                    r9 = 2H1.A0S(r10, Fv5.A0l());
                    if (size > 1) {
                        csz.A0t(abstractC4337MLi, "null cannot be cast to non-null type com.meta.foa.fallbacklogin.AymhMultipleProfileLayoutSpecs");
                        r9 = 2H1.A0k(r9, Fv7.A0w(((C3894M3d) abstractC4337MLi).A00 * (-1.0f)), Fv5.A0n());
                    }
                }
            } else {
                r9 = 2H1.A0S(r10, Fv5.A0l());
                if (size > 1) {
                    csz.A0t(abstractC4337MLi, "null cannot be cast to non-null type com.meta.foa.fallbacklogin.AymhMultipleProfileLayoutSpecs");
                    r9 = 2H1.A0k(r9, Fv7.A0w(((C3894M3d) abstractC4337MLi).A00 * (-1.0f)), Fv5.A0n());
                }
            }
            2JS r67 = 2JS.A0C;
            2JR r61 = 2JR.A03;
            C5283MlA c5283MlA = this.$eventLogger;
            C5090Mgp c5090Mgp = this.$actionHelper;
            Context context = this.$context;
            boolean z = this.$layeredDesign;
            String str = this.$offlineExperimentGroup;
            ArrayList arrayListA0z = 001.A0z();
            String strA0I = 2ZT.A0I(r0, 2132040116);
            Integer num = abstractC4337MLi.A07;
            Integer num2 = 0Rv.A00;
            Integer num3 = num2;
            if (num == num3) {
                num3 = 0Rv.A01;
            }
            Vbj vbj = new Vbj(context, c5283MlA, c5090Mgp, str, 2, z);
            C5198Mja c5198Mja = C5198Mja.A00;
            C3015LmF c3015LmF = new C3015LmF();
            c3015LmF.A01 = strA0I;
            c3015LmF.A03 = num3;
            c3015LmF.A02 = num2;
            c3015LmF.A04 = vbj;
            c3015LmF.A00 = c5198Mja;
            c3015LmF.A05 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3015LmF);
            2IP r22 = new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, r67, r61, (5tT) null, (String) null, arrayListA0z, false);
            Float fA0d = 7Bs.A0d();
            1Rt r83 = 2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null);
            S8C s8c = this.$firstDrawReporter;
            C5090Mgp c5090Mgp2 = this.$actionHelper;
            Context context2 = this.$context;
            List<C4413MOo> list = this.$userAccounts;
            C2631Lg2 c2631Lg2 = this.this$0;
            2Vu r5 = this.$isUserInputEnabled;
            boolean z2 = this.$isSingleProfile;
            String str2 = this.$offlineExperimentGroup;
            boolean z3 = this.$layeredDesign;
            Function0 function0 = this.$onLoginStarted;
            Function0 function1 = this.$onLoginFinished;
            2Vu r6 = this.$hasLoginStarted;
            Drawable drawable = this.$appIcon;
            AbstractC4252MIb abstractC4252MIb = this.$sectionContentStyle;
            Function0 function2 = this.$accountRowOnClick;
            Function0 function3 = this.$onLoginFailure;
            ArrayList arrayListA0z2 = 001.A0z();
            ArrayList arrayListA0z3 = 001.A0z();
            adx adxVar = adx.A0U;
            EnumC4249MHy enumC4249MHy = EnumC4249MHy.FILLED;
            String strA0I2 = 2ZT.A0I(r0, 2132037635);
            L7M l7mA00 = L7M.A00(c5090Mgp2, c2631Lg2, list, context2, 34);
            C6028Mzc c6028Mzc = new C6028Mzc();
            c6028Mzc.A00 = adxVar;
            c6028Mzc.A01 = enumC4249MHy;
            c6028Mzc.A02 = num2;
            c6028Mzc.A05 = true;
            c6028Mzc.A03 = strA0I2;
            c6028Mzc.A04 = l7mA00;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(new C3317Lr7(null, num2, Collections.singletonList(c6028Mzc), null));
            arrayListA0z2.add(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            2JR r68 = 2JR.A06;
            1S9 r8 = 1S9.A06(abstractC4337MLi.A04);
            long jA03 = abstractC4337MLi.A03;
            long jA07 = ANS.A07();
            if (jA03 == jA07) {
                jA03 = Fv3.A03(AbstractC5250Mkc.A00(MGQ.A0B, abstractC4337MLi.A05));
            }
            1Rt r11 = 2QL.A0Q(2H1.A0l(r4, r8, 1S9.A06(jA03)), (1S9) null, fA0d, (Float) null, (Float) null);
            csz.A0f(s8c);
            1Rt r73 = 3FT.A00(r11, s8c, Unit.INSTANCE);
            ArrayList arrayListA0z4 = 001.A0z();
            1Rt r63 = 2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null);
            ArrayList arrayListA0z5 = 001.A0z();
            if (!z3) {
                1Rt r26 = 2H1.A03(AbstractC1602L6v.A0d(r4, 1S9.A06(abstractC4337MLi.A02), abstractC4337MLi.A00), 20.0f);
                2JS r30 = 2JS.A04;
                ArrayList arrayListA0z6 = 001.A0z();
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
                long j2 = abstractC4337MLi.A01;
                z3 = false;
                AbstractC1601L6u.A1E(drawable, scaleType, 2H1.A0C(2H1.A09(r4, j2), j2), arrayListA0z6);
                arrayListA0z5.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, r30, r61, (5tT) null, (String) null, arrayListA0z6, false));
            }
            if (z2) {
                M3e m3e = (M3e) abstractC4337MLi;
                C4413MOo c4413MOo = (C4413MOo) list.get(0);
                7Bs.A17(0, c4413MOo, function0, function1);
                C2873Ljx c2873Ljx = new C2873Ljx();
                c2873Ljx.A01 = c4413MOo;
                c2873Ljx.A00 = m3e;
                c2873Ljx.A03 = function0;
                c2873Ljx.A02 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z5.add(c2873Ljx);
                boolean zA1X = 4HX.A1X(r5);
                boolean zA1X2 = 4HX.A1X(r6);
                C3017LmH c3017LmH = new C3017LmH();
                c3017LmH.A01 = c4413MOo;
                c3017LmH.A00 = m3e;
                c3017LmH.A05 = zA1X;
                c3017LmH.A04 = zA1X2;
                c3017LmH.A03 = function0;
                c3017LmH.A02 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z5.add(c3017LmH);
                arrayListA0z5.add(r22);
            } else {
                C3894M3d c3894M3d2 = (C3894M3d) abstractC4337MLi;
                1Rt r31 = 20Y.A0S(2QL.A0Q(2H1.A0H(r4, Fv7.A0w(c3894M3d2.A00)), (1S9) null, fA0d, (Float) null, (Float) null), "aymh_account_list");
                8ej r27 = 8ei.A00(r0, (1S9) null, Fv6.A0u(-12), (1S9) null, (1S9) null);
                6C6 r28 = 8et.A0U;
                1PS r12 = r0.A0D;
                04s r1 = r12.A03.A01;
                XTE xte = r1.A06;
                boolean z4 = r1.A0O;
                boolean z5 = r1.A0g;
                8ek r13 = Fv3.A0b(r12);
                for (C4413MOo c4413MOo2 : list) {
                    if (z3) {
                        String str3 = c4413MOo2.A02;
                        1Rt r33 = 2H1.A0m(r4, Fv5.A0m(), Fv5.A0t());
                        ArrayList arrayListA0z7 = 001.A0z();
                        Integer num4 = c3894M3d2.A05;
                        18m.A1C(num4, function2, function3);
                        C3318Lr8 c3318Lr8 = new C3318Lr8();
                        c3318Lr8.A00 = c4413MOo2;
                        c3318Lr8.A01 = num4;
                        c3318Lr8.A02 = function2;
                        c3318Lr8.A03 = function3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z7.add(c3318Lr8);
                        8ek.A02(new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false), r13, str3);
                    } else {
                        AbstractC5188MiY.A02(r13, abstractC4252MIb, L8U.A00(function2, c3894M3d2, c4413MOo2, function3, 42));
                    }
                }
                if (list.size() <= c3894M3d2.A01) {
                    8ek.A00(r22, r13);
                }
                arrayListA0z5.add(new 8er(r28, r27, (5yA) null, (9S6) null, (2Cj) null, r31, (2rI) null, (5pK) null, 9Pv.A09(r12, xte, AbstractC1601L6u.A03(r12, 1, jA07), z4, z5), r13.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            }
            arrayListA0z4.add(new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, r67, r68, (5tT) null, (String) null, arrayListA0z5, false));
            if (list.size() > 1 && list.size() > ((C3894M3d) abstractC4337MLi).A01) {
                arrayListA0z4.add(r22);
            }
            boolean zA1X3 = 4HX.A1X(r5);
            String str4 = z2 ? "SINGLE_PROFILE_AYMH_SCREEN" : "MULTI_PROFILE_AYMH_SCREEN";
            C4647MXv c4647MXv = abstractC4337MLi.A06;
            C2956LlI c2956LlI = new C2956LlI();
            c2956LlI.A04 = zA1X3;
            c2956LlI.A01 = str4;
            c2956LlI.A00 = c4647MXv;
            c2956LlI.A03 = true;
            c2956LlI.A02 = str2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z4.add(c2956LlI);
            Integer num5 = 0Rv.A01;
            2JS r60 = 2JS.A04;
            1Rt r55 = 2H1.A0W(r4, Fv5.A0l());
            ArrayList arrayListA0z8 = 001.A0z();
            C2791Lid c2791Lid = new C2791Lid();
            c2791Lid.A00 = num5;
            c2791Lid.A01 = num2;
            c2791Lid.A02 = true;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z8.add(c2791Lid);
            arrayListA0z4.add(new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r60, r61, (5tT) null, (String) null, arrayListA0z8, false));
            arrayListA0z2.add(new 2IP(r73, (1S9) null, (1S9) null, (2JS) null, r67, r68, (5tT) null, (String) null, arrayListA0z4, false));
            return new 2IP(r83, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r0.A07();
            throw th;
        }
    }
}
