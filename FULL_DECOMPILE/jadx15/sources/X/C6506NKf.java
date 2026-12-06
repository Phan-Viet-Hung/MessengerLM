package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.marketplace.plugins.folder.musepromo.viewbinder.MarketplaceInboxMusePromoViewBinderImplementation;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NKf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6506NKf extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C6506NKf(Object obj, int i) {
        super(0);
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[PHI: r3
      0x0038: PHI (r3v9 android.content.Context) = (r3v8 android.content.Context), (r3v10 android.content.Context) binds: [B:10:0x0031, B:7:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean zA1K;
        aXq axq;
        Context context;
        switch (this.$t) {
            case 0:
                2lT r1 = (2lT) this.A00;
                context = r1.A00;
                if (1WZ.A00(context)) {
                    3lM.A00(context, (2lG) null, 8eU.A0G, MsgrNoteEntryPoint.A01);
                } else {
                    C5842MwQ.A00(r1);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                2lT r2 = (2lT) this.A00;
                context = r2.A00;
                if (1WZ.A00(context)) {
                    3lM.A00(context, (2lG) null, 8eU.A0G, MsgrNoteEntryPoint.A01);
                } else {
                    C5842MwQ.A00(r2);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MarketplaceInboxMusePromoViewBinderImplementation marketplaceInboxMusePromoViewBinderImplementation = (MarketplaceInboxMusePromoViewBinderImplementation) this.A00;
                1mI r3 = (1mI) 19I.A0F(marketplaceInboxMusePromoViewBinderImplementation.A05);
                FbUserSession fbUserSession = marketplaceInboxMusePromoViewBinderImplementation.A01;
                csz.A0n(fbUserSession);
                zA1K = true;
                if (!r3.A02(fbUserSession)) {
                    zA1K = false;
                } else if (!18k.A1W(1Dr.A0A, 1B2.A09(), 36322289314580280L)) {
                    zA1K = false;
                }
                return Boolean.valueOf(zA1K);
            case 3:
                MarketplaceInboxMusePromoViewBinderImplementation marketplaceInboxMusePromoViewBinderImplementation2 = (MarketplaceInboxMusePromoViewBinderImplementation) this.A00;
                C4669MYr c4669MYr = marketplaceInboxMusePromoViewBinderImplementation2.A0B.A01;
                c4669MYr.A07 = true;
                c4669MYr.A02.removeCallbacks(c4669MYr.A04);
                c4669MYr.A08 = false;
                c4669MYr.A06 = false;
                c4669MYr.A03 = null;
                Zy2 zy2A01 = marketplaceInboxMusePromoViewBinderImplementation2.A09.A01();
                Rjc rjc = marketplaceInboxMusePromoViewBinderImplementation2.A09;
                if (!rjc.A06) {
                    rjc.A06 = true;
                    Rjc.A00(rjc);
                    if (zy2A01 != null) {
                        try {
                            19I.A0H(marketplaceInboxMusePromoViewBinderImplementation2.A08);
                            Context context2 = marketplaceInboxMusePromoViewBinderImplementation2.A00;
                            FbUserSession fbUserSession2 = marketplaceInboxMusePromoViewBinderImplementation2.A01;
                            csz.A0q(context2, 0);
                            csz.A0q(fbUserSession2, 1);
                            8kF.A00(2Or.A03(1Nf.A00(fbUserSession2)), new C6603NOa(context2, fbUserSession2, zy2A01, "msgr_marketplace_muse_promo_dismiss", 1));
                        } catch (RuntimeException e) {
                            0sS.A0I(18j.A00(1333), 18j.A00(1257), e);
                        }
                    }
                    19I.A0H(marketplaceInboxMusePromoViewBinderImplementation2.A03);
                    FbUserSession fbUserSession3 = marketplaceInboxMusePromoViewBinderImplementation2.A01;
                    String str = zy2A01 != null ? zy2A01.A09 : null;
                    csz.A0q(fbUserSession3, 0);
                    try {
                        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                        graphQlQueryParamSetA0Q.A06("surface", 18j.A00(582));
                        graphQlQueryParamSetA0Q.A06("promo_type", 18j.A00(1279));
                        graphQlQueryParamSetA0Q.A06("session_id", str);
                        graphQlQueryParamSetA0Q.A06(4HV.A00(177), "MESSENGER_NATIVE");
                        7Bt.A0W(fbUserSession3).Ank(C5642MtC.A00, C5651MtL.A00, 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2156LTx.class, "MarketplaceMusePromoDismissMutation", (String) null, (String) null, "fbandroid", C6477NJc.A00, 1930222825, 0, 3135134259L, 3135134259L, false)), 1Ip.A01);
                    } catch (RuntimeException e2) {
                        0sS.A0I("MarketplaceMusePromoDismisser", "Failed to send the Muse promo dismissal", e2);
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 4:
                MarketplaceInboxMusePromoViewBinderImplementation marketplaceInboxMusePromoViewBinderImplementation3 = (MarketplaceInboxMusePromoViewBinderImplementation) this.A00;
                C4669MYr c4669MYr2 = marketplaceInboxMusePromoViewBinderImplementation3.A0B.A01;
                if (c4669MYr2.A08) {
                    c4669MYr2.A03 = Integer.valueOf(c4669MYr2.A00);
                }
                Rjc rjc2 = marketplaceInboxMusePromoViewBinderImplementation3.A09;
                Zy2 zy2A02 = rjc2.A01();
                if (zy2A02 != null && ((axq = rjc2.A01) != null || (axq = zy2A02.A00) != null)) {
                    List list = Rjc.A08;
                    rjc2.A01 = (aXq) AbstractC1602L6v.A14(list, list.indexOf(axq) + 1);
                    Rjc.A00(rjc2);
                }
                return Unit.INSTANCE;
            case 5:
                View view = (View) ((Reference) this.A00).get();
                zA1K = false;
                if (view != null) {
                    zA1K = 18m.A1K(view.hasWindowFocus() ? 1 : 0, false);
                }
                return Boolean.valueOf(zA1K);
            case 6:
                return 1wq.A00((1wq) this.A00);
            default:
                Function1 function1 = (Function1) this.A00;
                csz.A0n(function1);
                C4005M8c c4005M8c = new C4005M8c();
                c4005M8c.A00 = function1;
                return c4005M8c;
        }
    }
}
