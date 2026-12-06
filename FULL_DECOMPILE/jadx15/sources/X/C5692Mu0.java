package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5692Mu0 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5692Mu0 c5692Mu0) {
        1dx r1 = c5692Mu0.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineVideoFeedbackMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5692Mu0.A01, new 1cl(LYP.class, "GenAIImagineVideoFeedbackMutation", (String) null, "params", "genai-imagine-android", NJ7.A00, -1910515293, 384, 3001768329L, 3001768329L, false));
        c5692Mu0.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
