package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5681Mtp implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5681Mtp c5681Mtp) {
        1dx r1 = c5681Mtp.A00;
        if (r1 != null) {
            HqA.A1O("GenAIEditImageBackdropMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5681Mtp.A01, new 1cl(LX3.class, "GenAIEditImageBackdropMutation", (String) null, (String) null, "genai-imagine-android", C6467NIs.A00, 798393061, 0, 2342362118L, 2342362118L, false));
        c5681Mtp.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
