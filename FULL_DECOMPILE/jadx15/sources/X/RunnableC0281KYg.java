package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.KYg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0281KYg implements Runnable {
    public static final String __redex_internal_original_name = "InboxQPBottomSheetInserter$TriggerBottomSheetRunnable";
    public 38y A00;
    public WeakReference A01;
    public WeakReference A02;

    @Override // java.lang.Runnable
    public void run() {
        Fragment fragment;
        Context context;
        5FZ r0 = (5FZ) this.A02.get();
        if (r0 == null || !r0.Dys() || (fragment = (Fragment) this.A01.get()) == null || (context = fragment.getContext()) == null) {
            return;
        }
        InterstitialTrigger interstitialTrigger = new InterstitialTrigger(24, (String) null);
        LifecycleOwner lifecycleOwnerA00 = 1QE.A00(context);
        if (lifecycleOwnerA00 instanceof LifecycleOwner) {
            1F2 r7 = Fv5.A17(lifecycleOwnerA00);
            1G9.A07(new HgD(lifecycleOwnerA00, context, 18m.A0E().A0K(this.A00), interstitialTrigger, 19H.A00(99070), r7, (5Bx) null, 6), r7);
        }
    }
}
