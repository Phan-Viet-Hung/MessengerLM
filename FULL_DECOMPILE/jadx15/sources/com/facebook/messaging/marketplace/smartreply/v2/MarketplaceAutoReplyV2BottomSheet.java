package com.facebook.messaging.marketplace.smartreply.v2;

import X.05s;
import X.195;
import X.1DJ;
import X.1Ip;
import X.1cj;
import X.1ck;
import X.1cl;
import X.1dx;
import X.5tF;
import X.7Br;
import X.AbstractC1600L6t;
import X.C2158LTz;
import X.C2174LUp;
import X.C2621Lfs;
import X.C2926Lko;
import X.C5645MtF;
import X.C5646MtG;
import X.C5648MtI;
import X.C5654MtO;
import X.C6478NJd;
import X.C6480NJf;
import X.Gsf;
import X.KfH;
import X.NIU;
import X.QNo;
import X.csz;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MarketplaceAutoReplyV2BottomSheet extends BaseMigBottomSheetDialogFragment {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04 = true;
    public LithoView A05;
    public ThreadKey A06;

    public static final void A03(MarketplaceAutoReplyV2BottomSheet marketplaceAutoReplyV2BottomSheet) {
        String string = marketplaceAutoReplyV2BottomSheet.getString(marketplaceAutoReplyV2BottomSheet.A04 ? 2132027835 : 2132027836);
        csz.A0p(string);
        LithoView lithoView = marketplaceAutoReplyV2BottomSheet.A05;
        if (lithoView != null) {
            NIU niuA14 = AbstractC1600L6t.A14(marketplaceAutoReplyV2BottomSheet, 34);
            NIU niuA15 = AbstractC1600L6t.A14(marketplaceAutoReplyV2BottomSheet, 35);
            195.A02(147714);
            KfH kfH = new KfH(marketplaceAutoReplyV2BottomSheet, 49);
            NIU niuA16 = AbstractC1600L6t.A14(marketplaceAutoReplyV2BottomSheet, 36);
            C2926Lko c2926Lko = new C2926Lko();
            c2926Lko.A02 = niuA14;
            c2926Lko.A00 = string;
            c2926Lko.A04 = niuA15;
            c2926Lko.A03 = kfH;
            c2926Lko.A01 = niuA16;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C2621Lfs c2621Lfs = new C2621Lfs();
            c2621Lfs.A00 = c2926Lko;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A12(c2621Lfs);
        }
    }

    public static final void A05(MarketplaceAutoReplyV2BottomSheet marketplaceAutoReplyV2BottomSheet, String str, boolean z) {
        GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
        graphQlQueryParamSetA0Q.A04("enabled", Boolean.valueOf(z));
        graphQlQueryParamSetA0Q.A06("listing_id", str);
        1dx r4 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2158LTz.class, "MarketplaceAutoReplyToggleMutation", (String) null, (String) null, "fbandroid", C6480NJf.A00, 782087924, 0, 489593941L, 489593941L, false));
        ((5tF) 1DJ.A04(((BaseMigBottomSheetDialogFragment) marketplaceAutoReplyV2BottomSheet).fbUserSession, 65620)).Ank(C5645MtF.A00, C5654MtO.A00, r4, 1Ip.A01);
    }

    public View A1n() {
        LithoView lithoView = new LithoView(requireContext(), (AttributeSet) null);
        this.A05 = lithoView;
        A03(this);
        String str = this.A01;
        if (str != null) {
            GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
            graphQlQueryParamSetA0Q.A06("listing_id", str);
            1ck r5 = 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(C2174LUp.class, "MarketplaceAutoReplyStatusQuery", (String) null, "fbandroid", C6478NJd.A00, 1317550131, 0, 1426490645L, 1426490645L, false));
            ((5tF) 1DJ.A04(((BaseMigBottomSheetDialogFragment) this).fbUserSession, 65620)).Ank(C5646MtG.A00, new C5648MtI(this, 3), r5, 1Ip.A01);
        }
        return lithoView;
    }

    public Gsf A1p() {
        return new QNo(50);
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-933930895);
        super.onCreate(bundle);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            String string = bundle2.getString("listing_id");
            String str = null;
            if (string == null || string.length() == 0) {
                string = null;
            }
            this.A01 = string;
            String string2 = bundle2.getString("thread_key");
            if (string2 != null) {
                this.A06 = ThreadKey.A0c(string2);
            }
            String string3 = bundle2.getString("request_id");
            if (string3 == null || string3.length() == 0) {
                string3 = null;
            }
            this.A02 = string3;
            String string4 = bundle2.getString("response_id");
            if (string4 != null && string4.length() != 0) {
                str = string4;
            }
            this.A03 = str;
            this.A00 = bundle2.getString("content");
        }
        05s.A08(-394370217, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1418571990);
        super/*X.551*/.onDestroyView();
        this.A05 = null;
        05s.A08(1198661662, iA02);
    }
}
