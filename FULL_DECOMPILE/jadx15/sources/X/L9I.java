package X;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class L9I {
    public static final int A00(T1E t1e, Integer num, boolean z) {
        int iIntValue = num != null ? num.intValue() : 131073;
        if ((iIntValue & 15) == 1) {
            int iOrdinal = t1e.ordinal();
            if (iOrdinal == 1) {
                iIntValue = (iIntValue & (-32769)) | 524288;
            } else if (iOrdinal == 2) {
                iIntValue = (iIntValue | 32768) & (-524289);
            }
        }
        return z ? iIntValue & (-131073) : iIntValue;
    }

    public static final 1RD A01(Context context, L9P l9p, L9M l9m, CharSequence charSequence, Function1 function1, long j) {
        csz.A0n(context);
        csz.A0f(l9m);
        csz.A0q(l9p, 3);
        return new 1RD(new L9K(l9m, charSequence), new 1RG(new 1Rc(1SN.A00, L9T.A00, (Function1) null, 3, false), L8U.A00(context, l9p, function1, l9m, 37), j));
    }
}
