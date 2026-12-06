package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.MuB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5703MuB implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5703MuB c5703MuB) {
        1dx r1 = c5703MuB.A00;
        if (r1 != null) {
            HqA.A1O("TopicSubscriptionsTaskExecuteMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5703MuB.A01, new 1cl(C2296LZh.class, "TopicSubscriptionsTaskExecuteMutation", (String) null, (String) null, "genai-intents-android", NJO.A00, -1969116533, 0, 1169326087L, 1169326087L, false));
        c5703MuB.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
