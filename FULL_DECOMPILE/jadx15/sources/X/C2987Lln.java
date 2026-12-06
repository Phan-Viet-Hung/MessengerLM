package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2987Lln extends 1NX {
    public Context A00;
    public FbUserSession A01;
    public 19I A02;
    public String A03;
    public String A04;
    public String A05;

    public 1Jx render(2Gk r26) {
        csz.A0q(r26, 0);
        r26.A09(1483326103, 0);
        try {
            C6566NMo c6566NMoA07 = C6566NMo.A07(59);
            Object[] objArr = 1OA.A00;
            2Vu r1 = ANR.A0U(r26, c6566NMoA07, objArr);
            r26.A09(1483326104, 0);
            2Vu r2 = ANR.A0U(r26, C6569NMr.A03(r1, this, 11), objArr);
            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
            String str = this.A04;
            csz.A0q(str, 0);
            graphQlQueryParamSetA0Q.A06("gatekeeper_name", str);
            1ck r8 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(gAt.class, "FBDogfoodingAssistantGatekeeperCheckQuery", (String) null, "fbandroid", C6454NIb.A00, 1272552179, 0, 923648906L, 923648906L, false));
            5tF r7 = (5tF) 1DJ.A06(this.A01, 65620);
            MWL mwlA00 = null;
            1Ip r10 = 1Ip.A01;
            1JE.A0G(new hdi(1, r1, this, r2), 34p.A01(r7, r8, r10), r10);
            20X r15 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            1PS r11 = r26.A0D;
            LGM lgmA0C = AbstractC5347Mmr.A0C(r11);
            lgmA0C.A0Y(str);
            lgmA0C.A0X(AbstractC4860Mcr.A01(r26, this.A03, 0SF.A0b("Expected: ", this.A05)));
            lgmA0C.A0Z(4HX.A1X(r2) ? null : 002.A0N("Current: ", r1.getValue()));
            AbstractC5347Mmr.A0Q(4HX.A1X(r2) ? ady.A5i : ady.A78, lgmA0C, 4HX.A1X(r2) ? 1js.A1Q : 1js.A18, r11);
            if (!4HX.A1X(r2)) {
                LGI lgiA0B = AbstractC5347Mmr.A0B(r11);
                lgiA0B.A0a("Open");
                lgiA0B.A07 = new 2LP((1PS) null, (Function0) null, new NcQ(r26, this, 1));
                mwlA00 = MWL.A00(lgiA0B);
            }
            ((AbstractC1830LGw) lgmA0C).A03 = mwlA00;
            LH3.A09(AbstractC4558MUj.A00, lgmA0C, arrayListA0z);
            return new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r26.A07();
            throw th;
        }
    }
}
