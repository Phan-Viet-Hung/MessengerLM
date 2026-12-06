package com.facebook.fds.patterns.common;

import X.08j;
import X.0YG;
import X.1k7;
import X.1k9;
import X.4lw;
import X.TEG;
import X.csz;
import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Window;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.navigation.statusbar.StatusBarUtil;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class FDSPatternActivity extends FbFragmentActivity implements 4lw {
    public int A00;
    public Bundle A01;

    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        if (bundle == null) {
            bundle = getIntent().getExtras();
        }
        if (bundle != null) {
            this.A01 = bundle;
            Window window = getWindow();
            if (window != null) {
                1k9 r1 = 1k7.A02;
                StatusBarUtil.A04(window, r1.A02(this));
                StatusBarUtil.A05(window, r1.A07(this));
                this.A00 = bundle.getInt("request-id");
                Bundle bundle2 = this.A01;
                if (bundle2 != null) {
                    0YG r2 = DCY();
                    if (r2.A0a("fragment") == null) {
                        08j r3 = new 08j(r2);
                        TEG teg = new TEG();
                        teg.setArguments(bundle2);
                        r3.A0R(teg, "fragment", R.id.content);
                        r3.A06();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        finish();
    }

    public /* synthetic */ boolean AAr() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        csz.A0q(theme, 0);
        super.onApplyThemeResource(theme, i, z);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int i2 = extras.getInt("light-mode-style", 0);
            int i3 = extras.getInt("dark-mode-style", 0);
            if (i2 == 0 || i3 == 0) {
                return;
            }
            if (1k7.A02.A07(this)) {
                i2 = i3;
            }
            theme.applyStyle(i2, true);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        csz.A0n(bundle);
        super.onSaveInstanceState(bundle);
        Bundle bundle2 = this.A01;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }
}
