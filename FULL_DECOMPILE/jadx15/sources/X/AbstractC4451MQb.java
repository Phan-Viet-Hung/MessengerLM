package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MQb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4451MQb {
    public static void A00(FbUserSession fbUserSession, String str, String str2, String str3, String str4, Function1 function1, Function1 function2, Function1 function3, boolean z) {
        boolean zA1U = 18m.A1U(str, str2);
        072 r3 = 7Br.A0K(GraphQlCallInput.A02, str2, "hz_world_id");
        072.A00(r3, str, "thread_key");
        072.A00(r3, (Object) null, "cta_url");
        072.A00(r3, (Object) null, "intent_id");
        072.A00(r3, (Object) null, "is_game_leave");
        072.A00(r3, str3, "cta_url");
        072.A00(r3, Boolean.valueOf(z), "is_game_leave");
        if (str4 != null) {
            072.A00(r3, str4, "intent_id");
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        GraphQlQueryParamSet.A00(r3, graphQlQueryParamSetA0Q, "input");
        1JE.A0G(new hdi(zA1U ? 1 : 0, function2, function1, function3), 34p.A00(7Bt.A0W(fbUserSession), 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(ZWE.class, "FBHorizonWorldsSendXMAMutation", (String) null, (String) null, "fbandroid", NIZ.A00, 1347136699, zA1U ? 1 : 0, 1088780255L, 1088780255L, zA1U))), (Executor) 195.A02(16433));
    }
}
