package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5695Mu3 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5695Mu3 c5695Mu3) {
        1dx r1 = c5695Mu3.A00;
        if (r1 != null) {
            HqA.A1O("MAITopicSubscriptionsEditMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5695Mu3.A01, new 1cl(C2289LZa.class, "MAITopicSubscriptionsEditMutation", (String) null, (String) null, "genai-intents-android", NJC.A00, -903094299, 0, 404436223L, 404436223L, false));
        c5695Mu3.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
