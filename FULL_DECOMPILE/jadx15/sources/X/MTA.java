package X;

import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MTA {
    public static final void A00(SpannableString spannableString, View view, 2Gk r6, 2Vu r7, Function0 function0, boolean z) {
        csz.A0h(spannableString);
        r6.A09(-1182548400, 0);
        try {
            ColorDrawable colorDrawable = (ColorDrawable) C6564NMm.A04(r6, new Object[0], 13);
            r6.A07();
            r6.A09(-1182548399, 0);
            C6570NMs.A01(r6, colorDrawable, r7, new Object[]{colorDrawable}, 44);
            r6.A07();
            r6.A09(-1182548398, 0);
            2Vw.A00(r6, new C6532NLg(spannableString, view, r6, r7, function0, z), new Object[]{Boolean.valueOf(z)});
        } finally {
            r6.A07();
        }
    }
}
