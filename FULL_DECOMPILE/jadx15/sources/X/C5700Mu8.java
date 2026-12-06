package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5700Mu8 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5700Mu8 c5700Mu8) {
        1dx r1 = c5700Mu8.A00;
        if (r1 != null) {
            HqA.A1O("MetaAIWriteWithAIE2EESuggestionsStreamMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5700Mu8.A01, new 1cl(gK0.class, "MetaAIWriteWithAIE2EESuggestionsStreamMutation", (String) null, (String) null, "genai-wwai-android", NJL.A00, -1865662358, 1536, 1898279905L, 1898279905L, false));
        c5700Mu8.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
