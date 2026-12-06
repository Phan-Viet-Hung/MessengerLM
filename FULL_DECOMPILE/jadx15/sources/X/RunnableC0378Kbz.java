package X;

import android.view.View;

/* JADX INFO: renamed from: X.Kbz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0378Kbz implements Runnable {
    public static final String __redex_internal_original_name = "BlockedPeopleAccessibilityFocusRequest$restoreFocusWhenMounted$runnable$1";
    public int A00 = 3;
    public final /* synthetic */ View A01;
    public final /* synthetic */ Jrh A02;

    public RunnableC0378Kbz(View view, Jrh jrh) {
        this.A02 = jrh;
        this.A01 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        Jrh jrh = this.A02;
        if (jrh.A02) {
            View view = this.A01;
            if (!view.isAttachedToWindow() || !view.hasWindowFocus() || (2Jt.A00(view) == null && !2Jt.A0B(2Jt.A01(view)))) {
                int i = this.A00 - 1;
                this.A00 = i;
                if (i > 0) {
                    view.postDelayed(this, 100L);
                    return;
                }
            }
            jrh.A00();
        }
    }
}
