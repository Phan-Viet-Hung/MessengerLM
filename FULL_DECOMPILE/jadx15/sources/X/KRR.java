package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.bizrtc.nux.BusinessRTCNuxView;
import com.facebook.messaging.neue.nux.businessrtc.NeueNuxBusinessRTCNuxFragment;
import com.facebook.user.model.User;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRR implements 65N {
    public final int $t;
    public final Object A00;

    public KRR(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final void FW0() throws 0S4 {
        switch (this.$t) {
            case 0:
                I0c i0c = (I0c) this.A00;
                JPg jPg = i0c.A01;
                if (jPg != null) {
                    18n.A0s(jPg.A01, 18m.A0H());
                }
                I0c.A02(i0c);
                I0c.A01(i0c);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                I0m i0m = (I0m) this.A00;
                LithoView lithoView = i0m.A02;
                if (lithoView == null) {
                    Fv3.A18();
                    throw 0S4.createAndThrow();
                }
                18n.A0s(lithoView, ANS.A0W(i0m.A08));
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                I13 i13 = (I13) this.A00;
                i13.A04 = 18m.A0H();
                Vw9 vw9 = i13.A01;
                if (vw9 != null) {
                    vw9.hide();
                }
                i13.A01 = null;
                Vw9 vw10 = i13.A00;
                if (vw10 != null) {
                    vw10.hide();
                }
                i13.A00 = null;
                I13.A02(i13);
                return;
            case 3:
                I1K.A04((I1K) this.A00);
                return;
            case 4:
                NeueNuxBusinessRTCNuxFragment neueNuxBusinessRTCNuxFragment = (NeueNuxBusinessRTCNuxFragment) this.A00;
                FbUserSessionImpl fbUserSessionImplA0K = ((19p) 195.A02(81927)).A0K(neueNuxBusinessRTCNuxFragment);
                BusinessRTCNuxView businessRTCNuxView = neueNuxBusinessRTCNuxFragment.A00;
                csz.A0p(businessRTCNuxView);
                csz.A0q(fbUserSessionImplA0K, 0);
                businessRTCNuxView.A00 = fbUserSessionImplA0K;
                businessRTCNuxView.A01 = neueNuxBusinessRTCNuxFragment;
                LithoView lithoView2 = businessRTCNuxView.A07;
                UhR uhR = (UhR) 19I.A0F(businessRTCNuxView.A05);
                Context contextA08 = 18l.A08(businessRTCNuxView);
                1PS r10 = lithoView2.A0B;
                View.OnClickListener onClickListener = businessRTCNuxView.A02;
                NeueNuxBusinessRTCNuxFragment neueNuxBusinessRTCNuxFragment2 = businessRTCNuxView.A01;
                lithoView2.A11(uhR.A00(contextA08, onClickListener, neueNuxBusinessRTCNuxFragment2 != null ? KAv.A00(((19p) 195.A02(81927)).A0K(neueNuxBusinessRTCNuxFragment2), neueNuxBusinessRTCNuxFragment2, 46) : null, fbUserSessionImplA0K, r10));
                User user = (User) 4HW.A0s(134);
                if (user != null) {
                    D1L d1l = (D1L) 19I.A0F(businessRTCNuxView.A06);
                    String strA0u = HqA.A0u(user);
                    19I.A0H(businessRTCNuxView.A03);
                    boolean zA00 = 64g.A00(fbUserSessionImplA0K);
                    if (ANT.A1X(d1l)) {
                        HashMap mapA12 = 001.A12();
                        001.A1I("has_call_hours_enabled", mapA12, zA00);
                        HqE.A14(1Nf.A00(fbUserSessionImplA0K), 18j.A00(972), strA0u, mapA12);
                    }
                }
                1Dn r6 = (64g.A00(fbUserSessionImplA0K) && 18k.A1Y(7Br.A0j(HqA.A09(businessRTCNuxView.A03)), 36312406596982002L)) ? 1FI.A7N : 1FI.A7M;
                FbUserSessionImpl fbUserSessionImpl = fbUserSessionImplA0K;
                String str = fbUserSessionImpl.A02;
                if (str.length() > 0) {
                    String str2 = fbUserSessionImpl.A01;
                    if (str2.length() > 0) {
                        r6 = r6.A0I(str).A0I(str2);
                    }
                }
                18l.A1M(19I.A0B(businessRTCNuxView.A04), r6, true);
                JgR jgR = (JgR) 190.A03(115780);
                String str3 = fbUserSessionImpl.A01;
                csz.A0a(lithoView2.getContext());
                19I r11 = 19h.A00(115643);
                072 r3 = 7Br.A0K(GraphQlCallInput.A02, str, "page_id");
                072.A00(r3, str3, "admin_id");
                072.A00(r3, true, Fv2.A00(50));
                072.A00(r3, "business_calling_nux", "feature_name");
                5tF r2 = 4HX.A0J(fbUserSessionImplA0K);
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                GraphQlQueryParamSet.A00(r3, graphQlQueryParamSetA0Q, "input");
                1dx r1 = 1cj.A00(graphQlQueryParamSetA0Q, HqE.A0I(graphQlQueryParamSetA0Q));
                r1.A00 = 1DX.A02(fbUserSessionImplA0K);
                19I.A0I(jgR.A00, new KYE(fbUserSessionImplA0K, r11, jgR, str, 0), 34p.A00(r2, new 1dx(((3D3) r1).A0Q)));
                return;
            default:
                I18 i18 = (I18) this.A00;
                LithoView lithoView3 = i18.A05;
                if (lithoView3 != null) {
                    18n.A0s(lithoView3, 18m.A0H());
                }
                I18.A02(i18);
                return;
        }
    }
}
