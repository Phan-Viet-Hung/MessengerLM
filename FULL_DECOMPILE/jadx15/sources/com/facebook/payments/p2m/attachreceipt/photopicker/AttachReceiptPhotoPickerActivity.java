package com.facebook.payments.p2m.attachreceipt.photopicker;

import X.08j;
import X.18m;
import X.18n;
import X.1DJ;
import X.6FD;
import X.HqC;
import X.HqE;
import X.InterfaceC6661NQg;
import X.InterfaceC6662NQh;
import X.LFM;
import X.LFQ;
import android.os.Bundle;
import android.view.View;
import com.facebook.base.activity.FbFragmentActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AttachReceiptPhotoPickerActivity extends FbFragmentActivity implements InterfaceC6661NQg, InterfaceC6662NQh {
    public String A00;

    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        setContentView(2132803700);
        ((6FD) 1DJ.A06(HqE.A0C(this), 131090)).A00(this);
        View viewFindViewById = findViewById(2131430082);
        if (viewFindViewById != null) {
            18n.A0s(viewFindViewById, 18m.A0H());
        }
        LFM lfm = new LFM();
        08j r2 = HqC.A0F(this);
        r2.A0S(lfm, "photo_picker_title_fragment", 2131431032);
        r2.A06();
        LFQ lfq = new LFQ();
        08j r3 = HqC.A0F(this);
        r3.A0S(lfq, "photo_picker_body_fragment", 2131431026);
        r3.A06();
    }
}
