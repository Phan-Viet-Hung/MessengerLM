package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5686Mtu implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5686Mtu c5686Mtu) {
        1dx r1 = c5686Mtu.A00;
        if (r1 != null) {
            HqA.A1O("GenAIImagineGenerateFromImageMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5686Mtu.A01, new 1cl(LXU.class, "GenAIImagineGenerateFromImageMutation", (String) null, (String) null, "genai-imagine-android", C6474NIz.A00, -599575909, 0, 446923175L, 446923175L, false));
        c5686Mtu.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
