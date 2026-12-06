package X;

import android.graphics.Point;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOO implements InterfaceC0678Knr {
    public String A00;
    public 5Jf A01;

    @Override // X.InterfaceC0678Knr
    public boolean Ap7(FbUserSession fbUserSession, ThreadKey threadKey, Q7y q7y, String str, boolean z) {
        String str2 = str;
        boolean zA1Q = 18m.A1Q(fbUserSession, threadKey);
        5Jf r0 = this.A01;
        if (r0 != null && r0.Dta() == zA1Q) {
            return false;
        }
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(0ZN.A00());
        Point point = new Point(displayMetricsA0D.widthPixels, displayMetricsA0D.heightPixels);
        int i = point.x;
        int i2 = i > 0 ? i / 2 : 0;
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        HqC.A1H(graphQlQueryParamSetA0Q, 50);
        if (str2.length() == 0) {
            str2 = null;
        }
        graphQlQueryParamSetA0Q.A06("after", str2);
        graphQlQueryParamSetA0Q.A06("media_type", this.A00);
        graphQlQueryParamSetA0Q.A05("width", Integer.valueOf(point.x));
        graphQlQueryParamSetA0Q.A05("height", Integer.valueOf(point.y));
        graphQlQueryParamSetA0Q.A05(ANQ.A00(361), Integer.valueOf(i2));
        this.A01 = 1G9.A04(1EX.A00(), new cBB(fbUserSession, 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(ZaR.class, "MetaAIMediaGalleryQuery", (String) null, "fbandroid", Kh9.A00, 1778738791, 0, 718863352L, 718863352L, false)), threadKey, q7y, (5Bx) null, zA1Q ? 1 : 0), 1EX.A08());
        return zA1Q;
    }
}
