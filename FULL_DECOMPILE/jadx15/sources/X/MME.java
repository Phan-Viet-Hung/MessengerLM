package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MME {
    public Context A00;
    public SpannableStringBuilder A01;
    public EnumC4090MBk A02;
    public 4sq A03;
    public Integer A04;
    public Integer A05;
    public List A06;

    public void A00(CharSequence charSequence, String str, Function1 function1) {
        MEL melA01;
        1js r5;
        if (charSequence.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = this.A01;
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(charSequence);
            int length2 = spannableStringBuilder.length();
            int iIntValue = this.A05.intValue();
            if (iIntValue == 0) {
                melA01 = AbstractC5179MiO.A01(this.A02);
            } else {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                melA01 = AbstractC5179MiO.A02(this.A02, 0Rv.A01);
            }
            Typeface typefaceA04 = 6jp.A04(this.A00, 4MF.A00(this.A03), melA01);
            if (typefaceA04 == null) {
                typefaceA04 = Typeface.defaultFromStyle(1);
            }
            int iIntValue2 = this.A04.intValue();
            if (iIntValue2 == 0) {
                r5 = 1js.A0E;
            } else if (iIntValue2 == 1) {
                r5 = 1js.A11;
            } else {
                if (iIntValue2 != 2) {
                    throw 18k.A1A();
                }
                r5 = 1js.A10;
            }
            Context context = this.A00;
            4sq r0 = this.A03;
            if (r0 == null) {
                r0 = 4sq.A00((4MG) null, 0Rv.A00);
            }
            C6561NMj c6561NMj = new C6561NMj(Integer.valueOf(context != null ? APm.A00(context, r5, 4MF.A00(r0)) : Fv3.A01(context, r5)), function1, typefaceA04, str, 4);
            this.A01.setSpan(c6561NMj.invoke(), length, length2, 33);
            List list = this.A06;
            iLB ilb = new iLB();
            ilb.A00 = c6561NMj;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(ilb);
        }
    }
}
