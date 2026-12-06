package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5699Mu7 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5699Mu7 c5699Mu7) {
        1dx r1 = c5699Mu7.A00;
        if (r1 != null) {
            HqA.A1O("MetaAIStopGenerationMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5699Mu7.A01, new 1cl(IRy.class, "MetaAIStopGenerationMutation", (String) null, (String) null, "genai-intents-android", NJJ.A00, -588261683, 0, 3115657529L, 3115657529L, false));
        c5699Mu7.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
