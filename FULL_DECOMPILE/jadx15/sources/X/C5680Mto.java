package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mto, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5680Mto implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5680Mto c5680Mto) {
        1dx r1 = c5680Mto.A00;
        if (r1 != null) {
            HqA.A1O("GenAIEditBackdropSuggestionsResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5680Mto.A01, new 1cl(C2236LWz.class, "GenAIEditBackdropSuggestions", (String) null, (String) null, "genai-imagine-android", C6466NIr.A00, -317186997, 0, 2442453743L, 2442453743L, false));
        c5680Mto.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
