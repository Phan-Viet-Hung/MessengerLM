package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KR7 implements Q9h {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ 65P A01;
    public final /* synthetic */ K5J A02;
    public final /* synthetic */ MarketplaceFeedbackPage A03;
    public final /* synthetic */ JE1 A04;
    public final /* synthetic */ Iz8 A05;
    public final /* synthetic */ boolean A06;

    public KR7(FbUserSession fbUserSession, 65P r2, K5J k5j, MarketplaceFeedbackPage marketplaceFeedbackPage, JE1 je1, Iz8 iz8, boolean z) {
        this.A06 = z;
        this.A02 = k5j;
        this.A05 = iz8;
        this.A04 = je1;
        this.A03 = marketplaceFeedbackPage;
        this.A01 = r2;
        this.A00 = fbUserSession;
    }

    public final void onClick(View view) {
        K5J k5j;
        if (this.A06 || (k5j = this.A02) == null) {
            return;
        }
        JE1 je1 = this.A04;
        MarketplaceFeedbackPage marketplaceFeedbackPage = this.A03;
        String str = marketplaceFeedbackPage.A04;
        Context contextA05 = Fv3.A05(this.A01);
        FbUserSession fbUserSession = this.A00;
        if (str != null && je1 != JE1.A02) {
            String str2 = je1 == JE1.A04 ? "YES_BOUGHT" : "NOT_BOUGHT";
            csz.A0f(contextA05);
            072 r6 = 7Br.A0K(GraphQlCallInput.A02, str2, "response");
            072.A00(r6, (Object) null, "action");
            072.A00(r6, (Object) null, "actor_id");
            072.A00(r6, (Object) null, 7Bq.A00(1073));
            072.A00(r6, (Object) null, "client_mutation_id");
            String strA00 = 7Bq.A00(31);
            072.A00(r6, (Object) null, strA00);
            072.A00(r6, (Object) null, 7Bq.A00(550));
            String strA01 = 7Bq.A00(37);
            072.A00(r6, (Object) null, strA01);
            072.A00(r6, (Object) null, "surface");
            072.A00(r6, (Object) null, 4HV.A00(819));
            072.A00(r6, str, strA00);
            072.A00(r6, 7Bq.A00(24), "surface");
            GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r6, 4HV.A00(455), strA01);
            GraphQlQueryParamSet.A00(r6, graphQlQueryParamSetA0A, "input");
            34p.A04(7Bt.A0W(fbUserSession), 1cj.A00(graphQlQueryParamSetA0A, new 1cl(ISo.class, 7Bq.A00(860), (String) null, "input", "fbandroid", KiO.A00, 1667224908, 384, 54328281L, 54328281L, false)));
        }
        ImmutableList immutableList = marketplaceFeedbackPage.A00;
        csz.A0a(immutableList);
        K5J.A01(fbUserSession, k5j, immutableList, false);
    }
}
