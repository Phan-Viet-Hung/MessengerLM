package X;

import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9P implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPreviewView$fadeInIntroVideo$2";
    public final /* synthetic */ LC8 A00;

    public N9P(LC8 lc8) {
        this.A00 = lc8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.A00.A01;
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(1.0f);
    }
}
