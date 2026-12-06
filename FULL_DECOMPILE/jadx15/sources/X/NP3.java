package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.fbpay.w3c.CardDetails;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP3 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP3(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        super(2);
        this.$t = i;
        this.A00 = obj4;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
        this.A04 = str;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        EnumC4226MHb enumC4226MHb;
        Integer numA04;
        Boolean bool;
        dKu dku;
        EnumC4215MGl enumC4215MGlA00;
        int i;
        int i2;
        Function1 function1;
        int i3;
        switch (this.$t) {
            case 0:
                Number number = (Number) obj;
                String strA0N = (String) obj2;
                Integer num = 0Rv.A0S;
                Integer num2 = 0Rv.A0j;
                CardDetails cardDetails = (CardDetails) this.A01;
                Boolean bool2 = null;
                if (cardDetails != null) {
                    bool = cardDetails.A06;
                    bool2 = cardDetails.A03;
                } else {
                    bool = null;
                }
                if (number != null) {
                    int iIntValue = number.intValue();
                    if (iIntValue == 3088008) {
                        strA0N = "invalid_auth_code";
                    } else if (iIntValue == 3088009) {
                        strA0N = "code_expired";
                    } else {
                        strA0N = iIntValue == 3088017 ? "max_attempt" : 002.A0N("otp_", number);
                    }
                } else if (strA0N == null) {
                    strA0N = "unknown";
                }
                emx emxVar = (emx) this.A00;
                String str = this.A04;
                eVl.A01(emxVar, bool, bool2, num, num2, str, strA0N, (String) null);
                if (number != null) {
                    int iIntValue2 = number.intValue();
                    if (iIntValue2 == 3088008) {
                        function1 = (Function1) this.A03;
                        i3 = 2132017745;
                    } else if (iIntValue2 != 3088009) {
                        if (iIntValue2 == 3088017) {
                            dku = (dKu) this.A02;
                            enumC4215MGlA00 = elX.A00(str);
                            i = 2132017740;
                            i2 = 2132017741;
                        } else {
                            dku = (dKu) this.A02;
                            enumC4215MGlA00 = elX.A00(str);
                            i = 2132017742;
                            i2 = 2132017635;
                        }
                        elX.A03(dku, enumC4215MGlA00, emxVar, cardDetails, i, i2, true);
                    } else {
                        function1 = (Function1) this.A03;
                        i3 = 2132017744;
                    }
                    Fv3.A1Z(function1, i3);
                } else {
                    dku = (dKu) this.A02;
                    enumC4215MGlA00 = elX.A00(str);
                    i = 2132017742;
                    i2 = 2132017635;
                    elX.A03(dku, enumC4215MGlA00, emxVar, cardDetails, i, i2, true);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                View view = (View) obj;
                Function0 function0 = (Function0) obj2;
                csz.A0n(view);
                csz.A0o(function0);
                Tjt tjt = (Tjt) this.A03;
                Xfy.A05(view, tjt.A0W, (CharSequence) this.A02, function0, new NOZ(this.A04, this.A00, 3), tjt.A26, tjt.A1a);
                4HW.A1R(this.A01);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                String str2 = (String) obj;
                Throwable th = (Throwable) obj2;
                boolean z = false;
                if (Dhh.A1Z((AtomicBoolean) this.A00)) {
                    if (th == null && str2 != null && str2.length() != 0) {
                        z = true;
                    }
                    C1747LDa c1747LDa = (C1747LDa) this.A03;
                    EnumC4239MHo enumC4239MHo = EnumC4239MHo.PICK_SUBMIT_FINISHED;
                    C5333Mmd c5333MmdA01 = C5333Mmd.A01((C5333Mmd) this.A02, null, null, null, null, null, null, null, null, str2, null, 0, 0, 7679);
                    if (z) {
                        enumC4226MHb = EnumC4226MHb.CONFIRMED;
                        numA04 = null;
                    } else {
                        enumC4226MHb = EnumC4226MHb.FAILED;
                        numA04 = th == null ? 0Rv.A02 : C1747LDa.A04(th);
                    }
                    C1747LDa.A05(enumC4226MHb, enumC4239MHo, (MHW) this.A01, c1747LDa, c5333MmdA01, numA04, this.A04, null);
                }
                break;
            default:
                String str3 = (String) obj;
                Throwable th2 = (Throwable) obj2;
                if (18m.A1Z((AtomicBoolean) this.A00)) {
                    C1747LDa c1747LDa2 = (C1747LDa) this.A03;
                    EnumC4239MHo enumC4239MHo2 = EnumC4239MHo.TAKE_SUBMIT_FINISHED;
                    C5333Mmd c5333Mmd = (C5333Mmd) this.A02;
                    C1747LDa.A05(th2 == null ? EnumC4226MHb.CONFIRMED : EnumC4226MHb.FAILED, enumC4239MHo2, (MHW) this.A01, c1747LDa2, c5333Mmd, th2 == null ? null : th2 instanceof IllegalArgumentException ? 0Rv.A08 : C1747LDa.A04(th2), this.A04, str3);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
