package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5677Mtl implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5677Mtl c5677Mtl) {
        1dx r1 = c5677Mtl.A00;
        if (r1 != null) {
            HqA.A1O("AiHomeAiPersonaSeenStateMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5677Mtl.A01, new 1cl(IQP.class, "AiHomeAiPersonaSeenStateMutation", (String) null, (String) null, "genai-intents-android", C6458NIf.A00, 1594581898, 0, 1431677817L, 1431677817L, false));
        c5677Mtl.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
