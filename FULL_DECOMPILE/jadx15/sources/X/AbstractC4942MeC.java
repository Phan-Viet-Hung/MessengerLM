package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import java.util.Locale;

/* JADX INFO: renamed from: X.MeC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4942MeC {
    public static final Locale A00(Context context) {
        csz.A0q(context, 0);
        Locale locale = 18l.A09(context).getLocales().get(0);
        csz.A0p(locale);
        return locale;
    }

    public static final void A01(Context context) {
        Activity activity;
        Window window;
        csz.A0n(context);
        if (!(context instanceof Activity) || (window = (activity = (Activity) context).getWindow()) == null || window.getDecorView() == null) {
            return;
        }
        new 0Vy(activity.getWindow().getDecorView()).A00.A01();
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
    }
}
