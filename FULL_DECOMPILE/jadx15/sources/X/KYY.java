package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYY implements VjX {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ 5j7 A01;
    public final /* synthetic */ Function0 A02;
    public final /* synthetic */ Function1 A03;

    public KYY(Activity activity, 5j7 r2, Function0 function0, Function1 function1) {
        this.A00 = activity;
        this.A01 = r2;
        this.A02 = function0;
        this.A03 = function1;
    }

    public void Edf(Throwable th) {
        Window window;
        View decorView;
        Activity activity = this.A00;
        if (activity == null || !(activity.isFinishing() || activity.isDestroyed())) {
            5j7 r1 = this.A01;
            if (r1.isShowing() && (window = r1.getWindow()) != null && (decorView = window.getDecorView()) != null && decorView.isAttachedToWindow()) {
                r1.dismiss();
            }
            this.A03.invoke(th);
        } else {
            0sS.A0F("FamilyCenterLauncher", "Host gone; dropping stale Family Center failure");
            0I6 r2 = 18m.A0M().AT6("FamilyCenterLauncher", 817899829);
            if (r2 != null) {
                r2.ABN("message", "Host gone; dropping stale Family Center failure");
                r2.report();
            }
        }
        Jcq.A00 = false;
    }

    public void onSuccess() {
        Window window;
        View decorView;
        Activity activity = this.A00;
        if (activity == null || !(activity.isFinishing() || activity.isDestroyed())) {
            5j7 r1 = this.A01;
            if (r1.isShowing() && (window = r1.getWindow()) != null && (decorView = window.getDecorView()) != null && decorView.isAttachedToWindow()) {
                r1.dismiss();
            }
            this.A02.invoke();
        } else {
            0sS.A0F("FamilyCenterLauncher", "Host gone; dropping stale Family Center success");
            0I6 r2 = 18m.A0M().AT6("FamilyCenterLauncher", 817899829);
            if (r2 != null) {
                r2.ABN("message", "Host gone; dropping stale Family Center success");
                r2.report();
            }
        }
        Jcq.A00 = false;
    }
}
