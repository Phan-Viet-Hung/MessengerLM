package X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* JADX INFO: renamed from: X.Mu5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5697Mu5 implements Yne {
    public 1dx A00;
    public final GraphQlQueryParamSet A01 = 7Br.A0Q();

    public static 1dx A00(C5697Mu5 c5697Mu5) {
        1dx r1 = c5697Mu5.A00;
        if (r1 != null) {
            HqA.A1O("MetaAIIntentCardNuxEligibilityResetMutationResponse");
            return r1;
        }
        1dx r2 = HqB.A09(c5697Mu5.A01, new 1cl(IRu.class, "MetaAIIntentCardNuxEligibilityResetMutation", (String) null, (String) null, "genai-intents-android", NJE.A00, 2042828185, 0, 336446304L, 336446304L, false));
        c5697Mu5.A00 = r2;
        return r2;
    }

    public /* bridge */ /* synthetic */ 5Mf ASe() {
        return A00(this);
    }

    public /* bridge */ /* synthetic */ 5A7 ASf() {
        return A00(this);
    }
}
