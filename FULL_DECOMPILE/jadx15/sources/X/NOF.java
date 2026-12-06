package X;

import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOF extends Vuw implements Function1 {
    public final /* synthetic */ String $cvvInputText;
    public final /* synthetic */ 1Pz $cvvTextInputHandle;
    public final /* synthetic */ int $expectedPanLength;
    public final /* synthetic */ 1Pz $expiryMonthYearInputHandle;
    public final /* synthetic */ String $expiryMonthYearInputText;
    public final /* synthetic */ boolean $hasEnteredCompleteExpiryMonthYear;
    public final /* synthetic */ boolean $hasEnteredCompletePan;
    public final /* synthetic */ boolean $hasEnteredIncorrectCvv;
    public final /* synthetic */ boolean $hasEnteredIncorrectPan;
    public final /* synthetic */ boolean $hasEnteredValidCvv;
    public final /* synthetic */ 2Vu $hasEnteredValidExpiryMonthYear;
    public final /* synthetic */ boolean $isLoading;
    public final /* synthetic */ boolean $isMetaBrandingEnabled;
    public final /* synthetic */ boolean $isSelectedCardExpired;
    public final /* synthetic */ boolean $isSelectedCardUnbound;
    public final /* synthetic */ 2Vu $isShowingPaymentEntryDropdown;
    public final /* synthetic */ int $maxInputLength;
    public final /* synthetic */ String $panInputText;
    public final /* synthetic */ 1Pz $panTextInputHandle;
    public final /* synthetic */ CardDetails $selectedCard;
    public final /* synthetic */ int $selectedPaymentEntryIndex;
    public final /* synthetic */ Function1 $setCvvInputText;
    public final /* synthetic */ Function1 $setExpiryMonthYearInputText;
    public final /* synthetic */ Function1 $setIsShowingPaymentEntryDropdown;
    public final /* synthetic */ Function1 $setPanInputText;
    public final /* synthetic */ Function1 $setSelectedPaymentEntryIndex;
    public final /* synthetic */ boolean $shouldShowContentChangeVariant;
    public final /* synthetic */ boolean $shouldShowInPlaceAddNew;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3187Lp1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOF(C3187Lp1 c3187Lp1, 2Gk r3, 1Pz r4, 1Pz r5, 1Pz r6, 2Vu r7, 2Vu r8, CardDetails cardDetails, String str, String str2, String str3, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        super(1);
        this.this$0 = c3187Lp1;
        this.$selectedPaymentEntryIndex = i;
        this.$setSelectedPaymentEntryIndex = function1;
        this.$isShowingPaymentEntryDropdown = r7;
        this.$setIsShowingPaymentEntryDropdown = function2;
        this.$isMetaBrandingEnabled = z;
        this.$isSelectedCardUnbound = z2;
        this.$this_render = r3;
        this.$hasEnteredCompletePan = z3;
        this.$hasEnteredIncorrectPan = z4;
        this.$isLoading = z5;
        this.$panInputText = str;
        this.$expectedPanLength = i2;
        this.$setPanInputText = function3;
        this.$panTextInputHandle = r4;
        this.$shouldShowContentChangeVariant = z6;
        this.$selectedCard = cardDetails;
        this.$shouldShowInPlaceAddNew = z7;
        this.$cvvInputText = str2;
        this.$maxInputLength = i3;
        this.$setCvvInputText = function4;
        this.$hasEnteredIncorrectCvv = z8;
        this.$cvvTextInputHandle = r5;
        this.$hasEnteredValidCvv = z9;
        this.$isSelectedCardExpired = z10;
        this.$hasEnteredCompleteExpiryMonthYear = z11;
        this.$hasEnteredValidExpiryMonthYear = r8;
        this.$expiryMonthYearInputText = str3;
        this.$setExpiryMonthYearInputText = function5;
        this.$expiryMonthYearInputHandle = r6;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x032a  */
    /* JADX WARN: Code duplicated, block: B:8:0x004c  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        20X r3;
        boolean z;
        1S9 r16;
        2JS r19;
        2JR r20;
        boolean z2;
        Object next;
        boolean z3;
        1Rz r2 = (1Rz) obj;
        csz.A0q(r2, 0);
        C3187Lp1 c3187Lp1 = this.this$0;
        r2.A00(new C3411Lsd(c3187Lp1.A08, c3187Lp1.A09, this.$setSelectedPaymentEntryIndex, this.$setIsShowingPaymentEntryDropdown, this.$selectedPaymentEntryIndex, 4HX.A1X(this.$isShowingPaymentEntryDropdown), false, this.$isMetaBrandingEnabled));
        if (this.$isSelectedCardUnbound) {
            emx emxVar = this.this$0.A08;
            String strA0I = 2ZT.A0I(this.$this_render, 2132017325);
            String strA0I2 = 2ZT.A0I(this.$this_render, 2132017394);
            if (this.$hasEnteredCompletePan) {
                z3 = this.$hasEnteredIncorrectPan;
            }
            r2.A00(new C3486Ltq(new iU9(), new iUA(), emxVar, this.$panTextInputHandle, null, null, strA0I, this.$panInputText, strA0I2, null, C6566NMo.A07(50), this.$setPanInputText, null, this.$expectedPanLength, 4, z3, true, !this.$isLoading));
        }
        if (this.$shouldShowContentChangeVariant) {
            2JS r35 = 2JS.A04;
            C3187Lp1 c3187Lp2 = this.this$0;
            2Gk r6 = this.$this_render;
            String str = this.$cvvInputText;
            int i = this.$maxInputLength;
            Function1 function1 = this.$setCvvInputText;
            boolean z4 = this.$hasEnteredIncorrectCvv;
            1Pz r14 = this.$cvvTextInputHandle;
            boolean z5 = this.$isLoading;
            boolean z6 = this.$hasEnteredValidCvv;
            r3 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r37 = 2QL.A0Q(r3, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            emx emxVar2 = c3187Lp2.A08;
            arrayListA0z2.add(new C3486Ltq(null, null, emxVar2, r14, null, null, 2ZT.A0I(r6, 2132017313), str, 2ZT.A0I(r6, 2132017367), null, C6565NMn.A00(c3187Lp2, 0, z6), function1, null, i, 4, z4, true, !z5));
            arrayListA0z.add(new 2IP(r37, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            1Rt r15 = 2H1.A0T(2QL.A0Q(r3, (1S9) null, fValueOf, (Float) null, (Float) null), Fv6.A0u(26));
            ArrayList arrayListA0z3 = 001.A0z();
            1PS r7 = r6.A0D;
            C4850Mch c4850Mch = emxVar2.A0O;
            long jA0K = 2J6.A0K();
            arrayListA0z3.add(C5329MmZ.A05(emxVar2, r7, Integer.valueOf(C4850Mch.A00(c4850Mch, 1js.A1e)), 2132476305, jA0K, jA0K));
            r16 = null;
            r19 = null;
            r20 = null;
            arrayListA0z.add(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            r2.A00(new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r35, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        } else {
            1S9 r38 = Fv5.A0m();
            boolean z7 = this.$isSelectedCardExpired;
            C3187Lp1 c3187Lp3 = this.this$0;
            2Gk r1 = this.$this_render;
            boolean z8 = this.$hasEnteredCompleteExpiryMonthYear;
            2Vu r4 = this.$hasEnteredValidExpiryMonthYear;
            boolean z9 = this.$isSelectedCardUnbound;
            boolean z10 = this.$isLoading;
            String str2 = this.$expiryMonthYearInputText;
            int i2 = this.$maxInputLength;
            Function1 function2 = this.$setExpiryMonthYearInputText;
            1Pz r5 = this.$expiryMonthYearInputHandle;
            String str3 = this.$cvvInputText;
            Function1 function3 = this.$setCvvInputText;
            boolean z11 = this.$hasEnteredIncorrectCvv;
            1Pz r8 = this.$cvvTextInputHandle;
            boolean z12 = this.$hasEnteredIncorrectPan;
            boolean z13 = this.$hasEnteredValidCvv;
            1Pz r9 = this.$panTextInputHandle;
            r3 = 1Rt.A02;
            ArrayList arrayListA0z4 = 001.A0z();
            if (z7) {
                1Rt r39 = 2QL.A0Q(r3, Fv8.A0o(), Float.valueOf(1.0f), Float.valueOf(0.0f), (Float) null);
                ArrayList arrayListA0z5 = 001.A0z();
                emx emxVar3 = c3187Lp3.A08;
                String strA0I3 = 2ZT.A0I(r1, 2132017299);
                String strA0I4 = 2ZT.A0I(r1, 2132017393);
                if (z8) {
                    z2 = 4HX.A1X(r4) ? false : true;
                }
                arrayListA0z5.add(new C3486Ltq(new iU8(), new iUB(), emxVar3, r5, null, null, strA0I3, str2, strA0I4, null, C6566NMo.A07(50), function2, null, i2, 4, z2, !z9, !z10));
                arrayListA0z4.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            }
            1Rt r310 = 2QL.A0Q(r3, Fv8.A0o(), Float.valueOf(1.0f), Float.valueOf(0.0f), (Float) null);
            ArrayList arrayListA0z6 = 001.A0z();
            emx emxVar4 = c3187Lp3.A08;
            String strA0I5 = 2ZT.A0I(r1, 2132017313);
            String strA0I6 = 2ZT.A0I(r1, 2132017367);
            if (!z9) {
                z = z7 ? false : true;
            }
            r16 = null;
            r19 = null;
            r20 = null;
            arrayListA0z6.add(new C3486Ltq(null, null, emxVar4, r8, null, null, strA0I5, str3, strA0I6, null, new C6528NLc(c3187Lp3, r1, r9, r5, r4, z9, z12, z7, z13), function3, null, i2, 4, z11, z, !z10));
            arrayListA0z4.add(new 2IP(r310, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            r2.A00(new 2JV(r3, r38, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        }
        if (18n.A1W(this.$selectedCard, this.this$0.A0G)) {
            emx emxVar5 = this.this$0.A08;
            EnumEntries enumEntries = EnumC4215MGl.A01;
            CardDetails cardDetails = this.$selectedCard;
            Iterator it = enumEntries.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((EnumC4215MGl) next).name().equalsIgnoreCase(cardDetails.A0C));
            EnumC4215MGl enumC4215MGl = (EnumC4215MGl) next;
            if (enumC4215MGl == null) {
                enumC4215MGl = EnumC4215MGl.VISA;
            }
            C6557NMf c6557NMfA02 = C6557NMf.A02(this.this$0, 11);
            long j = C3301Lqr.A04;
            csz.A0q(emxVar5, 0);
            C3301Lqr c3301Lqr = new C3301Lqr();
            c3301Lqr.A01 = emxVar5;
            c3301Lqr.A00 = enumC4215MGl;
            c3301Lqr.A02 = c6557NMfA02;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r2.A00(c3301Lqr);
        }
        if (this.$shouldShowInPlaceAddNew && !this.$isLoading) {
            1Rt r17 = 2H1.A0R(r3, Fv5.A0l());
            C3187Lp1 c3187Lp4 = this.this$0;
            ArrayList arrayListA0z7 = 001.A0z();
            emx emxVar6 = c3187Lp4.A08;
            Function0 function0 = c3187Lp4.A0A;
            csz.A0n(emxVar6);
            csz.A0f(function0);
            C2737Lhl c2737Lhl = new C2737Lhl();
            c2737Lhl.A01 = emxVar6;
            c2737Lhl.A00 = 2132017154;
            c2737Lhl.A02 = function0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z7.add(c2737Lhl);
            r2.A00(new 2IP(r17, r16, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, arrayListA0z7, false));
        }
        if (eef.A02(this.this$0.A08)) {
            AbstractC1602L6v.A1G(this.this$0.A08, r2, null, 2132017219);
        }
        if (eef.A00(this.this$0.A08)) {
            AbstractC1601L6u.A1O(this.this$0.A08, r2);
        }
        return Unit.INSTANCE;
    }
}
