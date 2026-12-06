package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5691Mtz implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5691Mtz c5691Mtz) {
        1dx r1 = c5691Mtz.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineSuggestionsQueryResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5691Mtz.A01, new 1cl(LY2.class, "GenAIImagineSuggestionsQuery", (String) null, (String) null, "genai-imagine-android", NJ6.A00, 931322061, 0, 785968361L, 785968361L, false));
        c5691Mtz.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
