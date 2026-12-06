package com.facebook.messaging.hatchkit.setup.container;

import X.0YG;
import X.Hsr;
import X.csz;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.io.Closeable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MuseSignupSheetDismissal implements Closeable, Application.ActivityLifecycleCallbacks {
    public int A00;
    public Application A01;
    public 0YG A02;
    public Hsr A03;
    public Class A04;
    public String A05;
    public Function0 A06;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        0YG r1 = this.A02;
        if (r1 != null) {
            r1.A1I(this.A03);
        }
        this.A02 = null;
        this.A01.unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        csz.A0q(activity, 0);
        if (this.A02 == null && (activity instanceof FragmentActivity) && activity.getClass().equals(this.A04)) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            if (fragmentActivity.getTaskId() == this.A00) {
                0YG r1 = fragmentActivity.DCY();
                r1.A1J(this.A03, false);
                this.A02 = r1;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        csz.A0n(activity);
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            0YG r0 = fragmentActivity.DCY();
            0YG r1 = this.A02;
            if (r0 == r1) {
                if (r1 != null) {
                    r1.A1I(this.A03);
                }
                this.A02 = null;
                if (fragmentActivity.isChangingConfigurations()) {
                    return;
                }
                this.A06.invoke();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
