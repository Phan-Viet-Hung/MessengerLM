package X;

import android.text.TextUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mkg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5254Mkg {
    public static final C1697LAn A00(65P r2, Function1 function1) {
        C1697LAn c1697LAn = new C1697LAn();
        c1697LAn.A00 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c1697LAn);
        return c1697LAn;
    }

    public static CharSequence A01(65P r0, CharSequence charSequence, Function1 function1) {
        return TextUtils.expandTemplate(charSequence, A00(r0, function1));
    }

    public static final void A02(C1697LAn c1697LAn, Object obj, Function1 function1) {
        int length = c1697LAn.length();
        function1.invoke(c1697LAn);
        c1697LAn.setSpan(obj, length, c1697LAn.length(), 17);
    }

    public static final void A03(C1697LAn c1697LAn, String str, String str2, Function0 function0, Function1 function1) {
        csz.A0i(function1);
        C3869M1b c3869M1b = new C3869M1b(str, str2);
        c3869M1b.A00 = function0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02(c1697LAn, c3869M1b, function1);
    }
}
