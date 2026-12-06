package X;

import android.text.SpannableStringBuilder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MU9 {
    public static final CharSequence A00(65P r5, InterfaceC6707NSb interfaceC6707NSb, C6403NEb c6403NEb, CharSequence charSequence, List list) {
        int i;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = 15;
                    break;
                }
                if (it.next() instanceof C3978M7b) {
                    i = 14;
                    break;
                }
            }
        } else {
            i = 15;
            break;
        }
        if (!c6403NEb.A1U) {
            i &= -5;
        }
        Integer num = AbstractC5273Mkz.A00;
        18m.A1A(r5, charSequence, interfaceC6707NSb);
        if (!c6403NEb.A1T) {
            return charSequence;
        }
        csz.A0n(interfaceC6707NSb);
        C6204N6i c6204N6iA0B = 1Y8.A0B(interfaceC6707NSb, new C6061N0j(r5, interfaceC6707NSb), AbstractC5346Mmq.A0N(r5, MGY.A2d, c6403NEb.A0S));
        SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(charSequence);
        6bR.A00(spannableStringBuilderA0A, (5BW) 18k.A0n(c6204N6iA0B.A00), c6204N6iA0B.A01, i);
        return spannableStringBuilderA0A;
    }
}
