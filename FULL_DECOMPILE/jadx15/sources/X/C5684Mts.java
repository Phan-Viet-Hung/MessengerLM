package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mts, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5684Mts implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5684Mts c5684Mts) {
        1dx r1 = c5684Mts.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineEditMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5684Mts.A01, new 1cl(LXM.class, "GenAIImagineEditMutation", (String) null, "params", "genai-imagine-android", C6472NIx.A00, 625754525, 384, 3367155523L, 3367155523L, false));
        c5684Mts.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
