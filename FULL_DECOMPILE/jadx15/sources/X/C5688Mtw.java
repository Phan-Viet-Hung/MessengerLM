package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5688Mtw implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5688Mtw c5688Mtw) {
        1dx r1 = c5688Mtw.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineGenerateStreamingMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5688Mtw.A01, new 1cl(C2242LXf.class, "GenAIImagineGenerateStreamingMutation", (String) null, "params", "genai-imagine-android", NJ1.A00, -1965355627, 384, 3363818807L, 3363818807L, false));
        c5688Mtw.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
