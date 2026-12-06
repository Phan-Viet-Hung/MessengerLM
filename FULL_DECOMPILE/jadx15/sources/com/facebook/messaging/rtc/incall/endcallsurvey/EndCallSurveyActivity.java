package com.facebook.messaging.rtc.incall.endcallsurvey;

import X.0Hn;
import X.7Bq;
import X.AbstractC1600L6t;
import X.UPa;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class EndCallSurveyActivity extends FbFragmentActivity {
    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        if (bundle != null) {
            finish();
            return;
        }
        UPa.A00(this, DCY(), AbstractC1600L6t.A14(this, 47), getIntent().getBooleanExtra(7Bq.A00(489), false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        0Hn.A00(this);
        finish();
    }
}
