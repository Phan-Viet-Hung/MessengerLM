package X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.KVq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0216KVq implements 0Iw {
    public final 19I A00 = 19H.A00(100168);

    public void EzR(Context context, Intent intent, 0Md r8) {
        int i;
        int iA05 = 18l.A05(intent, 909174062);
        String stringExtra = intent.getStringExtra(7Bq.A00(1641));
        if (stringExtra == null) {
            i = 1218626691;
        } else {
            FbUserSession fbUserSessionA0J = 18m.A0E().A0J(intent.getExtras());
            JlX jlX = (JlX) 19I.A0F(this.A00);
            0K2 r1 = 18l.A0G(fbUserSessionA0J).A5Z(18j.A00(2520));
            if (r1.isSampled()) {
                String str = jlX.A00;
                if (str == null) {
                    str = "";
                }
                HqA.A1E(r1, str);
                r1.A9w("page_id", stringExtra);
                r1.EAs();
            }
            i = 928959553;
        }
        0BS.A01(i, iA05);
    }
}
