package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5693Mu1 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5693Mu1 c5693Mu1) {
        1dx r1 = c5693Mu1.A00;
        if (r1 != null) {
            HqA.A1O("GenAITaskExecuteMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5693Mu1.A01, new 1cl(gJd.class, "GenAITaskExecuteMutation", (String) null, (String) null, "genai-intents-android", NJ9.A00, 626534866, 0, 4126521207L, 4126521207L, false));
        c5693Mu1.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
