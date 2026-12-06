package com.facebook.presence.status.common.photos.viewer;

import X.001;
import X.05s;
import X.08j;
import X.18l;
import X.1k7;
import X.551;
import X.C1787LFe;
import X.Fv6;
import X.HqC;
import X.csz;
import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusMediaViewerDialogFragment extends 551 {
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(1687252751);
        super.onCreate(bundle);
        A1F(2, R.style.Theme);
        05s.A08(1176183888, iA02);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1328166117);
        FrameLayout frameLayoutA0A = Fv6.A0A(this);
        frameLayoutA0A.setId(View.generateViewId());
        frameLayoutA0A.setBackgroundColor(1k7.A02.A02(frameLayoutA0A.getContext()));
        frameLayoutA0A.setFitsSystemWindows(true);
        18l.A11(frameLayoutA0A, -1);
        05s.A08(507068406, iA02);
        return frameLayoutA0A;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        boolean z;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            Bundle bundle2 = ((Fragment) this).mArguments;
            if (bundle2 == null || (string = bundle2.getString("photo_url")) == null) {
                string = "";
            }
            Bundle bundle3 = ((Fragment) this).mArguments;
            if (bundle3 != null) {
                z = bundle3.getBoolean("is_creation");
            }
            Bundle bundle4 = ((Fragment) this).mArguments;
            String string2 = bundle4 != null ? bundle4.getString("preview_url") : null;
            Bundle bundle5 = ((Fragment) this).mArguments;
            int i = bundle5 != null ? bundle5.getInt("qpl_key") : 0;
            C1787LFe c1787LFe = new C1787LFe();
            Bundle bundleA06 = 001.A06();
            bundleA06.putString("photo_url", string);
            bundleA06.putBoolean("is_creation", z);
            if (string2 != null) {
                bundleA06.putString("preview_url", string2);
            }
            if (i != 0) {
                bundleA06.putInt("qpl_key", i);
            }
            c1787LFe.setArguments(bundleA06);
            08j r2 = HqC.A0E(this);
            r2.A0S(c1787LFe, "StatusPhotoFullScreenFragment", view.getId());
            r2.A06();
        }
    }
}
