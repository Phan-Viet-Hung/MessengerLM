package X;

import androidx.lifecycle.MutableLiveData;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lo7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3131Lo7 extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public emx A04;
    public 1Pz A05;
    public 1Pz A06;
    public CardDetails A07;
    public Integer A08;
    public Function0 A09;
    public Function0 A0A;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    public 1Jx render(2Gk r43) throws 0Up {
        csz.A0q(r43, 0);
        r43.A09(1826873397, 0);
        try {
            String strA0f = AbstractC1604L6x.A0f(this.A00, r43);
            if (strA0f == null) {
                strA0f = "";
            }
            r43.A09(1826873398, 0);
            boolean zA1a = 4HX.A1a(AbstractC1604L6x.A0Y(this.A02, r43));
            r43.A09(1826873399, 0);
            Function1 function1A02 = C6610NOh.A02(r43, this, 16);
            r43.A09(1826873400, 0);
            String strA0f2 = AbstractC1604L6x.A0f(this.A01, r43);
            String str = strA0f2 != null ? strA0f2 : "";
            r43.A09(1826873401, 0);
            Function1 function1A0r = Fv4.A0r(r43, new NON(this, r43, str, 0));
            r43.A09(1826873402, 0);
            boolean zA1a2 = 4HX.A1a(AbstractC1604L6x.A0Y(this.A03, r43));
            CardDetails cardDetails = this.A07;
            int iA00 = emu.A00(cardDetails);
            boolean zA0D = emu.A0D(cardDetails, strA0f);
            boolean z = false;
            if (str.length() == 5 && Dhg.A0x("(0[1-9]|1[0-2])/[0-9]{2}$").A0A(str)) {
                z = true;
            }
            int iIntValue = this.A08.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    zA0D = z;
                } else {
                    if (iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    if (zA0D) {
                        zA0D = true;
                        if (!z) {
                            zA0D = false;
                        }
                    } else {
                        zA0D = false;
                    }
                }
            }
            return new C3494Lty(this.A04, null, null, null, 2Qs.A08, null, null, null, null, 2132017239, null, null, null, null, null, C6557NMf.A02(this, 17), C6557NMf.A02(this, 18), new C6577NNa(this, r43, str, strA0f, function1A0r, function1A02, iA00, zA1a), 2132017458, 2132017221, 2J6.A0H(), 2J6.A0d(5), zA1a2, zA0D, true, false, false, false, false);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
