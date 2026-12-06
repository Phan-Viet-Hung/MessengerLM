package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NCi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6359NCi implements Sen {
    public final /* synthetic */ long A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ GeneratedThemeCreationFragment A02;
    public final /* synthetic */ boolean A03;

    public C6359NCi(View view, GeneratedThemeCreationFragment generatedThemeCreationFragment, long j, boolean z) {
        this.A02 = generatedThemeCreationFragment;
        this.A00 = j;
        this.A03 = z;
        this.A01 = view;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r25) throws 0S4 {
        ListenableFuture listenableFutureA03;
        List<Lc2> list = (List) obj;
        GeneratedThemeCreationFragment generatedThemeCreationFragment = this.A02;
        P8o p8o = (P8o) 19I.A0F(generatedThemeCreationFragment.A0s);
        FbUserSession fbUserSession = generatedThemeCreationFragment.A05;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        String strValueOf = String.valueOf(this.A00);
        boolean z = this.A03;
        csz.A0g(list);
        if (list.isEmpty()) {
            listenableFutureA03 = 1JE.A0B(QJa.A00);
        } else {
            ArrayList arrayListA02 = 39B.A02(list);
            for (Lc2 lc2 : list) {
                1bk r13 = AbstractC1600L6t.A0N(103);
                String str = lc2.A07;
                String strA00 = QJC.A00(0);
                csz.A0q(str, 0);
                r13.A0F(strA00, str);
                1bk r12 = AbstractC1600L6t.A0N(103);
                String str2 = lc2.A05;
                csz.A0q(str2, 0);
                r12.A0F(strA00, str2);
                1bk r9 = AbstractC1600L6t.A0N(103);
                String str3 = lc2.A06;
                csz.A0q(str3, 0);
                r9.A0F(strA00, str3);
                arrayListA02.add(new 1bk(r13, r12, r9, String.valueOf(lc2.A00), 156));
            }
            1bk r10 = AbstractC1600L6t.A0N(201);
            r10.A0G("message_list", arrayListA02);
            r10.A0F("param", "messages");
            r10.A0F("thread_id", strValueOf);
            r10.A0F("thread_type", z ? "GROUP" : "ONE_TO_ONE");
            04P r7 = GraphQlCallInput.A02;
            072 r8 = 7Br.A0K(r7, (Object) null, "ai_profile_taxonomy");
            072.A00(r8, (Object) null, "chat_interface");
            072.A00(r8, (Object) null, "lens_id");
            072.A00(r8, (Object) null, "max_tokens");
            072.A00(r8, (Object) null, "model_name");
            AbstractC1600L6t.A1Q(r8, r10, "messenger_thread");
            072 r11 = 7Br.A0K(r7, "MESSENGER", "surface_type");
            072.A00(r11, 18j.A00(1209), "task_name");
            r11.A0H(r8, "task_context");
            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
            GraphQlQueryParamSet.A00(r11, graphQlQueryParamSetA0Q, "params");
            listenableFutureA03 = 2FM.A03(new hda(p8o, 0), 7Bt.A0k(1cj.A00(graphQlQueryParamSetA0Q, new 1cl(gCg.class, "ContextualThemePromptSuggestionsMutation", (String) null, (String) null, "fbandroid", NJW.A00, 1595720804, 0, 1959025016L, 1959025016L, false)), fbUserSession), 19I.A0G(p8o.A01));
        }
        generatedThemeCreationFragment.A0M = listenableFutureA03;
        19I.A0I(generatedThemeCreationFragment.A0z, new TFR(this.A01, generatedThemeCreationFragment, 2), listenableFutureA03);
        return Unit.INSTANCE;
    }
}
