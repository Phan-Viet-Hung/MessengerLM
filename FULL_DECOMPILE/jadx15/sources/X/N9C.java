package X;

import androidx.lifecycle.ProcessLifecycleOwner;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9C implements Runnable {
    public static final String __redex_internal_original_name = "RtcNotificationController$trackCall$1";
    public final /* synthetic */ Be4 A00;

    public N9C(Be4 be4) {
        this.A00 = be4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProcessLifecycleOwner.newInstance.getLifecycle().addObserver(this.A00.A0C);
    }
}
