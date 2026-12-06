package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5683Mtr implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5683Mtr c5683Mtr) {
        1dx r1 = c5683Mtr.A00;
        if (r1 != null) {
            HqA.A1O("GenAIEditUploadAuthenticImageMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5683Mtr.A01, new 1cl(LX7.class, "GenAIEditUploadAuthenticImageMutation", (String) null, (String) null, "genai-imagine-android", C6469NIu.A00, -2035039191, 0, 2420489824L, 2420489824L, false));
        c5683Mtr.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
