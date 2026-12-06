package X;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8C implements Runnable {
    public static final String __redex_internal_original_name = "FallbackManager$showFallbackScreen$loginScreenArgs$1";
    public final /* synthetic */ C4699Ma8 A00;

    public N8C(C4699Ma8 c4699Ma8) {
        this.A00 = c4699Ma8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.A00.A00;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }
}
