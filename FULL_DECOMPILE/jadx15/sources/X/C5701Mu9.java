package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5701Mu9 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5701Mu9 c5701Mu9) {
        1dx r1 = c5701Mu9.A00;
        if (r1 != null) {
            HqA.A1O("MetaAIWriteWithAIGenerateSuggestionMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5701Mu9.A01, new 1cl(C2305LZq.class, "MetaAIWriteWithAIGenerateSuggestionMutation", (String) null, (String) null, "genai-wwai-android", NJM.A00, -682142402, 0, 139230176L, 139230176L, false));
        c5701Mu9.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
