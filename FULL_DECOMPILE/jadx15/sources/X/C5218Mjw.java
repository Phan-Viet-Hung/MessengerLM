package X;

import android.app.Activity;
import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Mjw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5218Mjw {
    public static final C5218Mjw A00 = new C5218Mjw();

    public static final void A00(Context context, C2461LcT c2461LcT) {
        if (context == null || c2461LcT == null) {
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        HvU hvUA05 = Fv7.A0p().A05(context);
        hvUA05.A0O(c2461LcT.A01);
        hvUA05.A0C(c2461LcT.A00);
        hvUA05.A08(DialogInterfaceOnClickListenerC5378MnO.A00);
        hvUA05.A0E();
    }

    @NeverInline
    public final void A01(Activity activity, C2461LcT c2461LcT) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        A00(activity, c2461LcT);
    }
}
