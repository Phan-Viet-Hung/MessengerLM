package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5679Mtn implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5679Mtn c5679Mtn) {
        1dx r1 = c5679Mtn.A00;
        if (r1 != null) {
            HqA.A1O("GenAIEditAnimateMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5679Mtn.A01, new 1cl(C2234LWx.class, "GenAIEditAnimateMutation", (String) null, "params", "genai-imagine-android", C6465NIq.A00, 1855636647, 384, 3197636978L, 3197636978L, false));
        c5679Mtn.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
