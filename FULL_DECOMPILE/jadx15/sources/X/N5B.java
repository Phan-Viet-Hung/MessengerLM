package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5B implements Hq4, HlO {
    public Context A00;
    public FbUserSession A01;
    public Function1 A02;
    public Function1 A03;
    public fum A04;
    public Function3 A05;
    public 1X5 A06;

    public void Et8(Context context, N6I n6i) {
        csz.A0n(context);
        csz.A0o(n6i);
        String str = n6i.A04;
        if ("pdf".equals(RoK.A02(str))) {
            this.A04.invoke(n6i, L89.A00(n6i, this, context, 21));
            return;
        }
        if (!"html".equals(RoK.A02(str)) && !"htm".equals(RoK.A02(str))) {
            this.A03.invoke(n6i);
            return;
        }
        Function1 function1 = this.A02;
        String str2 = n6i.A05;
        if (18n.A1W(str2, function1)) {
            this.A05.invoke(context, this.A01, 09E.A04(str2));
        }
    }
}
