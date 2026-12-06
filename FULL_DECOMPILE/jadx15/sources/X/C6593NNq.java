package X;

import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6593NNq extends Vuw implements Function1 {
    public final /* synthetic */ String $cvvInputText;
    public final /* synthetic */ 1Pz $cvvTextInputHandle;
    public final /* synthetic */ CardDetails $inlineCvvCard;
    public final /* synthetic */ boolean $isLoading;
    public final /* synthetic */ 2Vu $isShowingDropdown;
    public final /* synthetic */ int $selectedPaymentEntryIndex;
    public final /* synthetic */ Function1 $setCvvInputText;
    public final /* synthetic */ Function1 $setIsShowingDropdown;
    public final /* synthetic */ Function1 $setSelectedIndex;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3114Lnq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6593NNq(C3114Lnq c3114Lnq, 2Gk r3, 1Pz r4, 2Vu r5, CardDetails cardDetails, String str, Function1 function1, Function1 function2, Function1 function3, int i, boolean z) {
        super(1);
        this.this$0 = c3114Lnq;
        this.$selectedPaymentEntryIndex = i;
        this.$setSelectedIndex = function1;
        this.$isShowingDropdown = r5;
        this.$setIsShowingDropdown = function2;
        this.$inlineCvvCard = cardDetails;
        this.$this_render = r3;
        this.$cvvInputText = str;
        this.$setCvvInputText = function3;
        this.$cvvTextInputHandle = r4;
        this.$isLoading = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1Rz r5 = (1Rz) obj;
        csz.A0q(r5, 0);
        C3114Lnq c3114Lnq = this.this$0;
        int i = this.$selectedPaymentEntryIndex;
        Function1 function1 = this.$setSelectedIndex;
        2Vu r6 = this.$isShowingDropdown;
        Function1 function2 = this.$setIsShowingDropdown;
        CardDetails cardDetails = this.$inlineCvvCard;
        2Gk r10 = this.$this_render;
        String str = this.$cvvInputText;
        Function1 function3 = this.$setCvvInputText;
        1Pz r15 = this.$cvvTextInputHandle;
        boolean z = this.$isLoading;
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new C3411Lsd(c3114Lnq.A03, c3114Lnq.A04, function1, function2, i, 4HX.A1X(r6), false, false));
        if (cardDetails != null) {
            1Rt r30 = Fv6.A0R(r3, d83.A0B);
            ArrayList arrayListA0z2 = 001.A0z();
            arrayListA0z2.add(new C3486Ltq(null, null, c3114Lnq.A03, r15, null, null, 2ZT.A0I(r10, 2132017313), str, null, null, C6557NMf.A02(c3114Lnq, 38), function3, null, emu.A00(cardDetails), 4, false, true, !z));
            arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        }
        if (!c3114Lnq.A09) {
            1Rt r11 = Fv6.A0R(r3, d83.A0C);
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new C3307Lqx(c3114Lnq.A03, 2Qs.A08, null, 2132017774));
            arrayListA0z.add(new 2IP(r11, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        }
        r5.A00(new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        return Unit.INSTANCE;
    }
}
