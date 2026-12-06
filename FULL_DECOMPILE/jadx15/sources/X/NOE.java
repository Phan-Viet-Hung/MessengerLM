package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOE extends Vuw implements Function1 {
    public final /* synthetic */ String $cvvInputText;
    public final /* synthetic */ int $expectedPanLength;
    public final /* synthetic */ boolean $hasEnteredCompletePan;
    public final /* synthetic */ boolean $hasEnteredIncorrectCvv;
    public final /* synthetic */ boolean $hasEnteredIncorrectPan;
    public final /* synthetic */ boolean $hasEnteredValidCvv;
    public final /* synthetic */ boolean $isCvvSaveToggleChecked;
    public final /* synthetic */ boolean $isLoading;
    public final /* synthetic */ boolean $isMetaBrandingEnabled;
    public final /* synthetic */ boolean $isSelectedCardUnbound;
    public final /* synthetic */ 2Vu $isShowingPaymentEntryDropdown;
    public final /* synthetic */ int $maxInputLength;
    public final /* synthetic */ dwD $onUsageAcceptAction;
    public final /* synthetic */ String $panInputText;
    public final /* synthetic */ int $selectedPaymentEntryIndex;
    public final /* synthetic */ Function1 $setCvvInputText;
    public final /* synthetic */ Function1 $setIsShowingPaymentEntryDropdown;
    public final /* synthetic */ Function1 $setPanInputText;
    public final /* synthetic */ Function1 $setSelectedPaymentEntryIndex;
    public final /* synthetic */ boolean $shouldShowInPlaceAddNew;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ Function0 $toggleSaveCvvCheck;
    public final /* synthetic */ C3186Lp0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOE(dwD dwd, C3186Lp0 c3186Lp0, 2Gk r4, 2Vu r5, String str, String str2, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        super(1);
        this.this$0 = c3186Lp0;
        this.$selectedPaymentEntryIndex = i;
        this.$setSelectedPaymentEntryIndex = function1;
        this.$isShowingPaymentEntryDropdown = r5;
        this.$setIsShowingPaymentEntryDropdown = function2;
        this.$isMetaBrandingEnabled = z;
        this.$onUsageAcceptAction = dwd;
        this.$isSelectedCardUnbound = z2;
        this.$this_render = r4;
        this.$hasEnteredCompletePan = z3;
        this.$hasEnteredIncorrectPan = z4;
        this.$isLoading = z5;
        this.$panInputText = str;
        this.$expectedPanLength = i2;
        this.$setPanInputText = function3;
        this.$cvvInputText = str2;
        this.$maxInputLength = i3;
        this.$setCvvInputText = function4;
        this.$hasEnteredIncorrectCvv = z6;
        this.$isCvvSaveToggleChecked = z7;
        this.$toggleSaveCvvCheck = function0;
        this.$shouldShowInPlaceAddNew = z8;
        this.$hasEnteredValidCvv = z9;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0060  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        boolean z;
        1Rz r1 = (1Rz) obj;
        csz.A0q(r1, 0);
        C3186Lp0 c3186Lp0 = this.this$0;
        r1.A00(new C3411Lsd(c3186Lp0.A08, c3186Lp0.A0B, this.$setSelectedPaymentEntryIndex, this.$setIsShowingPaymentEntryDropdown, this.$selectedPaymentEntryIndex, 4HX.A1X(this.$isShowingPaymentEntryDropdown), false, this.$isMetaBrandingEnabled));
        if (this.$onUsageAcceptAction != dwD.A04) {
            if (this.$isSelectedCardUnbound) {
                emx emxVar = this.this$0.A08;
                String strA0I = 2ZT.A0I(this.$this_render, 2132017325);
                String strA0I2 = 2ZT.A0I(this.$this_render, 2132017394);
                if (this.$hasEnteredCompletePan) {
                    z = this.$hasEnteredIncorrectPan;
                }
                1Pz r6 = this.this$0.A0A;
                boolean z2 = !this.$isLoading;
                r1.A00(new C3486Ltq(new iU9(), new iUA(), emxVar, r6, null, null, strA0I, this.$panInputText, strA0I2, null, C6566NMo.A07(50), this.$setPanInputText, null, this.$expectedPanLength, 4, z, true, z2));
            }
            C3186Lp0 c3186Lp1 = this.this$0;
            if (!c3186Lp1.A0I || this.$isSelectedCardUnbound) {
                emx emxVar2 = c3186Lp1.A08;
                String strA0I3 = 2ZT.A0I(this.$this_render, 2132017313);
                String str = this.$cvvInputText;
                int i2 = this.$maxInputLength;
                String strA0I4 = 2ZT.A0I(this.$this_render, 2132017367);
                Function1 function1 = this.$setCvvInputText;
                boolean z3 = this.$hasEnteredIncorrectCvv;
                C3186Lp0 c3186Lp2 = this.this$0;
                1Pz r7 = c3186Lp2.A09;
                boolean z4 = this.$isSelectedCardUnbound;
                i = 2;
                r1.A00(new C3486Ltq(null, null, emxVar2, r7, null, null, strA0I3, str, strA0I4, null, new HiV(this.$this_render, c3186Lp2, 1, z4, this.$hasEnteredValidCvv, this.$hasEnteredIncorrectPan), function1, null, i2, 2, z3, !z4, !this.$isLoading));
            } else {
                2JS r35 = 2JS.A04;
                2Gk r8 = this.$this_render;
                String str2 = this.$cvvInputText;
                int i3 = this.$maxInputLength;
                Function1 function2 = this.$setCvvInputText;
                boolean z5 = this.$hasEnteredIncorrectCvv;
                boolean z6 = this.$isLoading;
                boolean z7 = this.$hasEnteredIncorrectPan;
                boolean z8 = this.$hasEnteredValidCvv;
                20X r5 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                Float fA0d = 7Bs.A0d();
                1Rt r37 = 2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                emx emxVar3 = c3186Lp1.A08;
                String strA0I5 = 2ZT.A0I(r8, 2132017313);
                String strA0I6 = 2ZT.A0I(r8, 2132017367);
                1Pz r12 = c3186Lp1.A09;
                boolean z9 = !z6;
                HiV hiV = new HiV(c3186Lp1, r8, z7, z8);
                i = 2;
                arrayListA0z2.add(new C3486Ltq(null, null, emxVar3, r12, null, null, strA0I5, str2, strA0I6, null, hiV, function2, null, i3, 2, z5, true, z9));
                arrayListA0z.add(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                1Rt r16 = 2H1.A0T(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), Fv6.A0u(26));
                ArrayList arrayListA0z3 = 001.A0z();
                1PS r9 = r8.A0D;
                C4850Mch c4850Mch = emxVar3.A0O;
                long jA0K = 2J6.A0K();
                arrayListA0z3.add(C5329MmZ.A05(emxVar3, r9, Integer.valueOf(C4850Mch.A00(c4850Mch, 1js.A1e)), 2132476305, jA0K, jA0K));
                arrayListA0z.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                r1.A00(new 2JV(r5, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r35, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            }
            dwD dwd = this.$onUsageAcceptAction;
            if (dwd != dwD.A06 && dwd != dwD.A03) {
                C3186Lp0 c3186Lp3 = this.this$0;
                emx emxVar4 = c3186Lp3.A08;
                boolean z10 = this.$isCvvSaveToggleChecked;
                Function0 function0 = this.$toggleSaveCvvCheck;
                C6569NMr c6569NMrA03 = C6569NMr.A03(this.$this_render, c3186Lp3, i);
                csz.A0q(emxVar4, 0);
                csz.A0q(function0, i);
                C2916Lke c2916Lke = new C2916Lke();
                c2916Lke.A00 = emxVar4;
                c2916Lke.A04 = z10;
                c2916Lke.A03 = function0;
                c2916Lke.A01 = null;
                c2916Lke.A02 = c6569NMrA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r1.A00(c2916Lke);
            }
        }
        if (this.$shouldShowInPlaceAddNew && !this.$isLoading) {
            1Rt r17 = Fv6.A0N(1Rt.A02, 2J6.A08());
            C3186Lp0 c3186Lp4 = this.this$0;
            ArrayList arrayListA0z4 = 001.A0z();
            emx emxVar5 = c3186Lp4.A08;
            Function0 function3 = c3186Lp4.A0C;
            csz.A0n(emxVar5);
            csz.A0f(function3);
            C2737Lhl c2737Lhl = new C2737Lhl();
            c2737Lhl.A01 = emxVar5;
            c2737Lhl.A00 = 2132017154;
            c2737Lhl.A02 = function3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z4.add(c2737Lhl);
            r1.A00(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        }
        if (eef.A02(this.this$0.A08)) {
            AbstractC1602L6v.A1G(this.this$0.A08, r1, null, 2132017219);
        }
        if (eef.A00(this.this$0.A08)) {
            AbstractC1601L6u.A1O(this.this$0.A08, r1);
        }
        return Unit.INSTANCE;
    }
}
