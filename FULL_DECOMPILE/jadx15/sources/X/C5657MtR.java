package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.MtR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5657MtR implements SbK {
    public 1ck A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        1ck r1 = this.A00;
        if (r1 != null) {
            HqA.A1O("AiStudioContinueChattingQueryResponse");
            return r1;
        }
        1ck r2 = HqA.A07(this.A01, new 1cj(Zuq.class, "AiStudioContinueChattingQuery", (String) null, "genai-intents-android", NIh.A00, -2091529918, 0, 1009137236L, 1009137236L, false));
        this.A00 = r2;
        return r2;
    }
}
