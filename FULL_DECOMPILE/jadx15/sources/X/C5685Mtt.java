package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5685Mtt implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5685Mtt c5685Mtt) {
        1dx r1 = c5685Mtt.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineGenerateFlashMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5685Mtt.A01, new 1cl(LXQ.class, "GenAIImagineGenerateFlashMutation", (String) null, "params", "genai-imagine-android", C6473NIy.A00, -1315291381, 384, 2717442276L, 2717442276L, false));
        c5685Mtt.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
