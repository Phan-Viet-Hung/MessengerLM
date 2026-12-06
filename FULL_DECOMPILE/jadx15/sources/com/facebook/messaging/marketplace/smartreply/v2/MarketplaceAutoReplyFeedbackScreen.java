package com.facebook.messaging.marketplace.smartreply.v2;

import X.05s;
import X.09m;
import X.AbstractC1600L6t;
import X.C2621Lfs;
import X.C2757Li5;
import X.Fv8;
import X.Gsf;
import X.NIU;
import X.QNo;
import X.csz;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MarketplaceAutoReplyFeedbackScreen extends BaseMigBottomSheetDialogFragment {
    public LithoView A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public View A1n() {
        LithoView lithoViewA0K = Fv8.A0K(this);
        this.A00 = lithoViewA0K;
        NIU niuA14 = AbstractC1600L6t.A14(this, 31);
        NIU niuA15 = AbstractC1600L6t.A14(this, 32);
        NIU niuA16 = AbstractC1600L6t.A14(this, 33);
        C2757Li5 c2757Li5 = new C2757Li5();
        c2757Li5.A02 = niuA14;
        c2757Li5.A01 = niuA15;
        c2757Li5.A00 = niuA16;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2621Lfs c2621Lfs = new C2621Lfs();
        c2621Lfs.A00 = c2757Li5;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0K.A12(c2621Lfs);
        return lithoViewA0K;
    }

    public Gsf A1p() {
        return new QNo(50);
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(1406220429);
        super.onCreate(bundle);
        Bundle bundle2 = ((Fragment) this).mArguments;
        if (bundle2 != null) {
            this.A02 = bundle2.getString("request_id");
            this.A03 = bundle2.getString("response_id");
            this.A01 = bundle2.getString("content");
        }
        05s.A08(-1059381729, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(681866265);
        super/*X.551*/.onDestroyView();
        this.A00 = null;
        05s.A08(-1691506945, iA02);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        09m r1;
        csz.A0n(dialogInterface);
        super/*X.09m*/.onDismiss(dialogInterface);
        if (this.A04) {
            return;
        }
        09m r2 = getParentFragmentManager().A0a("auto_reply_v2_manage");
        if (!(r2 instanceof BaseMigBottomSheetDialogFragment) || (r1 = r2) == null) {
            return;
        }
        r1.A1O();
    }
}
