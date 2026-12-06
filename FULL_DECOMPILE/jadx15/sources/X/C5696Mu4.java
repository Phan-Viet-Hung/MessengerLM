package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5696Mu4 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5696Mu4 c5696Mu4) {
        1dx r1 = c5696Mu4.A00;
        if (r1 != null) {
            HqA.A1O("MetaAIFeedbackMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5696Mu4.A01, new 1cl(C2270LYh.class, "MetaAIFeedbackMutation", (String) null, (String) null, "genai-intents-android", NJD.A00, 955553992, 0, 1188147423L, 1188147423L, false));
        c5696Mu4.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
