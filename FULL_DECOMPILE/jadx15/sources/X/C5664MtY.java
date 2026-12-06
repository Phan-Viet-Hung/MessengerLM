package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.MtY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5664MtY implements SbK {
    public 1ck A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        1ck r1 = this.A00;
        if (r1 != null) {
            HqA.A1O("AiStudioYourAisQueryResponse");
            return r1;
        }
        1ck r2 = HqA.A07(this.A01, new 1cj(Zva.class, "AiStudioYourAisQuery", (String) null, "genai-intents-android", C6464NIo.A00, -100201390, 0, 2471626306L, 2471626306L, false));
        this.A00 = r2;
        return r2;
    }
}
