package X;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModel;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import com.meta.metaai.messaging.contextualtask.model.Task;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDL extends ViewModel {
    public Context A00;
    public LifecycleCoroutineScope A01;
    public InterfaceC6707NSb A02;
    public ContextualTaskParams A03;
    public String A04;
    public 5Jf A05;
    public Yoq A06;
    public Fuk A07;

    public static Fuk A00(Object obj) {
        return ((LDL) ((M6z) obj).A01.getValue()).A07;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A01(Task task, LDL ldl) throws 0Up {
        5Jf r0;
        String str = ldl.A04;
        Context context = ldl.A00;
        LifecycleCoroutineScope lifecycleCoroutineScope = ldl.A01;
        InterfaceC6707NSb interfaceC6707NSb = ldl.A02;
        ContextualTaskParams contextualTaskParams = ldl.A03;
        long j = contextualTaskParams.A01;
        boolean z = contextualTaskParams.A07;
        if (!str.equals("IMPLEMENTATION")) {
            throw AbstractC1603L6w.A0j(str);
        }
        Fv7.A1X(task, context, lifecycleCoroutineScope, interfaceC6707NSb);
        3Bf r3 = 3Bd.A00(C6154N4h.A00);
        String str2 = z ? "ONE_TO_ONE" : "GROUP";
        String strValueOf = String.valueOf(j);
        1bk r12 = AbstractC1600L6t.A0N(201);
        r12.A0F("param", "messages");
        r12.A0F("thread_id", strValueOf);
        r12.A0F("thread_type", str2);
        04P r7 = GraphQlCallInput.A02;
        072 r8 = r7.A02();
        072.A00(r8, (Object) null, "ai_profile_taxonomy");
        072.A00(r8, (Object) null, "chat_interface");
        072.A00(r8, (Object) null, "lens_id");
        072.A00(r8, (Object) null, "max_tokens");
        072.A00(r8, (Object) null, "model_name");
        AbstractC1600L6t.A1Q(r8, r12, "messenger_thread");
        if (!task.equals(Task.AnalyzeMessages.A00)) {
            if (!(task instanceof Task.MetaAI)) {
                throw 18k.A1A();
            }
            String str3 = ((Task.MetaAI) task).A00;
            csz.A0q(str3, 0);
            072 r5 = 7Br.A0K(r7, str3, "value");
            072.A00(r5, "user_prompt", "param");
            r8.A0H(r5, "input_field");
        }
        072 r9 = 7Br.A0K(r7, "MESSENGER", "surface_type");
        String str4 = task.A00;
        csz.A0q(str4, 0);
        072.A00(r9, str4, "task_name");
        r9.A0H(r8, "task_context");
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        GraphQlQueryParamSet.A00(r9, graphQlQueryParamSetA0Q, "params");
        1G9.A06(1EX.A00(), new NI9(interfaceC6707NSb, 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2171LUm.class, "GenAIMagicalMessengerTaskExecuteQuery", (String) null, (String) null, "fbandroid", NJZ.A00, 284677553, 0, 2524116882L, 2524116882L, false)), (5Bx) null, r3, 28), lifecycleCoroutineScope);
        5Jf r1 = ldl.A05;
        if (r1 != null && r1.Dta() && (r0 = ldl.A05) != null) {
            r0.AUe((CancellationException) null);
        }
        ldl.A05 = 1G9.A05(new NHo(r3, ldl, null, 10), ldl.A01);
    }
}
