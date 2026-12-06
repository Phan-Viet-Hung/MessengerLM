package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mfl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5034Mfl {
    public final 19I A01 = 19h.A00(148157);
    public final 19I A02 = 19h.A00(165469);
    public final 19I A03 = 19h.A00(98874);
    public final 0MK A00 = 18v.A00(147715);

    public static final fvE A00(Context context, FbUserSession fbUserSession, C5034Mfl c5034Mfl, String str, long j, boolean z) {
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        graphQlQueryParamSetA0Q.A06("id", String.valueOf(j));
        HqC.A1H(graphQlQueryParamSetA0Q, 100);
        graphQlQueryParamSetA0Q.A03("enable_active_statuses");
        graphQlQueryParamSetA0Q.A03("enable_status_consumption");
        2OW r4 = (2OW) 19I.A0F(c5034Mfl.A03);
        0ry r0 = (0ry) 18k.A0n(c5034Mfl.A00);
        csz.A0q(fbUserSession, 0);
        graphQlQueryParamSetA0Q.A04(18j.A00(57), Boolean.valueOf(r4.A0O(r0)));
        1ck r1 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(LVZ.class, 7Bq.A00(874), (String) null, "fbandroid", C6495NJu.A00, -578371609, 0, 496316164L, 496316164L, false));
        PBN pbn = (PBN) 19I.A0F(c5034Mfl.A01);
        return AbstractC1601L6u.A0h(new NIL(12, (5Bx) null), new fvE(z ? pbn.A01(context, fbUserSession, r1, str) : pbn.A02(context, fbUserSession, r1, str), c5034Mfl, 55));
    }
}
