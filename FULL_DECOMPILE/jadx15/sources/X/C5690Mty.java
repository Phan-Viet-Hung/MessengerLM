package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mty, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5690Mty implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5690Mty c5690Mty) {
        1dx r1 = c5690Mty.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineSendMediaToChatResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5690Mty.A01, new 1cl(LY0.class, "GenAIImagineSendMediaToChat", (String) null, (String) null, "genai-imagine-android", NJ5.A00, 562134205, 0, 899364119L, 899364119L, false));
        c5690Mty.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
