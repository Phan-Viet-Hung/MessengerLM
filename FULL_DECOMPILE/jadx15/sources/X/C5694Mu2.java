package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5694Mu2 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5694Mu2 c5694Mu2) {
        1dx r1 = c5694Mu2.A00;
        if (r1 != null) {
            HqA.A1O("MAITopicSubscriptionsCreateMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5694Mu2.A01, new 1cl(LZY.class, "MAITopicSubscriptionsCreateMutation", (String) null, (String) null, "genai-intents-android", NJB.A00, 1196636683, 0, 2574248405L, 2574248405L, false));
        c5694Mu2.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
