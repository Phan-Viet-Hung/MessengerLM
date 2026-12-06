package X;

import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6577NNa extends Vuw implements Function1 {
    public final /* synthetic */ String $cvvInputText;
    public final /* synthetic */ int $cvvMaxInputLength;
    public final /* synthetic */ String $expiryDateInputText;
    public final /* synthetic */ boolean $hasEnteredIncorrectCvv;
    public final /* synthetic */ Function1 $setCvvInputText;
    public final /* synthetic */ Function1 $setExpiryDateInputText;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3131Lo7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6577NNa(C3131Lo7 c3131Lo7, 2Gk r3, String str, String str2, Function1 function1, Function1 function2, int i, boolean z) {
        super(1);
        this.this$0 = c3131Lo7;
        this.$this_render = r3;
        this.$expiryDateInputText = str;
        this.$setExpiryDateInputText = function1;
        this.$cvvInputText = str2;
        this.$cvvMaxInputLength = i;
        this.$setCvvInputText = function2;
        this.$hasEnteredIncorrectCvv = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        1Rz r1 = (1Rz) obj;
        csz.A0q(r1, 0);
        C3131Lo7 c3131Lo7 = this.this$0;
        emx emxVar = c3131Lo7.A04;
        CardDetails cardDetails = c3131Lo7.A07;
        C6566NMo c6566NMoA07 = C6566NMo.A07(49);
        7Bs.A1O(emxVar, cardDetails, c6566NMoA07);
        C3412Lse c3412Lse = new C3412Lse();
        c3412Lse.A01 = emxVar;
        c3412Lse.A02 = cardDetails;
        c3412Lse.A00 = null;
        c3412Lse.A04 = false;
        c3412Lse.A03 = c6566NMoA07;
        c3412Lse.A05 = true;
        c3412Lse.A06 = false;
        c3412Lse.A07 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1.A00(c3412Lse);
        1S9 r34 = Fv5.A0u();
        C3131Lo7 c3131Lo8 = this.this$0;
        2Gk r6 = this.$this_render;
        String str = this.$expiryDateInputText;
        Function1 function1 = this.$setExpiryDateInputText;
        String str2 = this.$cvvInputText;
        int i = this.$cvvMaxInputLength;
        Function1 function2 = this.$setCvvInputText;
        boolean z = this.$hasEnteredIncorrectCvv;
        20X r33 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        Integer num = c3131Lo8.A08;
        if (num == 0Rv.A01 || num == 0Rv.A0C) {
            arrayListA0z.add(new C3486Ltq(null, null, c3131Lo8.A04, c3131Lo8.A06, null, null, 2ZT.A0I(r6, 2132017299), str, null, null, C6566NMo.A07(50), function1, null, 5, 2, false, true, true));
        }
        Integer num2 = c3131Lo8.A08;
        Integer num3 = 0Rv.A00;
        if (num2 == num3 || num2 == 0Rv.A0C) {
            emx emxVar2 = c3131Lo8.A04;
            String strA0I = 2ZT.A0I(r6, 2132017313);
            String strA0I2 = 2ZT.A0I(r6, 2132017367);
            arrayListA0z.add(new C3486Ltq(null, null, emxVar2, c3131Lo8.A05, null, null, strA0I, str2, strA0I2, null, C6566NMo.A07(50), function2, null, i, 2, z, 001.A1W(num2, num3), true));
        }
        r1.A00(new 2JV(r33, r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        return Unit.INSTANCE;
    }
}
