package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mte, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5670Mte implements SbK {
    public 1ck A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        1ck r1 = this.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineVideoGenerationStatusQueryResponse");
            return r1;
        }
        1ck r2 = HqA.A07(this.A01, new 1cj(LYS.class, "GenAIImagineVideoGenerationStatusQuery", (String) null, "genai-imagine-android", NJ8.A00, -788506351, 0, 1717197790L, 1717197790L, false));
        this.A00 = r2;
        return r2;
    }
}
