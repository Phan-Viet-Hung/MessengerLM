package X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: X.KXo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0264KXo implements 5A6 {
    public final /* synthetic */ K35 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public C0264KXo(K35 k35, String str, String str2) {
        this.A01 = str;
        this.A02 = str2;
        this.A00 = k35;
    }

    public final ListenableFuture ATt() {
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        String str = this.A01;
        String str2 = this.A02;
        boolean zA1U = 18m.A1U(str, str2);
        072 r1 = 7Br.A0K(GraphQlCallInput.A02, str, "cue_id");
        072.A00(r1, str2, "entry_point");
        GraphQlQueryParamSet.A00(r1, graphQlQueryParamSetA0Q, "input");
        1dx r2 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(Igh.class, "MessagingCueDismissMutation", (String) null, (String) null, "fbandroid", C0542Kjl.A00, -313191559, zA1U ? 1 : 0, 2912027500L, 2912027500L, zA1U));
        ((3D3) r2).A01 = 2;
        r2.A0A(zA1U);
        return 34p.A00((5tF) 18k.A0n(this.A00.A01), r2);
    }
}
