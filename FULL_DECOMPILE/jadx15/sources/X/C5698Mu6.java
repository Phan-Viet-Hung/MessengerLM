package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5698Mu6 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5698Mu6 c5698Mu6) {
        1dx r1 = c5698Mu6.A00;
        if (r1 != null) {
            HqA.A1O("MetaAIIntentCardNuxImpresionMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5698Mu6.A01, new 1cl(IRv.class, "MetaAIIntentCardNuxImpresionMutation", (String) null, (String) null, "genai-intents-android", NJF.A00, 41233814, 0, 946098442L, 946098442L, false));
        c5698Mu6.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
