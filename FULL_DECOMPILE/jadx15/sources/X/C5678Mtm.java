package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mtm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5678Mtm implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5678Mtm c5678Mtm) {
        1dx r1 = c5678Mtm.A00;
        if (r1 != null) {
            HqA.A1O("AiMediaRegenerateResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5678Mtm.A01, new 1cl(LWL.class, "AiMediaRegenerate", (String) null, (String) null, "genai-intents-android", NIg.A00, 586345571, 0, 2297864491L, 2297864491L, false));
        c5678Mtm.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
