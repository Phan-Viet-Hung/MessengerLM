package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5689Mtx implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5689Mtx c5689Mtx) {
        1dx r1 = c5689Mtx.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineRegenerateMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5689Mtx.A01, new 1cl(C2257LXu.class, "GenAIImagineRegenerateMutation", (String) null, (String) null, "genai-imagine-android", NJ4.A00, 1701693554, 0, 3980015004L, 3980015004L, false));
        c5689Mtx.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
