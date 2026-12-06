package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.MuA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5702MuA implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5702MuA c5702MuA) {
        1dx r1 = c5702MuA.A00;
        if (r1 != null) {
            HqA.A1O("MetaAIWriteWithAISuggestionsStreamMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5702MuA.A01, new 1cl(gK8.class, "MetaAIWriteWithAISuggestionsStreamMutation", (String) null, (String) null, "genai-wwai-android", NJN.A00, -215621600, 0, 2339580367L, 2339580367L, false));
        c5702MuA.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
