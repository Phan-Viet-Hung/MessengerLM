package X;

import androidx.fragment.app.Fragment;
import com.facebook.presence.status.creation.gif.impl.StatusGifSearchFragment;

/* JADX INFO: renamed from: X.NAc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6301NAc implements Runnable {
    public static final String __redex_internal_original_name = "StatusGifPickerLauncherMsgrImpl$openGifPicker$1";
    public final /* synthetic */ Fragment A00;
    public final /* synthetic */ StatusGifSearchFragment A01;

    public RunnableC6301NAc(Fragment fragment, StatusGifSearchFragment statusGifSearchFragment) {
        this.A01 = statusGifSearchFragment;
        this.A00 = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatusGifSearchFragment statusGifSearchFragment = this.A01;
        0YG r2 = 18l.A0E(this.A00);
        if (r2.A0a("StatusGifSearchFragment") == null && 08o.A01(r2)) {
            statusGifSearchFragment.A1L(r2, "StatusGifSearchFragment");
        }
    }
}
