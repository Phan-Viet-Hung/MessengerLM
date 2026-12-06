package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.MtU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5660MtU implements SbK {
    public 1ck A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        1ck r1 = this.A00;
        if (r1 != null) {
            HqA.A1O("AiStudioRecentChatsQueryResponse");
            return r1;
        }
        1ck r2 = HqA.A07(this.A01, new 1cj(ZvO.class, "AiStudioRecentChatsQuery", (String) null, "genai-intents-android", C6461NIk.A00, -2130940781, 0, 1957486676L, 1957486676L, false));
        this.A00 = r2;
        return r2;
    }
}
