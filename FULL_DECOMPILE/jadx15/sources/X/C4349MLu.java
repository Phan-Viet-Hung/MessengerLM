package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MLu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4349MLu {
    public FbUserSession A00;

    public final void A00(String str, Function1 function1, Function1 function2) {
        csz.A0q(str, 0);
        072 r2 = 7Br.A0K(GraphQlCallInput.A02, str, 000.A00(662));
        GraphQlQueryParamSet graphQlQueryParamSetA0A = HqB.A0A(r2, (Object) null, 18j.A00(841));
        GraphQlQueryParamSet.A00(r2, graphQlQueryParamSetA0A, "input");
        1JE.A0G(new C5998Mz5(function2, function1, 0), HqD.A0l(1cj.A00(graphQlQueryParamSetA0A, new 1cl(C2165LUg.class, "HorizonJoinWorldLinkGenerationMutation", (String) null, (String) null, "fbandroid", NJY.A00, 1684089875, 0, 2527656864L, 2527656864L, false)), this.A00), (Executor) 195.A02(16433));
    }
}
