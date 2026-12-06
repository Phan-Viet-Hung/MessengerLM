package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcA implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSettingsExperimentSettingsHandler$updateFutureForExperimentSettingsFetch$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Htq A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;

    public KcA(FbUserSession fbUserSession, Htq htq, SettableFuture settableFuture, String str) {
        this.A02 = settableFuture;
        this.A01 = htq;
        this.A00 = fbUserSession;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettableFuture settableFuture = this.A02;
        Htq htq = this.A01;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        5tF r5 = 4HX.A0J(fbUserSession);
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        graphQlQueryParamSetA0Q.A06("page_id", str);
        1ck r6 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(IUx.class, "ThreadSettingsCommerceExperimentSettingsQuery", (String) null, "fbandroid", KhN.A00, -1859461001, 0, 246334390L, 246334390L, false));
        r6.A03.A01 = RequestPriority.A03;
        ((3D3) r6).A03 = 180000L;
        r6.A06(180000L);
        1Ip r3 = 1Ip.A01;
        settableFuture.setFuture(2O5.A01(7ZN.A00(34p.A01(r5, r6, r3)), r3, Km1.A04(htq, 76)));
    }
}
