package X;

import androidx.lifecycle.ProcessLifecycleOwner;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9B implements Runnable {
    public static final String __redex_internal_original_name = "RtcNotificationController$stopServiceAndHideNotification$3";
    public final /* synthetic */ Be4 A00;

    public N9B(Be4 be4) {
        this.A00 = be4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProcessLifecycleOwner.newInstance.getLifecycle().removeObserver(this.A00.A0C);
    }
}
