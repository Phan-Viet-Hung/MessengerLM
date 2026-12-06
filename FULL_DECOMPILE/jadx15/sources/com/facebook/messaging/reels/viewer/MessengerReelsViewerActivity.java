package com.facebook.messaging.reels.viewer;

import X.001;
import X.08j;
import X.0YG;
import X.LFH;
import android.R;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MessengerReelsViewerActivity extends FbFragmentActivity {
    public void A36(Bundle bundle) {
        super.A36(bundle);
        0YG r3 = DCY();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = 001.A06();
        }
        LFH lfh = new LFH();
        lfh.setArguments(extras);
        08j r1 = new 08j(r3);
        r1.A0O(lfh, R.id.content);
        r1.A06();
    }
}
